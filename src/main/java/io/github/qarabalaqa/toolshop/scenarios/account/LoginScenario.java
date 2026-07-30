package io.github.qarabalaqa.toolshop.scenarios.account;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.account.LoginPage;
import java.net.URI;
import java.util.List;
import org.openqa.selenium.WebDriver;

public final class LoginScenario {

  private static final List<String> REQUIRED_ERRORS =
      List.of("Email is required", "Password is required");

  private final LoginPage page;

  public LoginScenario(WebDriver driver, TestSettings settings) {
    this.page = new LoginPage(driver, settings);
  }

  public void openPage() {
    page.open("/auth/login");
  }

  public void fillCredentials(String email, String password) {
    page.emailInput().sendKeys(email);
    page.passwordInput().sendKeys(password);
  }

  public void submit() {
    page.submitButton().click();
  }

  public void checkPageOpened() {
    page.until(webDriver -> "/auth/login".equals(URI.create(webDriver.getCurrentUrl()).getPath()));
    assertThat(page.submitButton().isDisplayed()).isTrue();
  }

  public void checkRequiredFieldErrors() {
    var actualErrors =
        List.of(page.emailError().getText().strip(), page.passwordError().getText().strip());
    assertThat(actualErrors).isEqualTo(REQUIRED_ERRORS);
  }

  public void checkEmailFormatError() {
    assertThat(page.emailError().getText().strip()).isEqualTo("Email format is invalid");
  }

  public void checkInvalidCredentialsError() {
    assertThat(page.loginError().getText().strip()).isEqualTo("Invalid email or password");
  }
}
