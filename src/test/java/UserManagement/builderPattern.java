package UserManagement;


import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;

public class builderPattern {
    RequestSpecification requestSpecification;
    @Test
    public void buidPatternImplementation() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com/posts";

    }

}
