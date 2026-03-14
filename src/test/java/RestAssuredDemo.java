
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class RestAssuredDemo {
    public static void main(String[] args) {

        // Set Base URI
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";

        // GET request with validation
        given()
            .when()
                .get("/posts/1")
            .then()
                .statusCode(200) // ✅ Validate status code
                .body("userId", equalTo(1)) // ✅ Validate JSON field
                .body("id", equalTo(1))     // ✅ Validate another field
                .body("title", notNullValue()); // ✅ Ensure title exists

        // Capture response for printing
        Response response = get("/posts/1");
        System.out.println("Response Body: " + response.asString());
        System.out.println("Status Code: " + response.getStatusCode());
    }
}