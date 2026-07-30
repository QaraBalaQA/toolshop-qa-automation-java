package io.github.qarabalaqa.toolshop.pages.account;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class AccountPage extends BasePage {

  public AccountPage(WebDriver driver, TestSettings settings) {
    super(driver, settings);
  }

  public WebElement pageTitle() {
    return visible(By.cssSelector("[data-test='page-title']"));
  }

  public WebElement navigationMenu() {
    return clickable(By.cssSelector("[data-test='nav-menu']"));
  }

  public WebElement signOutLink() {
    return clickable(By.cssSelector("[data-test='nav-sign-out']"));
  }

  public WebElement signInLink() {
    return visible(By.cssSelector("[data-test='nav-sign-in']"));
  }
}
