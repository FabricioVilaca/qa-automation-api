package tests;

import io.restassured.response.Response;
import model.Post;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.PostTestUtils;
import utils.TestDataUtils;

import java.io.IOException;
import java.util.stream.Stream;

import static org.hamcrest.Matchers.equalTo;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CreatePostTest extends BaseTest {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(CreatePostTest.class);

    private Integer postId;

    @ParameterizedTest
    @MethodSource("postDataProvider")
    void shouldCreatePost(Post post) {

        LOGGER.info("Creating post with title: {}", post.getTitle());

        Response createResponse = PostTestUtils.createPost(post);

        createResponse.then()
                .statusCode(201);

        Integer createdId = PostTestUtils.extractPostId(createResponse);

        if (createdId != null && createdId > 0) {
            this.postId = createdId;
        }

        assertNotNull(createdId, "Created post ID should not be null");
        assertTrue(createdId > 0, "Created post ID should be positive");

        createResponse.then()
                .body("title", equalTo(post.getTitle()))
                .body("body", equalTo(post.getBody()))
                .body("userId", equalTo(post.getUserId()));

        LOGGER.info("Post created successfully with ID: {}", this.postId);
    }

    static Stream<Post> postDataProvider() throws IOException {
        return TestDataUtils.loadPostsFromJson(
                "testdata/posts.json"
        );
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
