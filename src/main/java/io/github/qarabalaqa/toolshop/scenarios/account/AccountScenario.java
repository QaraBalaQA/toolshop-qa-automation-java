package io.github.qarabalaqa.toolshop.scenarios.account;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.account.AccountPage;
import java.net.URI;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public final class AccountScenario {

  private final AccountPage page;

  public AccountScenario(WebDriver driver, TestSettings settings) {
    this.page = new AccountPage(driver, settings);
  }

  public void openPage() {
    page.open("/account");
  }

  public void checkPageOpened() {
    page.until(webDriver -> "/account".equals(URI.create(webDriver.getCurrentUrl()).getPath()));
    assertThat(page.pageTitle().getText().strip()).isEqualTo("My account");
    assertThat(page.navigationMenu().isDisplayed()).isTrue();
  }

  public void signOut() {
    page.navigationMenu().click();
    page.signOutLink().click();
  }

  public void checkSignedOut() {
    assertThat(page.signInLink().isDisplayed()).isTrue();
    page.until(
        webDriver -> webDriver.findElements(By.cssSelector("[data-test='nav-menu']")).isEmpty());
  }
}
