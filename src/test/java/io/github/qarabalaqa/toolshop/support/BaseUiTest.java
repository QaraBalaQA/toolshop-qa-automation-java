package io.github.qarabalaqa.toolshop.support;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public abstract class BaseUiTest {

  protected WebDriver driver;
  protected TestSettings settings;

  @RegisterExtension
  final FailureScreenshotExtension screenshots =
      new FailureScreenshotExtension(() -> driver, () -> settings);

  @BeforeEach
  void startBrowser() {
    settings = TestSettings.fromEnvironment();
    var options = new ChromeOptions();
    if (settings.headless()) {
      options.addArguments("--headless=new");
    }
    options.addArguments("--window-size=1440,1200", "--disable-dev-shm-usage");
    driver = new ChromeDriver(options);
  }

  @AfterEach
  void stopBrowser() {
    if (driver != null) {
      driver.quit();
    }
  }
}
