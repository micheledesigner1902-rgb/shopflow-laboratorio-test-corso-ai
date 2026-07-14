package steps.api;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import java.util.List;
import pages.AuthApiPage;
import pages.SharedWishlistApiPage;
import pages.WishlistApiPage;
import support.TestContext;
import support.TestServer;
import support.WaitUtils;

public class WishlistApiSteps {

  private static final String QA_EMAIL = "qa@example.com";
  private static final String QA_PASSWORD = "S3cret!";
  private static final String AUTH_TOKEN_KEY = "authToken";
  private static final String SHARE_TOKEN_KEY = "shareToken";
  private static final String LAST_RESPONSE_KEY = "lastResponse";
  private static final String SHARED_RESPONSE_KEY = "sharedResponse";
  private static final String TARGET_SKU_KEY = "targetSku";

  private final TestContext context = new TestContext();
  private final AuthApiPage authApiPage = new AuthApiPage();
  private final WishlistApiPage wishlistApiPage = new WishlistApiPage();
  private final SharedWishlistApiPage sharedWishlistApiPage = new SharedWishlistApiPage();

  public WishlistApiSteps() {
    TestServer.startIfNeeded();
  }

  @Given("an authenticated customer")
  public void anAuthenticatedCustomer() {
    authenticateCustomer();
  }

  @Given("the customer's wishlist is empty")
  public void theCustomersWishlistIsEmpty() {
    wishlistApiPage.clearWishlist(authToken());
    WaitUtils.waitUntil("wishlist vuota", () -> wishlistSkus().isEmpty());
  }

  @When("the customer adds product {string} to the wishlist")
  public void theCustomerAddsProductToTheWishlist(String sku) {
    Response response = wishlistApiPage.addProduct(authToken(), sku);
    context.put(LAST_RESPONSE_KEY, response);
    context.put(TARGET_SKU_KEY, sku);
    assertEquals(201, response.statusCode(), "status add wishlist");
  }

  @Then("the customer's wishlist contains product {string}")
  public void theCustomersWishlistContainsProduct(String sku) {
    WaitUtils.waitUntil("wishlist con prodotto", () -> wishlistSkus().contains(sku));
    assertTrue(wishlistSkus().contains(sku), "wishlist contains " + sku);
  }

  @When("the customer removes product {string} from the wishlist")
  public void theCustomerRemovesProductFromTheWishlist(String sku) {
    Response response = wishlistApiPage.removeProduct(authToken(), sku);
    context.put(LAST_RESPONSE_KEY, response);
    assertEquals(200, response.statusCode(), "status remove wishlist");
  }

  @Then("the customer's wishlist does not contain product {string}")
  public void theCustomersWishlistDoesNotContainProduct(String sku) {
    WaitUtils.waitUntil("wishlist senza prodotto", () -> !wishlistSkus().contains(sku));
    assertFalse(wishlistSkus().contains(sku), "wishlist does not contain " + sku);
  }

  @Given("an authenticated customer with product {string} in the wishlist")
  public void anAuthenticatedCustomerWithProductInTheWishlist(String sku) {
    authenticateCustomer();
    wishlistApiPage.clearWishlist(authToken());
    wishlistApiPage.addProduct(authToken(), sku).then().statusCode(201);
    WaitUtils.waitUntil("prodotto presente in wishlist", () -> wishlistSkus().contains(sku));
  }

  @And("the customer has generated a public link for the wishlist")
  public void theCustomerHasGeneratedAPublicLinkForTheWishlist() {
    String token = wishlistApiPage.createShareLink(authToken());
    context.put(SHARE_TOKEN_KEY, token);
    assertTrue(token != null && !token.isBlank(), "share token is present");
  }

  @When("a visitor opens the wishlist's public link")
  public void aVisitorOpensTheWishlistsPublicLink() {
    String token = (String) context.get(SHARE_TOKEN_KEY);
    Response response = sharedWishlistApiPage.openSharedWishlist(token);
    context.put(SHARED_RESPONSE_KEY, response);
  }

  @Then("the visitor sees product {string} in the wishlist")
  public void theVisitorSeesProductInTheWishlist(String sku) {
    WaitUtils.waitUntil(
        "wishlist condivisa con prodotto",
        () -> sharedResponse().statusCode() == 200
            && sharedResponse().jsonPath().getList("items.sku", String.class).contains(sku));
    assertTrue(
        sharedResponse().jsonPath().getList("items.sku", String.class).contains(sku),
        "shared wishlist contains " + sku);
  }

  @And("the visitor cannot modify the wishlist")
  public void theVisitorCannotModifyTheWishlist() {
    String sku = (String) context.get(TARGET_SKU_KEY);
    if (sku == null) {
      sku = "SF-001";
    }
    Response response = wishlistApiPage.addProductWithoutAuth(sku);
    context.put(LAST_RESPONSE_KEY, response);
    assertEquals(401, response.statusCode(), "visitor cannot modify wishlist");
  }

