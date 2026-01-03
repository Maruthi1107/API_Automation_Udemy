package UserManagement;

import com.github.fge.jsonschema.messages.JsonSchemaValidationBundle;
import org.testng.annotations.Test;

import java.io.File;

import static io.restassured.RestAssured.given;

public class jsonSchemaValidation {
    @Test
    public void jsonValidation(){
        File schema= new File("resources/exceptedJson.json");
        given()
                .when()
                .get("https://fakestoreapi.com/Products/1")
                .then()
                .assertThat().statusCode(200).body(JsonSche)




    }
}
