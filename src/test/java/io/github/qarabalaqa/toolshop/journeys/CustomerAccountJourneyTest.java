package io.github.qarabalaqa.toolshop.journeys;

import io.github.qarabalaqa.toolshop.data.TestData;
import io.github.qarabalaqa.toolshop.scenarios.account.AccountScenario;
import io.github.qarabalaqa.toolshop.scenarios.account.LoginScenario;
import io.github.qarabalaqa.toolshop.scenarios.account.PasswordResetScenario;
import io.github.qarabalaqa.toolshop.scenarios.account.RegistrationScenario;
import io.github.qarabalaqa.toolshop.support.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("smoke")
@Tag("regression")
@DisplayName("Customer account journey")
public class CustomerAccountJourneyTest extends BaseUiTest {

  @Test
  @DisplayName("registers, signs in, signs out and requests a password reset")
  void customerAccountJourney() {
    var registration = new RegistrationScenario(driver, settings);
    var login = new LoginScenario(driver, settings);
    var account = new AccountScenario(driver, settings);
    var passwordReset = new PasswordResetScenario(driver, settings);
    var customer = TestData.registrationCustomer();

    registration.openPage();
    registration.fillForm(customer);
    registration.submit();
    login.checkPageOpened();

    login.fillCredentials(customer.email(), customer.password());
    login.submit();
    account.checkPageOpened();

    account.signOut();
    account.checkSignedOut();
    account.openPage();
    login.checkPageOpened();

    passwordReset.openPage();
    passwordReset.fillEmail(customer.email());
    passwordReset.submit();
    passwordReset.checkRequestAccepted();
  }
}
