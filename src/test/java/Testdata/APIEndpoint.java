package Testdata;

public enum APIEndpoint {
	
 AddPlace("/api/place/add/json"),
 DeletePlace("/api/place/delete/json"),
 GetPlace("/api/place/get/json");
	String endpoint;
	APIEndpoint(String endpoint) {
		this.endpoint = endpoint;
	}
public String getendpoint() {
	return endpoint;
}

}
