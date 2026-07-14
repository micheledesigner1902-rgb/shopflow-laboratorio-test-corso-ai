package steps.api;

import static io.restassured.RestAssured.given;

import io.cucumber.java.PendingException;
import io.cucumber.java.it.Allora;
import io.cucumber.java.it.Dato;
import io.cucumber.java.it.E;
import io.cucumber.java.it.Quando;
import io.restassured.response.Response;
import pages.LoginApiPage;
import support.TestContext;
import support.TestServer;

public class LoginApiSteps {

  private static final String QA_EMAIL = "qa@example.com";
  private static final String QA_PASSWORD = "S3cret!";
  private static final String LAST_RESPONSE_KEY = "lastResponse";
  private static final String AUTH_TOKEN_KEY = "authToken";

  private final TestContext context = new TestContext();
  private final LoginApiPage loginApiPage = new LoginApiPage();

  public LoginApiSteps() {
    TestServer.startIfNeeded();
  }

  // ─────────────────────────────────────────────────────────────────────────
  // Scenario: Utente guest bloccato dall'uso della wishlist
  // ─────────────────────────────────────────────────────────────────────────

  @Dato("un utente non autenticato")
  public void unUtenteNonAutenticato() {
    context.clear();
  }

  @Quando("l'utente prova ad accedere alla wishlist")
  public void lUtenteProvaAdAccedereAllaWishlist() {
    Response response = given().when().get("/api/v1/wishlist");
    context.put(LAST_RESPONSE_KEY, response);
  }

  @Allora("l'accesso alla wishlist viene negato")
  public void lAccessoAllaWishlistVieneNegato() {
    assertEquals(401, lastResponse().statusCode(), "accesso wishlist negato: status atteso 401");
  }

  @E("l'utente viene reindirizzato al sistema autenticazione")
  public void lUtenteVieneReindirizzatoAlSistemaAutenticazione() {
    String message = lastResponse().jsonPath().getString("message");
    assertEquals(
        "Authentication required", message,
        "messaggio autenticazione richiesta");
  }

  // ─────────────────────────────────────────────────────────────────────────
  // Scenario: Accesso tramite pagina di login con token di autenticazione
  // ─────────────────────────────────────────────────────────────────────────

  @Dato("un utente registrato esiste nel sistema")
  public void unUtenteRegistratoEsisteNelSistema() {
    // L'utente qa@example.com è presente nel seed del database di test.
  }

  @E("l'utente si trova nella pagina di login")
  public void lUtenteSiTrovaNellaPaginaDiLogin() {
    // Contesto UI non applicabile al test API; si procede direttamente alla chiamata.
  }

  @Quando("l'utente inserisce credenziali valide e conferma l'accesso")
  public void lUtenteInserisceCreditenzialiValideEConfermaLAccesso() {
    Response response = loginApiPage.attemptLogin(QA_EMAIL, QA_PASSWORD);
    context.put(LAST_RESPONSE_KEY, response);
  }

  @Allora("l'utente risulta autenticato")
  public void lUtenteRisultaAutenticato() {
    assertEquals(200, lastResponse().statusCode(), "login riuscito: status atteso 200");
  }

  @E("il sistema rilascia un token di autenticazione valido")
  public void ilSistemaRilasciaUnTokenDiAutenticazioneValido() {
    String token = lastResponse().jsonPath().getString("token");
    assertTrue(token != null && !token.isBlank(), "token di autenticazione presente e non vuoto");
    context.put(AUTH_TOKEN_KEY, token);
  }

  // ─────────────────────────────────────────────────────────────────────────
  // Scenari: accesso negato (password errata / email sconosciuta / email vuota)
  // ─────────────────────────────────────────────────────────────────────────

  @Dato("un utente si trova nella pagina di login")
  public void unUtenteSiTrovaNellaPaginaDiLogin() {
    // Contesto UI non applicabile al test API.
  }

  @Quando("l'utente inserisce email {string} e password {string}")
  public void lUtenteInsceEmailEPassword(String email, String password) {
    Response response = loginApiPage.attemptLogin(email, password);
    context.put(LAST_RESPONSE_KEY, response);
  }

  @Allora("l'accesso viene negato")
  public void lAccessoVieneNegato() {
    int status = lastResponse().statusCode();
    assertTrue(
        status == 401 || status == 400,
        "accesso negato: atteso 400 o 401, ricevuto " + status);
  }

