package io.github.qarabalaqa.toolshop.pages.contact;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.BasePage;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public final class ContactPage extends BasePage {

  private static final List<String> REQUIRED_ERROR_SELECTORS =
      List.of(
          "first-name-error", "last-name-error", "email-error", "subject-error", "message-error");

  public ContactPage(WebDriver driver, TestSettings settings) {
    super(driver, settings);
  }

  public WebElement field(String dataTest) {
    return visible(By.cssSelector("[data-test='" + dataTest + "']"));
  }

  public WebElement submitButton() {
    return clickable(By.cssSelector("[data-test='contact-submit']"));
  }

  public WebElement firstNameInput() {
    return field("first-name");
  }

  public WebElement lastNameInput() {
    return field("last-name");
  }

  public WebElement emailInput() {
    return field("email");
  }

  public Select subjectSelect() {
    return new Select(field("subject"));
  }

  public WebElement messageInput() {
    return field("message");
  }

  public WebElement emailError() {
    return visible(By.cssSelector("[data-test='email-error']"));
  }

  public List<WebElement> requiredFieldErrors() {
    return REQUIRED_ERROR_SELECTORS.stream()
        .map(selector -> visible(By.cssSelector("[data-test='" + selector + "']")))
        .toList();
  }
}
