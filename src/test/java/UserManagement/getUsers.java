package UserManagement;

import Utilis.jsonReader;
import Utilis.propertyFileReder;
import core.statusCode;
import io.restassured.RestAssured;
import io.restassured.http.Cookie;
import io.restassured.http.Cookies;
import io.restassured.http.Header;
import io.restassured.http.Headers;
import io.restassured.response.Response;
import org.json.simple.JSONArray;
import org.json.simple.parser.ParseException;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import static Utilis.jsonReader.getJsonArray;
import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;

public class getUsers {
    @Test
    public void getUsersData() {
        given().
                when().get("https://fakestoreapi.com/products")
                .then().
                assertThat()
                .statusCode(200);
    }

    @Test
    public void validateGetResponseBody() {
        // set base URI for the API
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
        // send a GET request and validate the response body using then
        given()
                .when()
                .get("/todos/1")
                .then()
                .assertThat()
                .statusCode(200)
                .body(not(isEmptyString()))
                .body("title", equalTo("delectus aut autem"))
                .body("userId", equalTo(1));


    }

    public void validateResponseHasItems() {
        // Set base URI for the API
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // Send a GET request and store the response in a variable
        Response response =
                given()
                        .when()
                        .get("/posts")
                        .then()
                        .extract()
                        .response();

        // Use Hamcrest to check that the response body contains specific items
        assertThat(response.jsonPath().getList("title"), hasItems("sunt aut facere repellat provident occaecati excepturi optio reprehenderit", "qui est esse"));
    }

    @Test
    public void validateResponseHasSize() {
        // Set base URI for the API
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // Send a GET request and store the response in a variable
        Response response = given()
                .when()
                .get("/comments")
                .then()
                .extract()
                .response();

        // Use Hamcrest to check that the response body has a specific size
        assertThat(response.jsonPath().getList(""), hasSize(500));
    }


    @Test()
    public void validateStatusCodeGetUser() {
        System.out.println("*****************");
        Response resp =
                given()
                        .queryParam("page", 2)
                        .when()
                        .get("https://fakestoreapi.com/products");
        int actualStatusCode = resp.statusCode();  //RestAssured
        assertEquals(actualStatusCode, 200); //Testng
    }

    @Test
    public void testGetuserListWithHeader() {

        given().header("Content-Type", "application/json")
                .when()
                .get("https://fakestoreapi.com/products")
                .then()
                .statusCode(200);
        System.out.println("testGetuserListWithHeader");
    }

    @Test
    public void testGetuserWithTwoHeader() {

        given().header("Autherization", "bearer xys")
                .header("Content-Type", "application/json")

                .when()
                .get("https://fakestoreapi.com/products")
                .then()
                .statusCode(200);
        System.out.println("testGetuserWithTwoHeader excuted successfully");
    }

    @Test
    public void testWithTwoHeadersWithMap() {

        // create a map to hold headers
        Map<String, String> headers1 = new HashMap<>();
        headers1.put("Authorization", "bearer xyszz");
        headers1.put("Content-Type", "application/json");
        given()
                .headers(headers1)
                .when()
                .get("https://fakestoreapi.com/products")
                .then()
                .statusCode(200);
        System.out.println("testWithTwoHeadersWithMap excuted successfully");
    }

    @Test
    public void fetchWithHeaders() {
        Response response = given()
                .when()
                .get("https://fakestoreapi.com/products")
                .then()
                .extract().response();
        Headers headers = response.getHeaders();
        for (Header h : headers) {
            if (h.getName().contains("Server")) {
                System.out.println(h.getName() + " :" + h.getValue());
                assertEquals(h.getValue(), "cloudflare");
                System.out.println("fetchWithHeaders excuted successfully");
            }
        }
    }

    @Test
    public void testUseCookies() {
        given()
                .cookie("test", "testing1")
                .cookie("test2", "testing2")
                .when()
                .get("https://fakestoreapi.com/products")
                .then()
                .statusCode(200);
        System.out.println("testUseCookies executed successfully");
    }


    @Test
    public void testFetchCookies() {
        Response response =
                given()
                        .when()
                        .get("https://fakestoreapi.com/products")
                        .then()
                        .extract().response();
        Map<String, String> cookies = response.getCookies();
//        Cookies cook= response.getDetailedCookies();
//        cook.getValue("Server");
//        assertEquals(cook.getValue("Server"),"cloudflare");
        assertThat(cookies, hasKey("ASESSIONID"));
        assertThat(cookies, hasValue("ABCDEFG"));

        System.out.println("testUseCookies executed successfully");
    }






    @Test
    public void verifyStatusCOdeDelete() {
        Response res = given().delete("https://reqres.in/api/users");
        assertEquals(res.statusCode(), 204);
        System.out.println("verifyStatusCOdeDelete executed successfully");
    }

    @Test()
    public void verifyStatusCodeDelete1() {
        Response resp = given()
                .header("x-api-key", "reqres-free-v1")
                .delete("https://reqres.in/api/users/2");
        assertEquals(resp.getStatusCode(), 204);
        System.out.println("verifyStatusCodeDelete executed successfully");
    }

    @Test
    public void validateWithTestDataFromJson() throws IOException, ParseException {
        String userName = jsonReader.getTestData("username");
        String Password = jsonReader.getTestData("password");
        System.out.println(userName + Password);
        Response res = given()
                .auth()
                .basic(userName, Password)
                .when()
                .get("https://postman-echo.com/digest-auth");
        int actualStatusCode = res.statusCode();
        assertEquals(actualStatusCode, 200);
        System.out.println("validateWithTestDataFromJson");









    }


    @Test
    public void validateWithPropertyFile() {
        String serverUrl = propertyFileReder.PropertyReader("environment.properties", "fakeStore_Server");
        System.out.println("server" + serverUrl);

        given().
                when().get(serverUrl)
                .then().
                assertThat()
                .statusCode(200);
        System.out.println("validateWithPropertyFile executed successfully");
    }
    @Test
    public void validateWithPropertyFileAndTestData() throws IOException, ParseException {
        String serverUrl = propertyFileReder.PropertyReader("environment.properties", "fakeStore_Server");
        String endpoint=jsonReader.getTestData("endpoint");
        String URL=serverUrl+endpoint;
        System.out.println("URL_full" + URL);

        given().
                when().get(URL)
                .then().
                assertThat()
                .statusCode(200);
        System.out.println("validateWithPropertyFileAndTestData executed successfully"+URL);
    }

    @DataProvider (name="testdata")
        public Object[][] getTestData(){
        return new Object[][]{
                {"1","jhon"},
                {"2","joe"},
                {"3","Bob"}
        };
        }
       @Test(dataProvider = "testdata")
    @Parameters({"id","name"})
    public void testEndpoint(String id, String name){
        System.out.println("*****************");
        Response resp =
                given()
                        .queryParam("page", id)
                        .queryParam("name", name)
                        .when()
                        .get("https://fakestoreapi.com/products");
        int actualStatusCode = resp.statusCode();  //RestAssured
        assertEquals(actualStatusCode, 200); //Testng
        System.out.println(id+ name);
    }
    public void test() throws IOException, ParseException {
        jsonReader.getJsonArrayData("technnology",2);
        JSONArray jsonArr= getJsonArray("contact");
        Iterator<String>itr= jsonArr.iterator();
        while(itr.hasNext()){
            System.out.println(itr.hasNext());
        }
    }

    @Test
    public void softAssertion(){
        System.out.println("softassertion");
        softAssertionUtil.assertTrue
    }
}