package api;

import data.LoginUserData;
import data.RegisterUserData;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import static data.ApiEndpoints.*;
import static io.restassured.RestAssured.given;
import static org.apache.hc.core5.http.HttpStatus.SC_ACCEPTED;
import static org.apache.hc.core5.http.HttpStatus.SC_OK;

public class UserApi {
    public String registerUser(RegisterUserData request) {
        RestAssured.baseURI = BASE_URL;

        Response response = given()
                .header("Content-Type", "application/json")
                .body(request)
                .when()
                .post(REGISTER_USER)
                .then()
                .statusCode(SC_OK)
                .extract().response();

        String accessTokenWithPrefix = response.jsonPath().getString("accessToken");
        return accessTokenWithPrefix.replaceFirst("^Bearer\\s+", "");
    }


    public String loginUser(LoginUserData request) {
        RestAssured.baseURI = BASE_URL;
        Response response = given()
                .header("Content-Type", "application/json")
                .body(request)
                .when()
                .post(LOGIN_USER)
                .then()
                .extract().response();

        String accessTokenWithPrefix = response.jsonPath().getString("accessToken");

        if (accessTokenWithPrefix != null) {
            return accessTokenWithPrefix.replaceFirst("^Bearer\\s+", "");
        }
        return null;
    }


    public void deleteUser(String token) {
        given()
                .header("Authorization", "Bearer " + token)
                .header("Content-Type", "application/json")
                .when()
                .delete(DELETE_USER)
                .then()
                .statusCode(SC_ACCEPTED);
    }
    }



