package StepDefinitions;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.restassured.specification.RequestSpecification;

public class Hooks{
	//first commmit to git through github desktop
	//created first branch using github desktop
	Stepdef s= new Stepdef();
	@Before("@DeletePlace")
	
	
	public void executebeforeDElete() throws IOException {
		if(s.placeid == null) {
		//@Given("Set the Payload with {string} {string}")
		s.set_the_payload_with("test","https://rahulshettyacademy.com/maps")  ;
		s.place_api_is_hit_with_and_method("AddPlace","POST");
		s.i_want_to_assert_as("status", "OK");
		
		
	}
	}
	}
	
