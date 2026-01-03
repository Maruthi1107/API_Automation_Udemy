package UserManagement;

import core.statusCode;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

public class getPostmanEcho {
    @Test
    public void validateResponseBodyGetBasicAuth() {
        Response res = given()
                .auth()
                .basic("postman", "password")
                .when()
                .get("https://postman-echo.com/basic-auth");
        int actualStatusCode = res.statusCode();
        assertEquals(actualStatusCode, 200);
        System.out.println(res.body().asString());


    }
    @Test
    public void validateResponseBodyGetDigestAuth() {
        Response res = given()
                .auth()
                .basic("postman", "password")
                .when()
                .get("https://postman-echo.com/digest-auth");
        int actualStatusCode = res.statusCode();
        assertEquals(actualStatusCode, statusCode.SUCCESS.code);
        System.out.println(res.body().asString());


    }

}
