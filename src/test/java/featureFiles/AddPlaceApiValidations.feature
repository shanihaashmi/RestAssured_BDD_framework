Feature: Validating Add Place Api 

@AddPlace
Scenario: Verify If place is being successfully added using AddPlaceAPI
   Given Add Place payload "<name>" "<address>" "<language>"
   When User calls "addPlaceAPI" with "Post" http request
   Then Api call got success with status code 200
   And "status" in response body is "OK"
   And "scope" in response body is "APP"
   And verify place_id created maps to "<name>" using "getPlaceAPI"
   
Examples:
     | name          | address     | language  |
     | First House   | Chennai     | English   |
     | Second House  | Coimbatore  | Tamil     |


@DeletePlace     
Scenario: verify if delete Place functionality is working as expected
   Given Add Delete Payload
   When User calls "deletePlaceAPI" with "Post" http request
   Then Api call got success with status code 200
   And "status" in response body is "OK"