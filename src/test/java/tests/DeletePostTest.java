package tests;

import io.restassured.response.Response;
import model.Post;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.PostTestUtils;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class DeletePostTest extends BaseTest {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(DeletePostTest.class);

    private Integer postId;

    @Test
    void shouldDeletePost() {

        Post post = PostTestUtils.createTestPost();

        LOGGER.info("Creating a post before deletion");

        Response createResponse = PostTestUtils.createPost(post);

        Integer createdId = PostTestUtils.extractPostId(createResponse);

        if (createdId != null && createdId > 0) {
            this.postId = createdId;
        }

        createResponse.then()
                .statusCode(201);

        assertNotNull(createdId, "Created post ID should not be null");
        assertTrue(createdId > 0, "Created post ID should be positive");

        LOGGER.info("Post created with ID: {}", this.postId);

        LOGGER.info("Deleting post with ID: {}", this.postId);

        Response deleteResponse = PostTestUtils.deletePost(postId);

        deleteResponse.then()
                .statusCode(200);

        LOGGER.info("Verifying that post {} no longer exists", this.postId);

        Response response = PostTestUtils.getPost(postId);

        response.then()
                .statusCode(404);

        LOGGER.info("Post {} successfully deleted", this.postId);
    }

    @AfterEach
    void cleanUp() {
        try {
            PostTestUtils.cleanUpPost(postId);
        } finally {
            postId = null;
        }
    }
}
