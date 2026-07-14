package steps.api;

import io.cucumber.java.PendingException;
import io.cucumber.java.it.Allora;
import io.cucumber.java.it.Dato;
import io.cucumber.java.it.E;
import io.cucumber.java.it.Quando;
import io.restassured.response.Response;
import java.util.List;
import pages.AuthApiPage;
import pages.CartApiPage;
import pages.OrderApiPage;
import support.TestContext;
import support.TestServer;

public class CheckoutApiSteps {

  private static final String QA_EMAIL = "qa@example.com";
  private static final String QA_PASSWORD = "S3cret!";

  /** SKU con stock > 0, usato per scenari di pagamento riuscito. */
  private static final String SKU_IN_STOCK = "SF-001";

  /**
   * SF-008 "Sedia da gaming" ha stock = 0 nel seed.
   * Viene aggiunto al carrello da CartService (che non controlla lo stock),
   * ma OrderService fallisce con 422 al momento del checkout → simula
   * "l'ultimo pezzo acquistato da un altro utente".
   */
  private static final String SKU_OUT_OF_STOCK = "SF-008";

  private static final String AUTH_TOKEN_KEY = "authToken";
  private static final String CART_RESPONSE_KEY = "cartResponse";
  private static final String ORDER_RESPONSE_KEY = "orderResponse";

  private final TestContext context = new TestContext();
  private final AuthApiPage authApiPage = new AuthApiPage();
  private final CartApiPage cartApiPage = new CartApiPage();
  private final OrderApiPage orderApiPage = new OrderApiPage();

  public CheckoutApiSteps() {
    TestServer.startIfNeeded();
  }

  // ─────────────────────────────────────────────────────────────────────────
  // Given / Dato — setup stati iniziali
  // ─────────────────────────────────────────────────────────────────────────

  @Dato("un utente autenticato con prodotti nel carrello")
  public void unUtenteAutenticatoConProdottiNelCarrello() {
    authenticateCustomer();
    cartApiPage.clearCart(authToken());
    cartApiPage.addItem(authToken(), SKU_IN_STOCK, 1).then().statusCode(200);
  }

  @Dato("un utente autenticato nella fase di checkout")
  public void unUtenteAutenticatoNellaFaseDiCheckout() {
    authenticateCustomer();
    cartApiPage.clearCart(authToken());
    cartApiPage.addItem(authToken(), SKU_IN_STOCK, 1).then().statusCode(200);
  }

  @Dato("un utente autenticato con checkout valido")
  public void unUtenteAutenticatoConCheckoutValido() {
    authenticateCustomer();
    cartApiPage.clearCart(authToken());
    cartApiPage.addItem(authToken(), SKU_IN_STOCK, 1).then().statusCode(200);
  }

  @Dato("un utente autenticato con un carrello valido")
  public void unUtenteAutenticatoConUnCarrelloValido() {
    authenticateCustomer();
    cartApiPage.clearCart(authToken());
    // SF-008 ha stock = 0: CartService lo accetta, OrderService lo rifiuta con 422.
    cartApiPage.addItem(authToken(), SKU_OUT_OF_STOCK, 1).then().statusCode(200);
  }

  @Dato("un utente completa con successo il pagamento")
  public void unUtenteCompletaConSuccessoIlPagamento() {
    throw new PendingException(
        "Scenario verificabile solo via UI o con mock email: "
            + "il backend non implementa un servizio di notifica email");
  }

  // ─────────────────────────────────────────────────────────────────────────
  // Scenario 1: Visualizzazione prodotti nel carrello
  // ─────────────────────────────────────────────────────────────────────────

  @Quando("l'utente apre la fase di checkout")
  public void lUtenteApreLaFaseDiCheckout() {
    Response response = cartApiPage.getCart(authToken());
    context.put(CART_RESPONSE_KEY, response);
  }

  @Allora("l'utente visualizza i prodotti aggiunti al carrello")
  public void lUtenteVisualizzaIProdottiAggiuntiAlCarrello() {
    Response response = cartResponse();
    assertEquals(200, response.statusCode(), "GET cart: status 200");
    List<Object> items = response.jsonPath().getList("items");
    assertTrue(items != null && !items.isEmpty(), "il carrello contiene almeno un prodotto");
  }

  // ─────────────────────────────────────────────────────────────────────────
  // Scenari 2-3-4: blocco pagamento per dati mancanti — PENDING
  // Motivo: la validazione di indirizzo, email e metodo di pagamento avviene
  // esclusivamente nel frontend; il backend accetta POST /orders senza quei campi.
  // ─────────────────────────────────────────────────────────────────────────

  @Quando("l'utente conferma il checkout con {string}")
  public void lUtenteConfermaIlCheckoutCon(String motivoBlocco) {
    throw new PendingException(
        "Validazione di '" + motivoBlocco + "' avviene solo nel frontend — "
            + "il backend non valida indirizzo, email o metodo di pagamento in POST /orders");
  }

  @Allora("il pagamento non viene avviato")
  public void ilPagamentoNonVieneAvviato() {
    throw new PendingException("Scenario verificabile solo via UI (validazione frontend)");
  }

  @E("il sistema evidenzia i campi da correggere")
  public void ilSistemaEvidenziaICampiDaCorreggere() {
    throw new PendingException("Scenario verificabile solo via UI (validazione frontend)");
  }

  // ─────────────────────────────────────────────────────────────────────────
  // Scenari 5-6-7: pagamento completato con metodo X
  // Il backend non distingue il metodo di pagamento: POST /orders crea l'ordine
  // direttamente. Verifichiamo che l'ordine sia creato con successo (201).
  // ─────────────────────────────────────────────────────────────────────────

