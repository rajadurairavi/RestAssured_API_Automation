package tests;
import base.BaseTest;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;
import io.restassured.path.json.JsonPath;
import specs.RequestSpec;

public class PostRequest extends BaseTest {

    @Test
    public void shouldGetAllobjects(){


        String response  =
                given().
                        spec(RequestSpec.defaultSpec())
                        .when()
                        .get("/objects")
                        .then()
                        .statusCode(200)
                        .extract()
                        .asString();

        System.out.println(response);

        JsonPath jspath = new JsonPath(response);
        String id = jspath.getString("[0].id");
        System.out.println("Extracted ID: " + id);





    }
    @Test
    public void shouldCreateNewObject(){

        String requestbody = """
{
    "name": "Raja Laptop",
    "data": {
        "year": 2025,
        "price": 1500
    }
}
""";

        String response =
                given()
                .spec(RequestSpec.jsonBodySpec())
                .body(requestbody)
                .when()
                .post("/objects")
                .then()
                .statusCode(200)
                .extract()
                .asString();

        System.out.println(response);

        JsonPath jspath = new JsonPath(response);
        String objectId = jspath.getString("id");

        System.out.println("Created Object ID: " + objectId);

         given()
                .when()
                .get("/objects/"+objectId)
                .then()
                .statusCode(200)
                 .body("name",equalTo("Raja Laptop"))
                .log()
                .all();

        given()
                .when()
                .delete("/objects/" + objectId)
                .then()
                .statusCode(200)
                .log().all();

    }



}
