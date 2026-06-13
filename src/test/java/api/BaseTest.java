package api;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {

    protected static RequestSpecification spec;

    @BeforeAll
    static void setup() {
        // Override with -DbaseUri=... to point at a different host.
        String baseUri = System.getProperty("baseUri", "https://dummyjson.com");
        spec = new RequestSpecBuilder()
                .setBaseUri(baseUri)
                .setContentType(ContentType.JSON)
                .build();
    }
}
