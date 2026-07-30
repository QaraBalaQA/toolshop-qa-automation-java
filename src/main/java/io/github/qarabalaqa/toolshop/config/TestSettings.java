package io.github.qarabalaqa.toolshop.config;

import java.nio.file.Path;
import java.time.Duration;

public record TestSettings(
    String baseUrl, boolean headless, Duration waitTime, Path screenshotsDirectory) {

  public static TestSettings fromEnvironment() {
    var baseUrl =
        System.getenv()
            .getOrDefault("WEB_URL", "https://practicesoftwaretesting.com")
            .replaceAll("/+$", "");
    var headless = !"false".equalsIgnoreCase(System.getenv().getOrDefault("HEADLESS", "true"));
    var waitSeconds = Double.parseDouble(System.getenv().getOrDefault("SELENIUM_WAIT_TIME", "5"));

    return new TestSettings(
        baseUrl,
        headless,
        Duration.ofMillis(Math.round(waitSeconds * 1_000)),
        Path.of("artifacts", "screenshots"));
  }
}
