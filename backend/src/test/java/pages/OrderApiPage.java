package pages;

import static io.restassured.RestAssured.given;

import io.restassured.response.Response;

public class OrderApiPage {

  /** Esegue il checkout dell'utente autenticato e restituisce la risposta HTTP grezza. */
  public Response placeOrder(String authToken) {
    return given()
        .header("Authorization", "Bearer " + authToken)
        .contentType("application/json")
        .when()
        .post("/api/v1/orders");
  }
}
