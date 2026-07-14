package pages;

import static io.restassured.RestAssured.given;

import io.restassured.response.Response;
import java.util.List;

public class CartApiPage {

  public Response addItem(String authToken, String sku, int quantity) {
    return given()
        .header("Authorization", "Bearer " + authToken)
        .contentType("application/json")
        .body("""
            {"sku": "%s", "quantity": %d}
            """.formatted(sku, quantity))
        .when()
        .post("/api/v1/cart/items");
  }

  public Response getCart(String authToken) {
    return given()
        .header("Authorization", "Bearer " + authToken)
        .when()
        .get("/api/v1/cart");
  }

  /**
   * Rimuove tutti gli articoli dal carrello dell'utente autenticato.
   * Legge prima la lista corrente, poi cancella ogni SKU trovato.
   */
  public void clearCart(String authToken) {
    List<String> skus = getCart(authToken)
        .then().statusCode(200)
        .extract().jsonPath().getList("items.sku", String.class);

    for (String sku : skus) {
      given()
          .header("Authorization", "Bearer " + authToken)
          .when()
          .delete("/api/v1/cart/items/{sku}", sku)
          .then().statusCode(200);
    }
  }
}
