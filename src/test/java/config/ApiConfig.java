package config;

import io.restassured.RestAssured;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ApiConfig {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(ApiConfig.class);

    private static final String DEFAULT_BASE_URL = "http://localhost:3000";

    private ApiConfig() {
        // Utility class
    }

    public static void init() {

        RestAssured.baseURI = System.getProperty(
                "api.baseUrl",
                System.getenv().getOrDefault("API_BASE_URL", DEFAULT_BASE_URL)
        );

        RestAssured.enableLoggingOfRequestAndResponseIfValidationFails();
        LOGGER.info("REST Assured base URI configured: {}", RestAssured.baseURI);
    }
}
