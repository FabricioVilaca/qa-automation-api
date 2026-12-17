package tests;

import config.ApiConfig;
import org.junit.jupiter.api.BeforeAll;

public abstract class BaseTest {

    @BeforeAll
    static void setupAll() {
        ApiConfig.init();
    }
}
