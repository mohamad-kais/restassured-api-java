package api;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.anyOf;
import static org.hamcrest.Matchers.is;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

class CartTests extends BaseTest {

    @Test
    void getCart() {
        given().spec(spec)
            .when()
                .get("/carts/1")
            .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("userId", notNullValue())
                .body("products.size()", greaterThan(0));
    }

    @Test
    void addCart() {
        given().spec(spec)
                .body("{\"userId\":1,\"products\":[{\"id\":1,\"quantity\":4}]}")
            .when()
                .post("/carts/add")
            .then()
                .statusCode(anyOf(is(200), is(201)))
                .body("userId", equalTo(1))
                .body("products", notNullValue());
    }
}
