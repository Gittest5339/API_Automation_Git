package StepDefinitions;

import static io.restassured.RestAssured.given;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;
import POJO_Classes.Serialization_pojo;
import POJO_Classes.Serialization_subclass;
import Testdata.APIEndpoint;
import Testdata.AddPlace;
import Testdata.Jsonpathc;
import Testdata.RequestSpecificationdata;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import junit.framework.Assert;
public class Stepdef{
	RequestSpecification r1;
	AddPlace p = new AddPlace();
	static String placeid;
	static Response r2;
	RequestSpecificationdata rs = new RequestSpecificationdata();
	
	@Given("Set the Payload with {string} {string}")
	public void set_the_payload_with(String name, String website) throws IOException {
	//p.addplacedata();	
	//RestAssured.baseURI = "https://rahulshettyacademy.com/maps";
	//rs 
	
	//rs.Request_Specification();
	
	  //POST
//	String response =given().log().all().queryParam("key", "qaclick123").header("Content-Type","application/json")
//	.body(sp).
//	when().post("/api/place/add/json").
//	then().extract().response().asString();
//	System.out.println(response);
//	JsonPath js = new JsonPath(response);
//	String placeid = js.getString("place_id");
//	System.out.println(placeid);
//	
	

	 r1 = given().spec(rs.Request_Specification()).body(p.addplacedata(name,website));	
	
//	String r3 = r2.asString();
//	System.out.println(r3);
}
	@When("place api is hit with {string} and method {string}")
	public void place_api_is_hit_with_and_method(String endpoint, String method) throws IOException {
		APIEndpoint end_uri=APIEndpoint.valueOf(endpoint);
		System.out.println(method);
	System.out.println(end_uri.getendpoint());
	System.out.println(r1);
	
	if(method.equalsIgnoreCase("Post")) {
	 r2 = 	r1.when().post(end_uri.getendpoint());
	 
	}
	else if(method.equalsIgnoreCase("get")) {

//RequestSpecification getReq = given().spec(rs.Request_Specification());
//        r2 = getReq.when().get(end_uri.getendpoint());
		//r2 = given().spec(rs.Request_Specification()).queryParam("key", placeid);
        r2 = 	r1.when().get(end_uri.getendpoint());;

	}
	else if (method.equalsIgnoreCase("delete")) {
		r2 =r1.when().delete(end_uri.getendpoint());
	}
}
@Then("I want to assert {string} as {string}")
public void i_want_to_assert_as(String keyname, String expectedvalue) {
	ResponseSpecification response1 = new ResponseSpecBuilder().expectStatusCode(200).build();
	String resp =r2.then().spec(response1).extract().response().asString();
	System.out.println(resp);
//	String k =rs.jsonconvert(resp, keyname);
//	System.out.println(k);
	//jsc.jsonconvert(resp, keyname);
	JsonPath js = new JsonPath(resp);
	String status = js.getString("status");
	String scope = js.get("scope");
	String key=js.getString(keyname);
	placeid=js.getString("place_id");
	System.out.println(scope);
	System.out.println(status);
assertEquals(expectedvalue,key);
}

@Then("I want to validate {string} when api hit with {string}")
public void i_want_to_validate_when_api_hit_with(String expectedname, String getendpoint) throws IOException {
   //first form reqbody with reqspec we have queryparam
  //when hit api with get call
//extract name from get place response 
	//placeid=rs.jsonconvert(r2, "place_id");
	
	r1=given().spec(rs.Request_Specification()).queryParam("place_id", placeid).queryParam("key","qaclick123");
	//req body formed
	place_api_is_hit_with_and_method(getendpoint,"get");
	//hit api with get also done
	String responseofget = r2.asString();
	JsonPath js = new JsonPath(responseofget);
String name=	js.getString("name");
System.out.println(name);
assertEquals(expectedname,name);
	
	
}

@Given("Set the Payload with delete data")
public void set_the_payload_with_delete_data() throws IOException {
    r1=given().spec(rs.Request_Specification()).body(p.DeletePlace(placeid));
    String s= p.DeletePlace(placeid);
    System.out.println(s);
}

}