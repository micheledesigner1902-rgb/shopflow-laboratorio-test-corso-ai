package support;

import java.util.Optional;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public final class DriverFactory {

  private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

  private DriverFactory() {
  }

  public static WebDriver getDriver() {
    WebDriver driver = DRIVER.get();

    if (driver == null) {
      driver = createDriver();
      DRIVER.set(driver);
    }
    
    return driver;
  }

  public static Optional<WebDriver> getCurrentDriver() {
    return Optional.ofNullable(DRIVER.get());
  }

  public static void quitDriver() {
    WebDriver driver = DRIVER.get();
    if (driver != null) {
      driver.quit();
      DRIVER.remove();
    }
  }

  private static WebDriver createDriver() {
    ChromeOptions options = new ChromeOptions();

    options.addArguments("--window-size=1920,1080");
    options.addArguments("--disable-gpu");

    if (isHeadlessEnabled()) {
      options.addArguments("--headless=new");
    }

    return new ChromeDriver(options);
  }

  private static boolean isHeadlessEnabled() {
    String headless = System.getenv("HEADLESS");
    return "true".equalsIgnoreCase(headless);
  }
}
