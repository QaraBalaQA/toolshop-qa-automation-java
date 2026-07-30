package io.github.qarabalaqa.toolshop.pages.shop;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class CartPage extends BasePage {

  public CartPage(WebDriver driver, TestSettings settings) {
    super(driver, settings);
  }

  public WebElement productName() {
    return visible(By.cssSelector("[data-test='product-title']"));
  }

  public WebElement productQuantity() {
    return visible(By.cssSelector("[data-test='product-quantity']"));
  }
}
