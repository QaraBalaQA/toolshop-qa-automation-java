package io.github.qarabalaqa.toolshop.scenarios.contact;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.contact.ContactPage;
import java.util.List;
import org.openqa.selenium.WebDriver;

public final class ContactScenario {

  private static final List<String> REQUIRED_ERRORS =
      List.of(
          "First name is required",
          "Last name is required",
          "Email is required",
          "Subject is required",
          "Message is required");

  private final ContactPage page;

  public ContactScenario(WebDriver driver, TestSettings settings) {
    this.page = new ContactPage(driver, settings);
  }

  public void openPage() {
    page.open("/contact");
  }

  public void submit() {
    page.submitButton().click();
  }

  public void fillForm(String email) {
    page.firstNameInput().sendKeys("QA");
    page.lastNameInput().sendKeys("Automation");
    page.emailInput().sendKeys(email);
    page.subjectSelect().selectByVisibleText("Customer service");
    page.messageInput().sendKeys("This is an automated test message for contact form validation.");
  }

  public void checkRequiredFieldErrors() {
    var actualErrors =
        page.requiredFieldErrors().stream().map(error -> error.getText().strip()).toList();
    assertThat(actualErrors).isEqualTo(REQUIRED_ERRORS);
  }

  public void checkEmailFormatError() {
    assertThat(page.emailError().getText().strip()).isEqualTo("Email format is invalid");
  }
}
