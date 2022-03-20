package com.bol.demo.user;

import io.quarkus.test.junit.QuarkusTest;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;

@QuarkusTest
public class UserResourceTest {

    @Test
    public void testListUsersEndpoint() {
        given()
                .when().get("/users")
                .then()
                .statusCode(200);
    }

}