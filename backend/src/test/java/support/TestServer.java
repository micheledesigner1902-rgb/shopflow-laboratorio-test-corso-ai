package support;

import com.shopflow.ShopflowApplication;
import io.restassured.RestAssured;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;

public final class TestServer {

  private static ConfigurableApplicationContext context;

  private TestServer() {
  }

  public static synchronized void startIfNeeded() {
    if (context != null) {
      return;
    }

    context = new SpringApplicationBuilder(ShopflowApplication.class)
        .properties("server.port=0")
        .run();

    Integer port = context.getEnvironment().getProperty("local.server.port", Integer.class);
    if (port == null || port <= 0) {
      throw new IllegalStateException("Porta locale del server di test non disponibile");
    }

    RestAssured.baseURI = "http://localhost";
    RestAssured.port = port;
  }
}
