package io.github.qarabalaqa.toolshop.account;

import io.github.qarabalaqa.toolshop.scenarios.account.AccountScenario;
import io.github.qarabalaqa.toolshop.scenarios.account.LoginScenario;
import io.github.qarabalaqa.toolshop.support.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("regression")
@DisplayName("Authentication")
public class AuthenticationTest extends BaseUiTest {

  @Test
  @DisplayName("shows validation errors when credentials are empty")
  void requiredCredentials() {
    var login = new LoginScenario(driver, settings);

    login.openPage();
    login.submit();
    login.checkRequiredFieldErrors();
  }

  @Test
  @DisplayName("rejects an incorrectly formatted email address")
  void invalidEmailFormat() {
    var login = new LoginScenario(driver, settings);

    login.openPage();
    login.fillCredentials("invalid-email", "SomePassword123!");
    login.submit();
    login.checkEmailFormatError();
  }

  @Test
  @DisplayName("rejects unknown credentials")
  void unknownCredentials() {
    var login = new LoginScenario(driver, settings);

    login.openPage();
    login.fillCredentials("qa-missing-user@example.com", "WrongPassword123!");
    login.submit();
    login.checkInvalidCredentialsError();
  }

  @Test
  @DisplayName("redirects an unauthenticated user from the account page")
  void anonymousAccountAccess() {
    var account = new AccountScenario(driver, settings);
    var login = new LoginScenario(driver, settings);

    account.openPage();
    login.checkPageOpened();
  }
}
