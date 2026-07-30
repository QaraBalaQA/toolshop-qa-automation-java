package io.github.qarabalaqa.toolshop.pages;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import java.net.URI;
import java.util.List;
import java.util.function.Function;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public abstract class BasePage {

  protected final WebDriver driver;
  protected final WebDriverWait wait;
  private final TestSettings settings;

  protected BasePage(WebDriver driver, TestSettings settings) {
    this.driver = driver;
    this.settings = settings;
    this.wait = new WebDriverWait(driver, settings.waitTime());
  }

  public void open(String path) {
    driver.get(
        URI.create(settings.baseUrl() + "/").resolve(path.replaceFirst("^/", "")).toString());
  }

  protected WebElement visible(By locator) {
    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
  }

  protected WebElement present(By locator) {
    return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
  }

  protected WebElement clickable(By locator) {
    return wait.until(ExpectedConditions.elementToBeClickable(locator));
  }

  protected List<WebElement> allPresent(By locator) {
    return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(locator));
  }

  public <T> T until(Function<WebDriver, T> condition) {
    return wait.until(condition);
  }
}
