


import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class PetStoreCRUD {

    public static void main(String[] args) {

        // Base URI
        RestAssured.baseURI = "https://petstore.swagger.io/v2";

        // ------------------ 1. CREATE PET ------------------
        String newPetJson = "{ \"id\": 9999, \"name\": \"Doggie\", \"status\": \"available\" }";

        Response createResponse =
            given()
                .header("Content-Type", "application/json")
                .body(newPetJson)
            .when()
                .post("/pet")
            .then()
                .statusCode(200)
                .body("id", equalTo(9999))
                .body("name", equalTo("Doggie"))
                .extract().response();

        System.out.println("CREATE Response: " + createResponse.asPrettyString());

        // ------------------ 2. GET PET ------------------
        Response getResponse =
            given()
            .when()
                .get("/pet/9999")
            .then()
                .statusCode(200)
                .body("name", equalTo("Doggie"))
                .body("status", equalTo("available"))
                .extract().response();

        System.out.println("GET Response: " + getResponse.asPrettyString());

        // ------------------ 3. UPDATE PET ------------------
        String updatePetJson = "{ \"id\": 9999, \"name\": \"Doggie\", \"status\": \"sold\" }";

        Response updateResponse =
            given()
                .header("Content-Type", "application/json")
                .body(updatePetJson)
            .when()
                .put("/pet")
            .then()
                .statusCode(200)
                .body("status", equalTo("sold"))
                .extract().response();

        System.out.println("UPDATE Response: " + updateResponse.asPrettyString());

        // ------------------ 4. DELETE PET ------------------
        Response deleteResponse =
            given()
            .when()
                .delete("/pet/9999")
            .then()
                .statusCode(200)
                .extract().response();

        System.out.println("DELETE Response: " + deleteResponse.asPrettyString());

        // ------------------ 5. VALIDATE DELETION ------------------
        Response validateResponse =
            given()
            .when()
                .get("/pet/9999")
            .then()
                .statusCode(404) // ✅ Pet should not exist anymore
                .extract().response();

        System.out.println("VALIDATE Deletion Response: " + validateResponse.asString());
    }
}