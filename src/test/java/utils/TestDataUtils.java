package utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import model.Post;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.stream.Stream;

public class TestDataUtils {

    private TestDataUtils() {
        // Utility class
    }

    public static Stream<Post> loadPostsFromJson(String resourcePath)
            throws IOException {

        ObjectMapper mapper = new ObjectMapper();

        try (InputStream inputStream =
                     TestDataUtils.class.getClassLoader()
                             .getResourceAsStream(resourcePath)) {

            if (inputStream == null) {
                throw new IOException(
                        "Test data file not found: " + resourcePath
                );
            }

            Post[] posts = mapper.readValue(inputStream, Post[].class);

            return Arrays.stream(posts);
        }
    }
}