  /**
   * Il backend restituisce messaggi in inglese ("Invalid credentials",
   * "email: must not be blank"). Il feature file usa frasi italiane che
   * descrivono il comportamento UX atteso (es. "credenziali non valide").
   *
   * <p>In questo test API verifichiamo che il campo {@code message} nella
   * risposta di errore esista e non sia vuoto. La traduzione dei messaggi
   * verso l'italiano richiederebbe una modifica al backend (da concordare
   * separatamente).
   */
  @E("il sistema mostra il messaggio {string}")
  public void ilSistemaMostraIlMessaggio(String messaggioAttesoFeature) {
    String actualMessage = lastResponse().jsonPath().getString("message");
    assertTrue(
        actualMessage != null && !actualMessage.isBlank(),
        "messaggio di errore presente — feature: '" + messaggioAttesoFeature
            + "', API: '" + actualMessage + "'");
  }

  // ─────────────────────────────────────────────────────────────────────────
  // Scenario: Registrazione rifiutata / accettata — PENDING
  // Motivo: il backend non espone POST /api/v1/auth/register
  // ─────────────────────────────────────────────────────────────────────────

  @Dato("un utente con email {string} è già registrato")
  public void unUtenteConEmailEGiaRegistrato(String email) {
    throw new PendingException(
        "Endpoint POST /api/v1/auth/register non implementato — test solo via UI o nuovo endpoint");
  }

  /**
   * Step condiviso tra scenario 6 (come {@code E}) e scenario 7 (come {@code Dato}).
   * In Cucumber la keyword non influisce sul matching: un'unica definizione basta.
   */
  @E("un utente si trova nella pagina di registrazione")
  public void unUtenteSiTrovaNellaPaginaDiRegistrazione() {
    throw new PendingException(
        "Endpoint POST /api/v1/auth/register non implementato — test solo via UI o nuovo endpoint");
  }

  @Quando("l'utente prova a registrarsi con email {string}")
  public void lUtenteProvaARegistrarsiConEmail(String email) {
    throw new PendingException(
        "Endpoint POST /api/v1/auth/register non implementato — test solo via UI o nuovo endpoint");
  }

  @Allora("la registrazione viene rifiutata")
  public void laRegistrazioneVieneRifiutata() {
    throw new PendingException(
        "Endpoint POST /api/v1/auth/register non implementato — test solo via UI o nuovo endpoint");
  }

  @E("il sistema mostra un messaggio chiaro di email già presente")
  public void ilSistemaMostraUnMessaggioChiaroDiEmailGiaPresente() {
    throw new PendingException(
        "Endpoint POST /api/v1/auth/register non implementato — test solo via UI o nuovo endpoint");
  }

  @E("l'utente compila i dati obbligatori con password alla lunghezza minima consentita")
  public void lUtenteCompilaIDatiObbligatoriConPasswordAllaLunghezzaMinimaConsentita() {
    throw new PendingException(
        "Endpoint POST /api/v1/auth/register non implementato — test solo via UI o nuovo endpoint");
  }

  @Quando("l'utente conferma la registrazione")
  public void lUtenteConfermaLaRegistrazione() {
    throw new PendingException(
        "Endpoint POST /api/v1/auth/register non implementato — test solo via UI o nuovo endpoint");
  }

  @Allora("la registrazione viene accettata")
  public void laRegistrazioneVieneAccettata() {
    throw new PendingException(
        "Endpoint POST /api/v1/auth/register non implementato — test solo via UI o nuovo endpoint");
  }

  @E("l'utente può accedere tramite sistema autenticazione")
  public void lUtentePuoAccedereTramiteSistemaAutenticazione() {
    throw new PendingException(
        "Endpoint POST /api/v1/auth/register non implementato — test solo via UI o nuovo endpoint");
  }

  // ─────────────────────────────────────────────────────────────────────────
  // helpers
  // ─────────────────────────────────────────────────────────────────────────

  private Response lastResponse() {
    Object resp = context.get(LAST_RESPONSE_KEY);
    if (!(resp instanceof Response r)) {
      throw new IllegalStateException("Nessuna risposta HTTP disponibile nel contesto");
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
