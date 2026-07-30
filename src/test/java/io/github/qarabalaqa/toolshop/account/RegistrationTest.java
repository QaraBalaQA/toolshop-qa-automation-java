package io.github.qarabalaqa.toolshop.account;

import io.github.qarabalaqa.toolshop.data.TestData;
import io.github.qarabalaqa.toolshop.scenarios.account.RegistrationScenario;
import io.github.qarabalaqa.toolshop.support.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("regression")
@DisplayName("Customer registration")
public class RegistrationTest extends BaseUiTest {

  @Test
  @DisplayName("shows validation errors for every required field")
  void requiredRegistrationFields() {
    var registration = new RegistrationScenario(driver, settings);

    registration.openPage();
    registration.submit();
    registration.checkRequiredFieldErrors();
  }

  @Test
  @DisplayName("rejects a password shorter than six characters")
  void shortRegistrationPassword() {
    var registration = new RegistrationScenario(driver, settings);
    var customer = TestData.registrationCustomer().withPassword("abc");

    registration.openPage();
    registration.fillForm(customer);
    registration.submit();
    registration.checkPasswordLengthError();
  }
}
