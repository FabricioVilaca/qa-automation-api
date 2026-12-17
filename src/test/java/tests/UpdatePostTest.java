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

public class UpdatePostTest extends BaseTest {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(UpdatePostTest.class);

    private Integer postId;

    @Test
    void shouldUpdatePost() {

        // Create a post
        Post post = PostTestUtils.createTestPost();

        LOGGER.info("Creating a post before updating");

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

        // Update the post
        Post updatedPost = new Post(
                "Updated title",
                "Updated body",
                post.getUserId()
        );

        LOGGER.info("Updating post with ID: {}", this.postId);

        Response updateResponse =
                PostTestUtils.updatePost(postId, updatedPost);

        updateResponse.then()
                .statusCode(200)
                .body("id", equalTo(postId))
                .body("title", equalTo(updatedPost.getTitle()))
                .body("body", equalTo(updatedPost.getBody()))
                .body("userId", equalTo(updatedPost.getUserId()));

        // Retrieve the updated post
        LOGGER.info("Verifying updated post");

        Response response = PostTestUtils.getPost(postId);

        response.then()
                .statusCode(200)
                .body("id", equalTo(postId))
                .body("title", equalTo(updatedPost.getTitle()))
                .body("body", equalTo(updatedPost.getBody()))
                .body("userId", equalTo(updatedPost.getUserId()));

        LOGGER.info("Post {} successfully updated", this.postId);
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