  @Quando("l'utente paga con {string}")
  public void lUtentePagaCon(String metodoPagamento) {
    // Il metodo di pagamento è un concetto UI; il backend crea l'ordine indipendentemente.
    Response response = orderApiPage.placeOrder(authToken());
    context.put(ORDER_RESPONSE_KEY, response);
  }

  @Allora("il pagamento viene autorizzato")
  public void ilPagamentoVieneAutorizzato() {
    assertEquals(
        201, orderResponse().statusCode(),
        "ordine creato con successo: status 201");
  }

  /**
   * Step condiviso: usato come {@code E} in scenari 5-6-7 e come {@code Quando}
   * in scenario 13 (che è pending dal primo step). In Cucumber la keyword non
   * influisce sul matching; un'unica definizione copre entrambi i casi.
   */
  @E("l'ordine viene confermato")
  public void lOrdineVieneConfermato() {
    Long orderId = orderResponse().jsonPath().getLong("id");
    assertTrue(orderId != null && orderId > 0L, "ordine confermato con id valido: " + orderId);
  }

  // ─────────────────────────────────────────────────────────────────────────
  // Scenari 8-11: pagamento rifiutato dal provider — PENDING
  // Motivo: nessuna integrazione con provider di pagamento nel backend
  // ─────────────────────────────────────────────────────────────────────────

  @Quando("il provider {string} rifiuta il pagamento")
  public void ilProviderRifiutaIlPagamento(String provider) {
    throw new PendingException(
        "Provider '" + provider + "' non integrato nel backend — "
            + "scenario verificabile solo via UI o con mock del provider di pagamento");
  }

  @Allora("l'ordine non viene confermato")
  public void lOrdineNonVieneConfermato() {
    throw new PendingException("Scenario verificabile solo via UI o mock provider di pagamento");
  }

  @E("il carrello resta disponibile per un nuovo tentativo")
  public void ilCarrelloRestaDisponibilePerUnNuovoTentativo() {
    throw new PendingException("Scenario verificabile solo via UI o mock provider di pagamento");
  }

  // ─────────────────────────────────────────────────────────────────────────
  // Scenario 12: blocco ordine per stock esaurito
  // SF-008 ha stock = 0 nel seed: CartService accetta l'aggiunta,
  // OrderService lancia UnprocessableEntityException → 422.
  // ─────────────────────────────────────────────────────────────────────────

  @E("durante il checkout l'ultimo pezzo di uno SKU viene acquistato da un altro utente")
  public void duranteIlCheckoutLultimoSKUVienAcquistatoDaAltroUtente() {
    // SF-008 ha già stock = 0 nel seed. Il Dato step ha aggiunto SF-008 al carrello.
    // Non è necessaria alcuna azione aggiuntiva: il tentativo di ordine fallirà.
  }

  @Quando("l'utente conferma l'ordine")
  public void lUtenteConfermaLOrdine() {
    Response response = orderApiPage.placeOrder(authToken());
    context.put(ORDER_RESPONSE_KEY, response);
  }

  @Allora("la conferma ordine viene bloccata")
  public void laConfermaOrdineVieneBloccata() {
    assertEquals(
        422, orderResponse().statusCode(),
        "ordine bloccato per stock insufficiente: status 422");
  }

  @E("il sistema richiede l'aggiornamento del carrello")
  public void ilSistemaRichiedeLAggiornamentoDelCarrello() {
    String message = orderResponse().jsonPath().getString("message");
    assertTrue(
        message != null && message.contains("Insufficient stock"),
        "messaggio di stock insufficiente presente: '" + message + "'");
  }

  // ─────────────────────────────────────────────────────────────────────────
  // Scenario 13: invio email — PENDING
  // Il Dato step di sc. 13 lancia già PendingException prima che il step
  // "Quando l'ordine viene confermato" venga raggiunto.
  // @E("l'ordine viene confermato") sopra gestisce anche questo step
  // (Cucumber ignora la keyword: Quando/E → stesso matching).
  // ─────────────────────────────────────────────────────────────────────────

  @Allora("il sistema invia la fattura via email")
  public void ilSistemaInviaLaFatturaViaEmail() {
    throw new PendingException(
        "Servizio email non implementato nel backend");
  }

  @E("il sistema invia anche il riepilogo ordine via email")
  public void ilSistemaInviaAncheIlRiepilogoOrdineViaEmail() {
    throw new PendingException(
        "Servizio email non implementato nel backend");
  }

  // ─────────────────────────────────────────────────────────────────────────
  // helpers
  // ─────────────────────────────────────────────────────────────────────────

  private void authenticateCustomer() {
    String token = authApiPage.authenticate(QA_EMAIL, QA_PASSWORD);
    context.put(AUTH_TOKEN_KEY, token);
  }

  private String authToken() {
    Object token = context.get(AUTH_TOKEN_KEY);
    if (!(token instanceof String t)) {
      throw new IllegalStateException("Token di autenticazione non disponibile nel contesto");
    }
    return t;
  }

  private Response cartResponse() {
    Object resp = context.get(CART_RESPONSE_KEY);
    if (!(resp instanceof Response r)) {
      throw new IllegalStateException("Nessuna risposta GET /cart disponibile nel contesto");
    }
    return r;
  }

  private Response orderResponse() {
    Object resp = context.get(ORDER_RESPONSE_KEY);
    if (!(resp instanceof Response r)) {
      throw new IllegalStateException("Nessuna risposta POST /orders disponibile nel contesto");
    }
    return r;
  }

  private void assertEquals(Object expected, Object actual, String message) {
    if (!expected.equals(actual)) {
      throw new AssertionError(message + " — atteso: " + expected + ", ricevuto: " + actual);
    }
  }

  private void assertTrue(boolean condition, String message) {
    if (!condition) {
      throw new AssertionError(message);
    }
  }
}
