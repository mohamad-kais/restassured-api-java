package api;

import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

class AuthTests extends BaseTest {

    // Logs in with the documented demo user and returns the token.
    static String login() {
        Response res = given().spec(spec)
                .body("{\"username\":\"emilys\",\"password\":\"emilyspass\"}")
            .when()
                .post("/auth/login")
            .then()
                .statusCode(200)
                .body("username", equalTo("emilys"))
                .body("id", equalTo(1))
                .extract().response();

        String token = res.path("accessToken");
        if (token == null) {
            token = res.path("token"); // older field name
        }
        return token;
    }

    @Test
    void loginReturnsToken() {
        Assertions.assertNotNull(login(), "expected an auth token in the login response");
    }

    @Test
    void loginWithBadPasswordIsRejected() {
        given().spec(spec)
                .body("{\"username\":\"emilys\",\"password\":\"nope\"}")
            .when()
                .post("/auth/login")
            .then()
                .statusCode(400);
    }

    @Test
    void currentUserRequiresToken() {
        String token = login();
        given().spec(spec)
                .header("Authorization", "Bearer " + token)
            .when()
                .get("/auth/me")
            .then()
                .statusCode(200)
                .body("username", equalTo("emilys"));
    }
}
