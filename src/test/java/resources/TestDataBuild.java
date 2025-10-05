package resources;

import java.util.ArrayList;
import java.util.List;

import pojoClasses.AddPlace;
import pojoClasses.getLocationDetails;

public class TestDataBuild {

	public AddPlace addPlacePayload(String name, String address, String language) {
		AddPlace addPlacePayload = new AddPlace();
		addPlacePayload.setAccuracy(50);
		addPlacePayload.setAddress(address);
		addPlacePayload.setLanguage(language);
		addPlacePayload.setName(name);
		addPlacePayload.setPhone_number("(+91) 983 893 3937");
		addPlacePayload.setWebsite("http://google.com");

		List<String> typeList = new ArrayList<String>();
		typeList.add("shoe park");
		typeList.add("shop");
		addPlacePayload.setTypes(typeList);

		getLocationDetails ld = new getLocationDetails();
		ld.setLat(-38.383494);
		ld.setLng(33.427362);
		addPlacePayload.setLocation(ld);
		return addPlacePayload;
	}
	
	public String deletePlacePayload(String place_id) {
		return "{\r\n\"place_id\": \"" +place_id+"\"\r\n}";
		
	}

}