  @Given("an unauthenticated user")
  public void anUnauthenticatedUser() {
    context.clear();
  }

  @When("the user tries to add product {string} to the wishlist")
  public void theUserTriesToAddProductToTheWishlist(String sku) {
    Response response = wishlistApiPage.addProductWithoutAuth(sku);
    context.put(LAST_RESPONSE_KEY, response);
    context.put(TARGET_SKU_KEY, sku);
  }

  @Then("the user is redirected to the authentication system")
  public void theUserIsRedirectedToTheAuthenticationSystem() {
    Response response = lastResponse();
    assertEquals(401, response.statusCode(), "unauthenticated status");
    assertEquals(
        "Authentication required",
        response.jsonPath().getString("message"),
        "unauthenticated message");
  }

  @And("product {string} is not added to the wishlist")
  public void productIsNotAddedToTheWishlist(String sku) {
    authenticateCustomer();
    assertFalse(wishlistSkus().contains(sku), "unauthenticated add must not persist");
  }

  @Given("a visitor")
  public void aVisitor() {
    context.clear();
  }

  @When("the visitor opens a {string} wishlist link")
  public void theVisitorOpensAWishlistLink(String linkType) {
    String token = switch (linkType) {
      case "non-existent" -> "not-existing-token";
      case "malformed" -> "__malformed_token__";
      case "revoked" -> createRevokedToken();
      default -> throw new IllegalArgumentException("Tipo di link non supportato: " + linkType);
    };

    Response response = sharedWishlistApiPage.openSharedWishlist(token);
    context.put(SHARED_RESPONSE_KEY, response);
  }

  @Then("the system shows the error {string}")
  public void theSystemShowsTheError(String message) {
    Response response = sharedResponse();
    assertEquals(404, response.statusCode(), "missing shared wishlist status");
    assertEquals(message, response.jsonPath().getString("message"), "shared wishlist error message");
  }

  @And("no wishlist product is shown")
  public void noWishlistProductIsShown() {
    Response response = sharedResponse();
    assertEquals(404, response.statusCode(), "shared wishlist error status");
    List<String> items = response.jsonPath().getList("items.sku", String.class);
    assertTrue(items == null || items.isEmpty(), "no shared items on error");
  }

  @Given("an authenticated customer with an empty wishlist")
  public void anAuthenticatedCustomerWithAnEmptyWishlist() {
    authenticateCustomer();
    wishlistApiPage.clearWishlist(authToken());
  }

  @Then("the wishlist page loads without errors")
  public void theWishlistPageLoadsWithoutErrors() {
    assertEquals(200, sharedResponse().statusCode(), "shared wishlist loads");
  }

  @And("the wishlist empty state is shown")
  public void theWishlistEmptyStateIsShown() {
    List<String> items = sharedResponse().jsonPath().getList("items.sku", String.class);
    assertTrue(items == null || items.isEmpty(), "shared wishlist empty state");
  }

  private void authenticateCustomer() {
    String token = authApiPage.authenticate(QA_EMAIL, QA_PASSWORD);
    context.put(AUTH_TOKEN_KEY, token);
  }

  private String authToken() {
    Object token = context.get(AUTH_TOKEN_KEY);
    if (!(token instanceof String authToken)) {
      throw new IllegalStateException("Token di autenticazione non disponibile");
    }
    return authToken;
  }

  private List<String> wishlistSkus() {
    return wishlistApiPage.listWishlist(authToken())
        .then()
        .statusCode(200)
        .extract()
        .jsonPath()
        .getList("sku", String.class);
  }

  private Response lastResponse() {
    Object response = context.get(LAST_RESPONSE_KEY);
    if (!(response instanceof Response last)) {
      throw new IllegalStateException("Risposta precedente non disponibile");
    }
    return last;
  }

  private Response sharedResponse() {
    Object response = context.get(SHARED_RESPONSE_KEY);
    if (!(response instanceof Response shared)) {
      throw new IllegalStateException("Risposta wishlist condivisa non disponibile");
    }
    return shared;
  }

  private String createRevokedToken() {
    authenticateCustomer();
    wishlistApiPage.clearWishlist(authToken());
    String token = wishlistApiPage.createShareLink(authToken());
    wishlistApiPage.revokeShareLink(authToken());
    return token;
  }

  private void assertTrue(boolean condition, String message) {
    if (!condition) {
      throw new AssertionError(message);
    }
  }

  private void assertFalse(boolean condition, String message) {
    if (condition) {
      throw new AssertionError(message);
    }
  }

  private void assertEquals(Object expected, Object actual, String message) {
    if (!expected.equals(actual)) {
      throw new AssertionError(message + " - expected: " + expected + ", actual: " + actual);
    }
  }
}
