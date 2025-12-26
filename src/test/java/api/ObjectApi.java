package api;

import static  io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import io.restassured.path.json.JsonPath;
import specs.RequestSpec;

public class ObjectApi {

    public static String createObject(String requestBody){

        String response =
                given()
                .spec(RequestSpec.jsonBodySpec())
                .body(requestBody)
                .when()
                .post("/objects")
                        .then()
                        .statusCode(200)
                        .body("id", notNullValue())
                        .body("createdAt", notNullValue())
                        .extract()
                        .asString();

        JsonPath js = new JsonPath(response);
        String id = js.getString("id");
        return  id;


    }

    public static void verifyObject(String objectId) {

        given()
                .spec(RequestSpec.defaultSpec())
                .when()
                .get("/objects/" + objectId)
                .then()
                .statusCode(200)
                .body("id", equalTo(objectId))
                .body("name", notNullValue())
                .body("data", notNullValue())
                .body("data.year", greaterThan(2000));
    }

    public static void deleteObject(String objectId) {

        given()
                .spec(RequestSpec.defaultSpec())
                .when()
                .delete("/objects/" + objectId)
                .then()
                .statusCode(200);
    }





}
