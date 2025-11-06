package com.Labcorp_RestAssuredApi.stepdefinations;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

import io.restassured.specification.RequestSpecification;

public class postRequestStepdefs {
	
	String payload  = "{\r\n"
			+ "  &quot;order_id&quot;: &quot;12345&quot;,\r\n"
			+ "  &quot;customer&quot;: {\r\n"
			+ "    &quot;name&quot;: &quot;Jane Smith&quot;,\r\n"
			+ "    &quot;email&quot;: janesmith@example.com,\r\n"
			+ "    &quot;phone&quot;: &quot;1-987-654-3210&quot;,\r\n"
			+ "    &quot;address&quot;: {\r\n"
			+ "      &quot;street&quot;: &quot;456 Oak Street&quot;,\r\n"
			+ "      &quot;city&quot;: &quot;Metropolis&quot;,\r\n"
			+ "      &quot;state&quot;: &quot;NY&quot;,\r\n"
			+ "      &quot;zipcode&quot;: &quot;10001&quot;,\r\n"
			+ "      &quot;country&quot;: &quot;USA&quot;\r\n"
			+ "    }\r\n"
			+ "  },\r\n"
			+ "  &quot;items&quot;: [\r\n"
			+ "    {\r\n"
			+ "      &quot;product_id&quot;: &quot;A101&quot;,\r\n"
			+ "      &quot;name&quot;: &quot;Wireless Headphones&quot;,\r\n"
			+ "      &quot;quantity&quot;: 1,\r\n"
			+ "      &quot;price&quot;: 79.99\r\n"
			+ "    },\r\n"
			+ "    {\r\n"
			+ "      &quot;product_id&quot;: &quot;B202&quot;,\r\n"
			+ "      &quot;name&quot;: &quot;Smartphone Case&quot;,\r\n"
			+ "      &quot;quantity&quot;: 2,\r\n"
			+ "      &quot;price&quot;: 15.99\r\n"
			+ "    }\r\n"
			+ "  ],\r\n"
			+ "  &quot;payment&quot;: {\r\n"
			+ "    &quot;method&quot;: &quot;credit_card&quot;,\r\n"
			+ "    &quot;transaction_id&quot;: &quot;txn_67890&quot;,\r\n"
			+ "    &quot;amount&quot;: 111.97,\r\n"
			+ "    &quot;currency&quot;: &quot;USD&quot;\r\n"
			+ "  },\r\n"
			+ "  &quot;shipping&quot;: {\r\n"
			+ "    &quot;method&quot;: &quot;standard&quot;,\r\n"
			+ "    &quot;cost&quot;: 5.99,\r\n"
			+ "    &quot;estimated_delivery&quot;: &quot;2024-11-15&quot;\r\n"
			+ "  },\r\n"
			+ "  &quot;order_status&quot;: &quot;processing&quot;,\r\n"
			+ "  &quot;created_at&quot;: &quot;2024-11-07T12:00:00Z&quot;\r\n"
			+ "}";
	
	RequestSpecification reqspec;
	Response res;

@Given("user have Post request")
public void user_have_post_request() {
	reqspec = new RequestSpecBuilder()
			.setBaseUri("http://echo.free.beeceptor.com/samplerequest?author=beeceptor")
			.setContentType(ContentType.JSON)
			.build();
}

@When("user send request Post Api")
public void user_send_request_post_api() {
	res = given().spec(reqspec).body(payload).when().post();
	res.then().log().all();
}

@Then("user should see {int} as status code")
public void user_should_see_as_status_code(Integer int1) {
	assertEquals(res.getStatusCode(), int1,"status code not matching");
	System.out.println("status code :"+res.getStatusCode());
}

@Then("user Should verify customer info, payment and product information in response")
public void user_should_verify_customer_info_payment_and_product_information_in_response() {
	assertTrue(res.asString().contains("Jane Smith"));
    assertTrue(res.asString().contains("credit_card"));
    assertTrue(res.asString().contains("Wireless Headphones"));
}




}
