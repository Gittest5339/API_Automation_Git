package GraphQL;
import io.restassured.*;
import static io.restassured.RestAssured.*;
public class Graphql{
	//create data through mutation
//	mutation{
//		  createLocation(location:{name:"abc",type:"eastern",dimension:"123456"})
//		  {
//		    id
//		  }
//		  createCharacter(character:{name:"aa",type:"west",status:"alive",species:"human",gender:"male",image:"xx",originId:11234,locationId:9878})
//		  {
//		    id
//		    
//		  }
//		  
//		}
	
//	{
//		  "data": {
//		    "createLocation": {
//		      "id": 29593,29594
//		    },
//		    "createCharacter": {
//		      "id": 21919,21920
//		    }
//		  }
//		}
	
	//retrieve data through query
//	query($characterId:Int!,$locationId:Int!){
//		 location(locationId:$locationId){
//		  name
//		} 
//		  character(characterId:$characterId){
//		    status
//		    species
//		  }
//		}
//	{
//		  "characterId":21919,
//		"locationId":29593
//		}
	//response
//	{
//		  "data": { 
//		    "location": {
//		      "name": "abc"
//		    },
//		    "character": {
//		      "status": "alive",
//		      "species": "human"
//		    }
//		  }
//		}
	
	public static void main(String[] args) {
		GraphqlPayload g= new GraphqlPayload();
		String payload = """
				{
				  "query": "mutation($locationame:String!,$charactername:String!){ createLocation(location:{name:$locationame,type:\\\"east\\\",dimension:\\\"9767\\\"}){ id } createCharacter(character:{name:$charactername,type:\\\"east\\\",status:\\\"alive\\\",species:\\\"human\\\",gender:\\\"female\\\",image:\\\"yy\\\",originId:987,locationId:9878}){ id } }",
				  "variables": {
				    "locationame": "ftft",
				    "charactername": "cc"
				  }
				}
				""";
		//query payload
		given().log().all().
		header("content-type","application/json").
		body(g.querypayload(21919, 29593)).
		when().post("https://rahulshettyacademy.com/gq/graphql").
		then().assertThat().statusCode(200);
		
		//mutation
		given().log().all().
		header("content-type","application/json").
		body(payload).
		when().post("https://rahulshettyacademy.com/gq/graphql").
		then().assertThat().statusCode(200);
		
	}

}