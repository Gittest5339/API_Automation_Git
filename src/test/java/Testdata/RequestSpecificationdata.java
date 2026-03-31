package Testdata;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Properties;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RequestSpecificationdata{
	public static RequestSpecification req;
	public RequestSpecification Request_Specification() throws IOException {
		if(req ==null) {
		PrintStream logfile = new PrintStream(new FileOutputStream("logReqResp.txt"));
		req = (RequestSpecification) new RequestSpecBuilder().setContentType(ContentType.JSON)
				.setBaseUri(getpropvalue("baseuri"))
				.addQueryParam("key", "qaclick123").
				addFilter(RequestLoggingFilter.logRequestTo(logfile)).
				addFilter(ResponseLoggingFilter.logResponseTo(logfile))
				.build();
		return req;
	}
		//once req is printed i.e; once log file is generated instead of creating new file if terminates and whenever spec is called in given
		//it gets printed in same file
		return req;
		}
	
	public static String getpropvalue(String key) throws IOException {
		Properties p = new Properties();
		FileInputStream f = new FileInputStream("C:/Users/PravalikaPalem/Eclipse/Cucumber_Practice/data.properties");
		p.load(f);
		return p.getProperty(key);
	}
	
		public static String jsonconvert(Response response,String key) {
			String r1 = response.asString();
			JsonPath js = new JsonPath(r1);
			return js.get(key).toString();
		}
}
