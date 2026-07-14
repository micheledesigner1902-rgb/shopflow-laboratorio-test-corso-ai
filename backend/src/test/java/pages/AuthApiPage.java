package pages;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

import io.restassured.response.Response;

public class AuthApiPage {

  public String authenticate(String email, String password) {
    Response response = given()
        .contentType("application/json")
        .body("""
            {
              "email": "%s",
              "password": "%s"
            }
            """.formatted(email, password))
        .when()
        .post("/api/v1/auth/login")
        .then()
        .statusCode(200)
        .body("token", notNullValue())
        .extract()
        .response();

    return response.jsonPath().getString("token");
  }
}
