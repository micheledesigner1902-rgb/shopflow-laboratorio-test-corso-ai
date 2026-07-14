package support;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class Hooks {

  private static final DateTimeFormatter SCREENSHOT_TIMESTAMP =
      DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss-SSS");

  @After
  public void afterScenario(Scenario scenario) {
    if (scenario.isFailed() && DriverFactory.getCurrentDriver().isPresent()) {
      saveFailureScreenshot(scenario);
    }
    DriverFactory.quitDriver();
  }

  private void saveFailureScreenshot(Scenario scenario) {
    WebDriver driver = DriverFactory.getCurrentDriver()
        .orElseThrow(() -> new IllegalStateException("WebDriver non disponibile"));

    if (!(driver instanceof TakesScreenshot screenshotCapableDriver)) {
      throw new IllegalStateException("WebDriver non supporta screenshot");
    }

    byte[] screenshot = screenshotCapableDriver.getScreenshotAs(OutputType.BYTES);
    String fileName = SCREENSHOT_TIMESTAMP.format(LocalDateTime.now())
        + "-" + sanitizeScenarioName(scenario.getName()) + ".png";
    Path outputPath = Path.of("target", "screenshots", fileName);

    try {
      Files.createDirectories(outputPath.getParent());
      Files.write(outputPath, screenshot);
    } catch (IOException ex) {
      throw new IllegalStateException("Impossibile salvare screenshot di fallimento", ex);
    }
  }

  private String sanitizeScenarioName(String scenarioName) {
    return scenarioName.replaceAll("[^a-zA-Z0-9-_]", "_");
  }
}
