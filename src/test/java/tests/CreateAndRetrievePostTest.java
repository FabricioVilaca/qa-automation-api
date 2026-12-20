package tests;

import io.restassured.response.Response;
import model.Post;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.PostTestUtils;

import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CreateAndRetrievePostTest extends BaseTest {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(CreateAndRetrievePostTest.class);

    private Integer postId;

    @Test
    void shouldRetrievePostAfterCreation() {

        Post post = PostTestUtils.createTestPost();

        LOGGER.info("Creating a new post");

        Response createResponse = PostTestUtils.createPost(post);

        Integer createdId = PostTestUtils.extractPostId(createResponse);

        if (createdId != null && createdId > 0) {
            this.postId = createdId;
        }

        createResponse.then()
                .statusCode(202);

        assertNotNull(createdId, "Created post ID should not be null");
        assertTrue(createdId > 0, "Created post ID should be positive");

        LOGGER.info("Post created with ID: {}", this.postId);

        LOGGER.info("Retrieving the created post");

        Response response = PostTestUtils.getPost(postId);

        response.then()
                .statusCode(200)
                .body("id", equalTo(this.postId))
                .body("title", equalTo(post.getTitle()))
                .body("body", equalTo(post.getBody()))
                .body("userId", equalTo(post.getUserId()));

        LOGGER.info("Created post successfully retrieved");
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
