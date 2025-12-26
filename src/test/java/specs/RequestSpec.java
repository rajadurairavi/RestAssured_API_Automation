package specs;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class RequestSpec {

    public static RequestSpecification jsonBodySpec(){
        return new RequestSpecBuilder()
                .setContentType("application/json")
                .build();
    }

    public static RequestSpecification defaultSpec() {
        return new RequestSpecBuilder()
                .build();
    }

}