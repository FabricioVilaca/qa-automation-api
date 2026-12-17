package tests;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import utils.PostTestUtils;

public class GetInvalidPostTest extends BaseTest {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(GetInvalidPostTest.class);

    @ParameterizedTest
    @ValueSource(strings = {"abc", "@#$", "invalid"})
    void shouldReturn404ForNonNumericPostId(String invalidId) {

        LOGGER.info("Testing GET with non-numeric post ID: {}", invalidId);

        PostTestUtils.getPostWithInvalidId(invalidId)
                .then()
                .statusCode(404);

        LOGGER.info("Non-numeric post ID '{}' correctly returned 404", invalidId);
    }

    @ParameterizedTest
    @ValueSource(strings = {"-1", "999999"})
    void shouldReturn404ForNonExistingPostId(String postId) {

        LOGGER.info("Testing GET with non-existing post ID: {}", postId);

        PostTestUtils.getPostWithInvalidId(postId)
                .then()
                .statusCode(404);

        LOGGER.info("Non-existing post ID '{}' correctly returned 404", postId);
    }

    @ParameterizedTest
    @ValueSource(strings = {"0", "1.5", "999999999999999999999"})
    void shouldReturn404ForInvalidNumericPostId(String postId) {

        LOGGER.info("Testing GET with invalid numeric post ID: {}", postId);

        PostTestUtils.getPostWithInvalidId(postId)
                .then()
                .statusCode(404);

        LOGGER.info("Invalid numeric post ID '{}' correctly returned 404", postId);
    }

}
