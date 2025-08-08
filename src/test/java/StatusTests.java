import org.junit.jupiter.api.Test;
import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.hasKey;
import static org.hamcrest.Matchers.is;

public class StatusTests {
    /*
        1. Make request to https://selenoid.autotests.cloud/status
        2. Get response {"total":5,"used":0,"queued":0,"pending":0, ...
        3. Check total is 5
     */
    //только тест
    @Test
    void checkTotal5 () {
        get("https://selenoid.autotests.cloud/status")
                .then()
                .body("total", is(5));
    }
    //есть логи ответа
    @Test
    void checkTotalWithResponceLogs () {
        get("https://selenoid.autotests.cloud/status")
                .then()
                .log().all()
                .body("total", is(5));
    }
    //есть и логи запроса и ответа
    @Test
    void checkTotalWithLogs () {
        given()
                .log().all()
                .get("https://selenoid.autotests.cloud/status")
                .then()
                .log().all()
                .body("total", is(5));
    }
    @Test
    void checkTotalWithUriLogs () {
        given()
                .log().uri()//от запроса логируется url только
                .get("https://selenoid.autotests.cloud/status")
                .then()
                .log().body()//от ответа логируется только body
                .body("total", is(5));
    }
    @Test
    void checkTotalWithStatusLogs () {
        given()
                .log().uri()
                .get("https://selenoid.autotests.cloud/status")
                .then()
                .log().status()
                .log().body()
                .statusCode(200)//значит ждем код 200 в ответе
                .body("total", is(5))
                .body("browsers.chrome", hasKey("127.0"));
    }
}
