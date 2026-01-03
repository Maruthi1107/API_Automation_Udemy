package UserManagement;


import core.statusCode;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import pojo.cityRequest;
import pojo.postRequestBody;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;


public class postUsers {
    @Test
    public void validatePostWithString(){

        Response response= given()
                .header("Content-Type","application/json")
                .body("{\"id\":0,\"title\":\"string\",\"price\":0.1,\"description\":\"string\",\"category\":\"string\",\"image\":\"http://example.com\"}")
                .when()
                .post("https://fakestoreapi.com/products");
        assertEquals(response.getStatusCode(), statusCode.CREATED.code);
        System.out.println("validatePostWithString excutes successfully");
        System.out.println(response.getBody().asString());

    }
    @Test
    public void validatePutWithString(){

        Response response= given()
                .header("Content-Type","application/json")
                .body("{\"id\":21,\"title\":\"maruthi\",\"price\":0.1,\"description\":\"msd\",\"category\":\"books\",\"image\":\"http://example.com\"}")
                .when()
                .post("https://fakestoreapi.com/products");
        assertEquals(response.getStatusCode(), statusCode.SUCCESS.code);
        System.out.println("validatePostWithString excutes successfully");
        System.out.println(response.getBody().asString());

    }
    @Test
    public void validatePatchWithString(){

        Response response= given()
                .header("Content-Type","application/json")
                .body("{\"id\":27,\"title\":\"maruthi\",\"price\":0.1,\"description\":\"msd\",\"category\":\"books\",\"image\":\"http://example.com\"}")
                .when()
                .post("https://fakestoreapi.com/products");
        assertEquals(response.getStatusCode(), statusCode.SUCCESS.code);
        System.out.println("validatePostWithString excutes successfully");
        System.out.println(response.getBody().asString());

    }
    @Test
    public void validatePatchWithPogo(){
        postRequestBody reqBody= new postRequestBody();
        reqBody.setJob("SDET");
        reqBody.setName("TCS");

        Response response= given()
                .header("Content-Type","application/json")
                .body(reqBody)
                .when()
                .post("https://fakestoreapi.com/products");
        assertEquals(response.getStatusCode(), statusCode.SUCCESS.code);
        System.out.println("validatePostWithString excutes successfully");
        System.out.println(response.getBody().asString());

    }
    @Test
    public void validatePatchWithPogoList(){
        List<String> listLanguages= new ArrayList<>();
        listLanguages.add("java");
        listLanguages.add("python");

        postRequestBody reqBody= new postRequestBody();
        reqBody.setJob("SDET");
        reqBody.setName("TCS");
        reqBody.setLanguages(listLanguages);

        Response response= given()
                .header("Content-Type","application/json")
                .body(reqBody)
                .when()
                .post("https://fakestoreapi.com/products");
        assertEquals(response.getStatusCode(), statusCode.SUCCESS.code);
        System.out.println("validatePatchWithPogoList excutes successfully");
        System.out.println(response.getBody().asString());

    }

    @Test
    public void validatePatchWithPogoList2(){
        List<String> listLanguages= new ArrayList<>();
        listLanguages.add("java");
        listLanguages.add("python");
        cityRequest cityRequests1=new cityRequest();
        cityRequests1.setTemperature("30");
        cityRequests1.setName("banglore");
        cityRequest cityRequests2=new cityRequest();
        cityRequests2.setTemperature("80");
        cityRequests2.setName("mumbai");
        List<cityRequest> cityRequestList= new ArrayList<>();
        cityRequestList.add(cityRequests1);
        cityRequestList.add(cityRequests2);

        postRequestBody reqBody= new postRequestBody();
        reqBody.setJob("SDET");
        reqBody.setName("TCS");
        reqBody.setLanguages(listLanguages);
        reqBody.setCityRequests(cityRequestList);

        Response response= given()
                .header("Content-Type","application/json")
                .body(reqBody)
                .when()
                .post("https://fakestoreapi.com/products");
        assertEquals(response.getStatusCode(), statusCode.SUCCESS.code);
        System.out.println("validatePatchWithPogoList excutes successfully");
        System.out.println(response.getBody().asString());

    }
}
