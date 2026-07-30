package io.github.qarabalaqa.toolshop.scenarios.account;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.account.PasswordResetPage;
import org.openqa.selenium.WebDriver;

public final class PasswordResetScenario {

  private final PasswordResetPage page;

  public PasswordResetScenario(WebDriver driver, TestSettings settings) {
    this.page = new PasswordResetPage(driver, settings);
  }

  public void openPage() {
    page.open("/auth/forgot-password");
  }

  public void fillEmail(String email) {
    page.emailInput().sendKeys(email);
  }

  public void submit() {
    page.submitButton().click();
  }

  public void checkEmailRequiredError() {
    assertThat(page.emailError().getText().strip()).isEqualTo("Email is required");
  }

  public void checkRequestAccepted() {
    var alert = page.successAlert();
    assertThat(alert.isDisplayed()).isTrue();
    assertThat(alert.getText()).isNotBlank();
  }
}
