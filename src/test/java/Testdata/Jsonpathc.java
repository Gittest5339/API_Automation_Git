package Testdata;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;

public class Jsonpathc{
	public String jsonconvert(Response response,String key) {
		String r1 = response.asString();
		JsonPath js = new JsonPath(r1);
		return js.get(key).toString();
	}
}