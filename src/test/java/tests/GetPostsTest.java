package tests;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.Post;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.PostTestUtils;

import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasItem;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class GetPostsTest extends BaseTest {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(GetPostsTest.class);

    private Integer postId;

    @Test
    void shouldReturnAllPosts() {

        Post post = PostTestUtils.createTestPost();

        LOGGER.info("Creating a post for the GET all test");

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

        LOGGER.info("Retrieving all posts");

        Response response = PostTestUtils.getPosts();

        response.then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", hasItem(postId))
                .body(
                        "find { it.id == " + postId + " }.id",
                        equalTo(postId)
                )
                .body(
                        "find { it.id == " + postId + " }.title",
                        equalTo(post.getTitle())
                )
                .body(
                        "find { it.id == " + postId + " }.body",
                        equalTo(post.getBody())
                )
                .body(
                        "find { it.id == " + postId + " }.userId",
                        equalTo(post.getUserId())
                );

        LOGGER.info("All posts retrieved successfully");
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
