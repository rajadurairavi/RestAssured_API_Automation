package tests;
import base.BaseTest;
import io.restassured.specification.RequestSpecification;
import org.testng.annotations.Test;
import static io.restassured.RestAssured.*;

import io.restassured.path.json.JsonPath;
import specs.RequestSpec;

public class GetRequest extends BaseTest {

    @Test
    public void shouldGetAllobjects(){

    String response  =
            given()
                    .spec(RequestSpec.defaultSpec())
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

}
