


import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PetStorePostRequest {

    public static void main(String[] args) {

        // Base URI
        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        // Create request specification
        RequestSpecification request = RestAssured.given();

        // Add header
        request.header("Content-Type", "application/json");

        // Add JSON body
        String newPetJson = "{ \"id\": 10001, \"name\": \"Doggie\", \"status\": \"available\" }";
        request.body(newPetJson);

        // Send POST request
        Response response = request.post("/pet");

        // Print response body
        System.out.println("Response Body: " + response.asPrettyString());

        // Print status code
        System.out.println("Status Code: " + response.getStatusCode());
    }
}