package io.github.qarabalaqa.toolshop.pages.account;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class LoginPage extends BasePage {

  public LoginPage(WebDriver driver, TestSettings settings) {
    super(driver, settings);
  }

  public WebElement emailInput() {
    return visible(By.cssSelector("[data-test='email']"));
  }

  public WebElement passwordInput() {
    return visible(By.cssSelector("[data-test='password']"));
  }

  public WebElement submitButton() {
    return clickable(By.cssSelector("[data-test='login-submit']"));
  }

  public WebElement emailError() {
    return visible(By.cssSelector("[data-test='email-error']"));
  }

  public WebElement passwordError() {
    return visible(By.cssSelector("[data-test='password-error']"));
  }

  public WebElement loginError() {
    return visible(By.cssSelector("[data-test='login-error']"));
  }
}
