package io.github.qarabalaqa.toolshop.pages.shop;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.BasePage;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class ProductPage extends BasePage {

  public ProductPage(WebDriver driver, TestSettings settings) {
    super(driver, settings);
  }

  private WebElement element(String dataTest) {
    return visible(By.cssSelector("[data-test='" + dataTest + "']"));
  }

  public WebElement productName() {
    return element("product-name");
  }

  public WebElement addToCartButton() {
    return present(By.cssSelector("[data-test='add-to-cart']"));
  }

  public WebElement unitPrice() {
    return element("unit-price");
  }

  public WebElement description() {
    return element("product-description");
  }

  public WebElement specifications() {
    return element("product-specs");
  }

  public List<WebElement> specificationRows() {
    return allPresent(By.cssSelector("[data-test='spec-row']"));
  }

  public WebElement quantity() {
    return element("quantity");
  }

  public WebElement increaseQuantityButton() {
    return clickable(By.cssSelector("[data-test='increase-quantity']"));
  }

  public WebElement decreaseQuantityButton() {
    return clickable(By.cssSelector("[data-test='decrease-quantity']"));
  }

  public WebElement cartLink() {
    return clickable(By.cssSelector("[data-test='nav-cart']"));
  }

  public WebElement outOfStockStatus() {
    return element("out-of-stock");
  }
}
