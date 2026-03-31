package Testdata;

import java.util.ArrayList;
import java.util.List;

import POJO_Classes.Serialization_pojo;
import POJO_Classes.Serialization_subclass;

public class AddPlace{
	
	public Serialization_pojo addplacedata(String name,String website) {
	Serialization_pojo sp = new Serialization_pojo();
	sp.setAccuracy(50);
	sp.setName(name);
	sp.setPhone_number("(+91) 983 893 3937");
	sp.setAddress("29, side layout, cohen 09");
	sp.setWebsite(website);
	sp.setLanguage("French-IN");
	List<String> type= new ArrayList<String>();
	type.add("shoe park");
	type.add("shop");
	sp.setTypes(type);
	Serialization_subclass sc= new Serialization_subclass();
	sc.setLat(-38.383494);
	sc.setLng(33.427362);
	sp.setLocation(sc);
	return sp;
	
	}
	
	public String DeletePlace(String placeid) {
	String data=	String.format("""
			{
    "place_id": "%s"
}
			""",placeid);
return data;
	}
}