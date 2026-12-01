package functions;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class APIHelper {

    public static Response getUserById(int id) {
        return RestAssured.given()
                .when()
                .get("/users/" + id)
                .then()
                .extract()
                .response();
    }
}
