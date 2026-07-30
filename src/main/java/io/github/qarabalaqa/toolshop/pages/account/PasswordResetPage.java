package io.github.qarabalaqa.toolshop.pages.account;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class PasswordResetPage extends BasePage {

  public PasswordResetPage(WebDriver driver, TestSettings settings) {
    super(driver, settings);
  }

  public WebElement emailInput() {
    return visible(By.cssSelector("[data-test='email']"));
  }

  public WebElement submitButton() {
    return clickable(By.cssSelector("[data-test='forgot-password-submit']"));
  }

  public WebElement emailError() {
    return visible(By.cssSelector("[data-test='email-error']"));
  }

  public WebElement successAlert() {
    return visible(By.cssSelector("[role='alert'].alert-success"));
  }
}
