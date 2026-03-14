import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class SsampleAPITest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RestAssured.baseURI="http://www.google.com";
		
		RequestSpecification request= RestAssured.given();
		
		Response response=request.get();
		
		System.out.println(response.asString());
		
		System.out.println(response.statusCode());

	}

}
