package UserManagement;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import java.io.File;
import static io.restassured.RestAssured.given;

public class uploadFIle {
    @Test
    public void uploadFileExample(){
        File file= new File("resources/demo.txt");
        Response response= given()
                .multiPart("file",file)
                .when()
                .get("https://fakestoreapi.com/docs");
        System.out.println(response.getStatusCode());
    }
}
