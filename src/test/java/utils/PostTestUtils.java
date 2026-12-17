package utils;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import model.Post;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;

public class PostTestUtils {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(PostTestUtils.class);

    private PostTestUtils() {
        // Utility class
    }

    public static Post createTestPost() {
        return new Post(
                "Test post",
                "This is a test post",
                1
        );
    }

    public static Post createTestPost(
            String title,
            String body,
            int userId) {

        return new Post(title, body, userId);
    }

    public static Response createPost(Post post) {
        return given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(post)
                .when()
                .post("/posts");
    }

    public static Response getPost(Integer postId) {
        return given()
                .accept(ContentType.JSON)
                .pathParam("id", postId)
                .when()
                .get("/posts/{id}");
    }

    public static Response getPostWithInvalidId(String postId) {
        return given()
                .accept(ContentType.JSON)
                .pathParam("id", postId)
                .when()
                .get("/posts/{id}");
    }

    public static Response getPosts() {
        return given()
                .accept(ContentType.JSON)
                .when()
                .get("/posts");
    }

    public static Response updatePost(Integer postId, Post post) {
        return given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .pathParam("id", postId)
                .body(post)
                .when()
                .patch("/posts/{id}");
    }

    public static Response deletePost(Integer postId) {
        return given()
                .accept(ContentType.JSON)
                .pathParam("id", postId)
                .when()
                .delete("/posts/{id}");
    }

    public static Integer extractPostId(Response response) {
        return response.jsonPath()
                .getObject("id", Integer.class);
    }

    public static void cleanUpPost(Integer postId) {

        if (postId != null) {

            LOGGER.info("Cleaning up test post with ID: {}", postId);

            Response deleteResponse = deletePost(postId);

            deleteResponse.then()
                    .statusCode(anyOf(is(200), is(404)));
        }
    }
}
