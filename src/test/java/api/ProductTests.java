package api;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.lessThanOrEqualTo;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.notNullValue;

class ProductTests extends BaseTest {

    @Test
    void listIsPaginated() {
        given().spec(spec)
                .queryParam("limit", 10)
            .when()
                .get("/products")
            .then()
                .statusCode(200)
                .body("total", greaterThan(0))
                .body("products.size()", lessThanOrEqualTo(10))
                .body("products[0].id", notNullValue())
                .body("products[0].title", notNullValue());
    }

    @Test
    void getSingleProduct() {
        given().spec(spec)
            .when()
                .get("/products/1")
            .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("title", notNullValue())
                .body("price", notNullValue());
    }

    @Test
    void searchReturnsResults() {
        given().spec(spec)
                .queryParam("q", "phone")
            .when()
                .get("/products/search")
            .then()
                .statusCode(200)
                .body("products", notNullValue());
    }

    @Test
    void missingProductReturns404() {
        given().spec(spec)
            .when()
                .get("/products/0")
            .then()
                .statusCode(404);
    }
}
