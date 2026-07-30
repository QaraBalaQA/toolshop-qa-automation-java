package io.github.qarabalaqa.toolshop.scenarios.account;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.data.Customer;
import io.github.qarabalaqa.toolshop.pages.account.RegistrationPage;
import java.util.LinkedHashMap;
import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class RegistrationScenario {

  private static final Map<String, String> REQUIRED_ERROR_MESSAGES = requiredErrorMessages();

  private final RegistrationPage page;

  public RegistrationScenario(WebDriver driver, TestSettings settings) {
    this.page = new RegistrationPage(driver, settings);
  }

  public void openPage() {
    page.open("/auth/register");
  }

  public void fillForm(Customer customer) {
    replace(page.firstNameInput(), customer.firstName());
    replace(page.lastNameInput(), customer.lastName());
    replace(page.dateOfBirthInput(), customer.dateOfBirth());
    page.countrySelect().selectByVisibleText(customer.country());
    replace(page.postalCodeInput(), customer.postalCode());
    replace(page.houseNumberInput(), customer.houseNumber());
    waitForAddressAutocomplete();
    replace(page.streetInput(), customer.street());
    replace(page.cityInput(), customer.city());
    replace(page.stateInput(), customer.state());
    replace(page.phoneInput(), customer.phone());
    replace(page.emailInput(), customer.email());
    replace(page.passwordInput(), customer.password());
  }

  public void submit() {
    page.submitButton().click();
  }

  public void checkRequiredFieldErrors() {
    var actualErrors = page.requiredFieldErrors();
    REQUIRED_ERROR_MESSAGES.forEach(
        (selector, expected) ->
            assertThat(actualErrors.get(selector).getText()).contains(expected));
  }

  public void checkPasswordLengthError() {
    assertThat(page.passwordError().getText())
        .contains("Password must be minimal 6 characters long.");
  }

  private static void replace(WebElement element, String value) {
    element.clear();
    element.sendKeys(value);
  }

  private void waitForAddressAutocomplete() {
    page.until(
        ignored ->
            nonBlankValue(page.streetInput())
                && nonBlankValue(page.cityInput())
                && nonBlankValue(page.stateInput()));
  }

  private static boolean nonBlankValue(WebElement element) {
    var value = element.getAttribute("value");
    return value != null && !value.isBlank();
  }

  private static Map<String, String> requiredErrorMessages() {
    var messages = new LinkedHashMap<String, String>();
    messages.put("first-name-error", "First name is required");
    messages.put("last-name-error", "Last name is required");
    messages.put("dob-error", "Date of Birth is required");
    messages.put("country-error", "Country is required");
    messages.put("postal_code-error", "Postcode is required");
    messages.put("house_number-error", "House number is required");
    messages.put("street-error", "Street is required");
    messages.put("city-error", "City is required");
    messages.put("state-error", "State is required");
    messages.put("phone-error", "Phone is required.");
    messages.put("email-error", "Email is required");
    messages.put("password-error", "Password is required");
    return Map.copyOf(messages);
  }
}
