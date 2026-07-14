package pages;

import static io.restassured.RestAssured.given;

import io.restassured.response.Response;

public class SharedWishlistApiPage {

  public Response openSharedWishlist(String token) {
    return given()
        .when()
        .get("/api/v1/shared/{token}", token);
  }
}
