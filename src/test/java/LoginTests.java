import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static io.restassured.http.ContentType.JSON;
import static org.hamcrest.Matchers.hasKey;
import static org.hamcrest.Matchers.is;

public class LoginTests {
    /*
    1. Make request (POST) to https://reqres.in/api/login
        with body { "email": "eve.holt@reqres.in", "password": "cityslicka" }
    2. Get response { "token": "QpwL5tke4Pnpja7X4" }
    3. Check "token" is "QpwL5tke4Pnpja7X4" and status code 200
     */
    @Test
    void successfulLoginTest() {
        String authData = "{\"email\": \"eve.holt@reqres.in\", \"password\": \"cityslicka\"}";

        given()
                .body(authData)
                .contentType(JSON)
                .log().uri()
                .header("x-api-key", "reqres-free-v1")

                .when() //в блоке с when обычно только запрос
                .post("https://reqres.in/api/login")

                .then() // что проверяем?
                .log().status()
                .log().body()
                .statusCode(200)
                .body("token", is("QpwL5tke4Pnpja7X4"));
    }

    @Test
    void unsuccessfulLogin400Test() {
        String authData = "";

        given()
                .body(authData)
                .log().uri()
                .header("x-api-key", "reqres-free-v1")

                .when() //в блоке с when обычно только запрос
                .post("https://reqres.in/api/login")

                .then() // что проверяем?
                .log().status()
                .log().body()
                .statusCode(400)
                .body("error", is("Missing email or username"));
    }
    @Test
    void userNotFoundTest() {
        String authData = "{\"email\": \"eve231.holt@reqres.in\", \"password\": \"citys32131licka\"}";

        given()
                .body(authData)
                .contentType(JSON)
                .log().uri()
                .header("x-api-key", "reqres-free-v1")

                .when() //в блоке с when обычно только запрос
                .post("https://reqres.in/api/login")

                .then() // что проверяем?
                .log().status()
                .log().body()
                .statusCode(400)
                .body("error", is("user not found"));
    }
    @Test
    void MissingPasswordTest() {
        String authData = "{\"email\": \"eve.holt@reqres.in\"}";

        given()
                .body(authData)
                .contentType(JSON)
                .log().uri()
                .header("x-api-key", "reqres-free-v1")

                .when() //в блоке с when обычно только запрос
                .post("https://reqres.in/api/login")

                .then() // что проверяем?
                .log().status()
                .log().body()
                .statusCode(400)
                .body("error", is("Missing password"));
    }
    @Test
    void MissingLoginTest() {
        String authData = "{\"password\": \"citys32131licka\"}";

        given()
                .body(authData)
                .contentType(JSON)
                .log().uri()
                .header("x-api-key", "reqres-free-v1")

                .when() //в блоке с when обычно только запрос
                .post("https://reqres.in/api/login")

                .then() // что проверяем?
                .log().status()
                .log().body()
                .statusCode(400)
                .body("error", is("Missing email or username"));
    }
    @Test
    void unsuccessfulLogin415Test() {
        given()
                .log().uri()
                .header("x-api-key", "reqres-free-v1")
                .post("https://reqres.in/api/login")
                .then()
                .log().status()
                .log().body()
                .statusCode(415);
    }
}
