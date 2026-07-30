package io.github.qarabalaqa.toolshop.scenarios.shop;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.shop.ProductPage;
import org.openqa.selenium.WebDriver;

public final class ProductScenario {

  private final ProductPage page;

  public ProductScenario(WebDriver driver, TestSettings settings) {
    this.page = new ProductPage(driver, settings);
  }

  public void checkPageOpened(String productName) {
    assertThat(page.productName().getText().strip()).isEqualTo(productName);
  }

  public void addToCart() {
    page.addToCartButton().click();
  }

  public void increaseQuantity() {
    page.increaseQuantityButton().click();
    page.until(ignored -> Integer.parseInt(page.quantity().getAttribute("value")) == 2);
  }

  public void openCart() {
    page.cartLink().click();
  }

  public void checkDetailsPresent() {
    var price = Double.parseDouble(page.unitPrice().getText().replace("$", "").replace(",", ""));
    assertThat(price).isPositive();
    assertThat(page.description().getText()).isNotBlank();
    assertThat(page.specifications().isDisplayed()).isTrue();
    assertThat(page.specificationRows()).isNotEmpty();
  }

  public void checkMinimumQuantity() {
    assertThat(Integer.parseInt(page.quantity().getAttribute("value"))).isEqualTo(1);
    page.decreaseQuantityButton().click();
    assertThat(Integer.parseInt(page.quantity().getAttribute("value"))).isEqualTo(1);
  }

  public void checkAddToCartDisabled() {
    assertThat(page.outOfStockStatus().getText().strip()).isEqualTo("Out of stock");
    assertThat(page.addToCartButton().isEnabled()).isFalse();
  }
}
