package tests;

import api.ObjectApi;
import base.BaseTest;
import org.testng.annotations.Test;
import payloads.ObjectPayload;
import specs.RequestSpec;
import static org.hamcrest.Matchers.*;

import static io.restassured.RestAssured.*;

public class ObjectCrudTest extends BaseTest {

    @Test
    public void shouldCreateVerifyAndDeleteObject() {

        String payload =
                ObjectPayload.createObjectPayload(
                        "Raja Laptop",
                        2025,
                        1500
                );

        String objectId = ObjectApi.createObject(payload);
        ObjectApi.verifyObject(objectId);
        ObjectApi.deleteObject(objectId);
    }

    @Test
    public void shouldReturn404ForInvalidObjectId() {

        String invalidId = "invalid-id-12345";

        given()
                .spec(RequestSpec.defaultSpec())
                .when()
                .get("/objects/" + invalidId)
                .then()
                .statusCode(404)
                .body(anything());
    }


}
