package api;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

// DummyJSON simulates writes: it doesn't persist, but it echoes the change back,
// which is enough to verify the request was shaped and accepted correctly.
class ProductLifecycleTests extends BaseTest {

    @Test
    void addProduct() {
        given().spec(spec)
                .body("{\"title\":\"QA Test Product\"}")
            .when()
                .post("/products/add")
            .then()
                .statusCode(anyOf(is(200), is(201)))
                .body("id", notNullValue())
                .body("title", equalTo("QA Test Product"));
    }

    @Test
    void updateProduct() {
        given().spec(spec)
                .body("{\"title\":\"Updated Title\"}")
            .when()
                .put("/products/1")
            .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("title", equalTo("Updated Title"));
    }

    @Test
    void deleteProduct() {
        given().spec(spec)
            .when()
                .delete("/products/1")
            .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("isDeleted", equalTo(true));
    }
}
