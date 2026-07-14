package pages;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.notNullValue;

import io.restassured.response.Response;
import java.util.List;

public class WishlistApiPage {

  public Response listWishlist(String authToken) {
    return given()
        .header("Authorization", "Bearer " + authToken)
        .when()
        .get("/api/v1/wishlist");
  }

  public Response addProduct(String authToken, String sku) {
    return given()
        .header("Authorization", "Bearer " + authToken)
        .contentType("application/json")
        .body("""
            {
              "sku": "%s"
            }
            """.formatted(sku))
        .when()
        .post("/api/v1/wishlist");
  }

  public Response addProductWithoutAuth(String sku) {
    return given()
        .contentType("application/json")
        .body("""
            {
              "sku": "%s"
            }
            """.formatted(sku))
        .when()
        .post("/api/v1/wishlist");
  }

  public Response removeProduct(String authToken, String sku) {
    return given()
        .header("Authorization", "Bearer " + authToken)
        .when()
        .delete("/api/v1/wishlist/{sku}", sku);
  }

  public void clearWishlist(String authToken) {
    List<String> skus = listWishlist(authToken).then().statusCode(200).extract().jsonPath().getList("sku");
    for (String sku : skus) {
      removeProduct(authToken, sku).then().statusCode(200);
    }
  }

  public String createShareLink(String authToken) {
    Response response = given()
        .header("Authorization", "Bearer " + authToken)
        .when()
        .post("/api/v1/wishlist/share")
        .then()
        .statusCode(201)
        .body("token", notNullValue())
        .extract()
        .response();

    return response.jsonPath().getString("token");
  }

  public void revokeShareLink(String authToken) {
    given()
        .header("Authorization", "Bearer " + authToken)
        .when()
        .delete("/api/v1/wishlist/share")
        .then()
        .statusCode(204);
  }
}
