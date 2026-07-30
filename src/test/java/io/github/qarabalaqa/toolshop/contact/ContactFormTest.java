package io.github.qarabalaqa.toolshop.contact;

import io.github.qarabalaqa.toolshop.scenarios.contact.ContactScenario;
import io.github.qarabalaqa.toolshop.support.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("regression")
@DisplayName("Contact form")
public class ContactFormTest extends BaseUiTest {

  @Test
  @DisplayName("shows validation errors for every required field")
  void requiredContactFields() {
    var contact = new ContactScenario(driver, settings);

    contact.openPage();
    contact.submit();
    contact.checkRequiredFieldErrors();
  }

  @Test
  @DisplayName("rejects an incorrectly formatted email address")
  void invalidContactEmail() {
    var contact = new ContactScenario(driver, settings);

    contact.openPage();
    contact.fillForm("invalid-email");
    contact.submit();
    contact.checkEmailFormatError();
  }
}
