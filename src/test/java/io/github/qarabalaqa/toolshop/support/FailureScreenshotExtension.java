package io.github.qarabalaqa.toolshop.support;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.time.format.DateTimeFormatter;
import java.util.function.Supplier;
import org.junit.jupiter.api.extension.AfterTestExecutionCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

final class FailureScreenshotExtension implements AfterTestExecutionCallback {

  private static final DateTimeFormatter TIMESTAMP = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

  private final Supplier<WebDriver> driverSupplier;
  private final Supplier<TestSettings> settingsSupplier;

  FailureScreenshotExtension(
      Supplier<WebDriver> driverSupplier, Supplier<TestSettings> settingsSupplier) {
    this.driverSupplier = driverSupplier;
    this.settingsSupplier = settingsSupplier;
  }

  @Override
  public void afterTestExecution(ExtensionContext context) {
    if (context.getExecutionException().isEmpty()) {
      return;
    }

    var driver = driverSupplier.get();
    var settings = settingsSupplier.get();
    if (!(driver instanceof TakesScreenshot screenshotDriver) || settings == null) {
      return;
    }

    try {
      Files.createDirectories(settings.screenshotsDirectory());
      var timestamp = TIMESTAMP.format(LocalDateTime.now(ZoneOffset.UTC));
      var testName = context.getUniqueId().replaceAll("[^a-zA-Z0-9.-]+", "-");
      var safeTestName = testName.substring(0, Math.min(testName.length(), 120));
      var target = settings.screenshotsDirectory().resolve(timestamp + "-" + safeTestName + ".png");
      Files.write(target, screenshotDriver.getScreenshotAs(OutputType.BYTES));
    } catch (Exception screenshotFailure) {
      context.publishReportEntry("screenshot", "Capture failed: " + screenshotFailure);
    }
  }
}
