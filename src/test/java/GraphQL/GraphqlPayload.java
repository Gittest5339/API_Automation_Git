package GraphQL;
public class GraphqlPayload{
	public static String querypayload(int locationid,int charid) {
		String query =String.format("""
				{
  "query": "query{ location(locationId:%d){ name } character(characterId:%d){ status species } }",
  "variables": {
    "characterId": 1,
    "locationId": 2
  }
}
	""",locationid,charid);
		return query;
	}
}