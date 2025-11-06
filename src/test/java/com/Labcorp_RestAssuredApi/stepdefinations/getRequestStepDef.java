package com.Labcorp_RestAssuredApi.stepdefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.*;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertNotNull;

public class getRequestStepDef {
	

	RequestSpecification reqspec;
	Response res;
	
@Given("user have the Api endpoint")
public void user_have_the_api_endpoint() {
	reqspec = new RequestSpecBuilder()
			.setBaseUri("https://echo.free.beeceptor.com/sample-request?author=beeceptor")
			.setContentType(ContentType.JSON)
			.build();
}

@When("user sends Get Api request")
public void user_sends_get_api_request() {

	 res  = given().spec(reqspec).when().get();
	res.then().log().all();
}

@Then("user should see {int} response code")
public void user_should_see_response_code(Integer int1) {
	assertEquals(res.getStatusCode(), int1,"status code is mismatch");
}

@Then("user should verify the fields {string}, {string} and all headers in the response")
public void user_should_verify_the_fields_and_all_headers_in_the_response(String string, String string2) {
	String path = res.jsonPath().getString("path");
	String ip = res.jsonPath().getString("ip");
	
	assertNotNull(path," path is not present");
	assertNotNull(ip,"ip is not present");
	
	System.out.println("path :"+path+ "    "+"ip :"+ip);
	}


}
