package pages;

import static io.restassured.RestAssured.given;

import io.restassured.response.Response;

public class LoginApiPage {

  /** Tenta il login e restituisce la risposta HTTP grezza senza asserire sullo status code. */
  public Response attemptLogin(String email, String password) {
    return given()
        .contentType("application/json")
        .body("""
            {"email": "%s", "password": "%s"}
            """.formatted(email, password))
        .when()
        .post("/api/v1/auth/login");
  }
}
