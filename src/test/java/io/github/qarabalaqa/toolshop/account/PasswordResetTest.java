package io.github.qarabalaqa.toolshop.account;

import io.github.qarabalaqa.toolshop.scenarios.account.PasswordResetScenario;
import io.github.qarabalaqa.toolshop.support.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("regression")
@DisplayName("Password reset")
public class PasswordResetTest extends BaseUiTest {

  @Test
  @DisplayName("requires an email address")
  void emailIsRequired() {
    var passwordReset = new PasswordResetScenario(driver, settings);

    passwordReset.openPage();
    passwordReset.submit();
    passwordReset.checkEmailRequiredError();
  }
}
