package io.github.qarabalaqa.toolshop.pages.account;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.BasePage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public final class RegistrationPage extends BasePage {

  private static final List<String> REQUIRED_ERROR_SELECTORS =
      List.of(
          "first-name-error",
          "last-name-error",
          "dob-error",
          "country-error",
          "postal_code-error",
          "house_number-error",
          "street-error",
          "city-error",
          "state-error",
          "phone-error",
          "email-error",
          "password-error");

  public RegistrationPage(WebDriver driver, TestSettings settings) {
    super(driver, settings);
  }

  public WebElement field(String dataTest) {
    return visible(By.cssSelector("[data-test='" + dataTest + "']"));
  }

  public WebElement firstNameInput() {
    return field("first-name");
  }

  public WebElement lastNameInput() {
    return field("last-name");
  }

  public WebElement dateOfBirthInput() {
    return field("dob");
  }

  public Select countrySelect() {
    return new Select(field("country"));
  }

  public WebElement postalCodeInput() {
    return field("postal_code");
  }

  public WebElement houseNumberInput() {
    return field("house_number");
  }

  public WebElement streetInput() {
    return field("street");
  }

  public WebElement cityInput() {
    return field("city");
  }

  public WebElement stateInput() {
    return field("state");
  }

  public WebElement phoneInput() {
    return field("phone");
  }

  public WebElement emailInput() {
    return field("email");
  }

  public WebElement passwordInput() {
    return field("password");
  }

  public WebElement submitButton() {
    return clickable(By.cssSelector("[data-test='register-submit']"));
  }

  public WebElement passwordError() {
    return visible(By.cssSelector("[data-test='password-error']"));
  }

  public Map<String, WebElement> requiredFieldErrors() {
    var errors = new LinkedHashMap<String, WebElement>();
    REQUIRED_ERROR_SELECTORS.forEach(
        selector ->
            errors.put(selector, visible(By.cssSelector("[data-test='" + selector + "']"))));
    return errors;
  }
}
