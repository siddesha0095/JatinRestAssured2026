

import io.restassured.RestAssured;
import io.restassured.http.Header;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class PhoenixLoginAPIRequest {
    public static void main(String[] args) {

        // ✅ STEP 1: Register a user first (one time only)
        RestAssured.baseURI = "https://practice.expandtesting.com/notes/api";
        RequestSpecification registerRequest = RestAssured.given();
//        registerRequest.header(new Header("Content-Type", "application/json"));
//        registerRequest.body("{\"name\":\"Test User\",\"email\":\"testuser909@test.com\",\"password\":\"TestPass@123\"}");
//        Response registerResponse = registerRequest.post("/users/register");
//        System.out.println("Register Response: " + registerResponse.asPrettyString());

        // ✅ STEP 2: Login and get token
        RequestSpecification loginRequest = RestAssured.given();
        loginRequest.header(new Header("Content-Type", "application/json"));
        loginRequest.body("{\"email\":\"testuser909@test.com\",\"password\":\"TestPass@123\"}");
        Response loginResponse = loginRequest.post("/users/login");
        System.out.println("Login Response: " + loginResponse.asPrettyString());

        // ✅ STEP 3: Extract token
        String token = loginResponse.jsonPath().getString("data.token");
        System.out.println("Extracted Token: " + token);

        // ✅ STEP 4: Use token in next request - Get user profile
        RequestSpecification profileRequest = RestAssured.given();
        profileRequest.header(new Header("Content-Type", "application/json"));
        profileRequest.header(new Header("x-auth-token", token));
        Response profileResponse = profileRequest.get("/users/profile");
        System.out.println("Profile Response: " + profileResponse.asPrettyString());
    }
}