
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PetStoreLoginExample {
    public static void main(String[] args) {

        // Set Base URI
        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        // Perform login request
        Response response = 
            given()
                .queryParam("username", "testuser")
                .queryParam("password", "testpass")
            .when()
                .get("/user/login")
            .then()
                .statusCode(200) // ✅ Validate status code
                .body("message", notNullValue()) // ✅ Ensure message exists
                .extract().response();

        // Print response details
        System.out.println("Response Body: " + response.asPrettyString());
        System.out.println("Status Code: " + response.getStatusCode());
    }
}