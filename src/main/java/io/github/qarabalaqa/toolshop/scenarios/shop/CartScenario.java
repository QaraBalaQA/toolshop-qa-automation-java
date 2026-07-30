package io.github.qarabalaqa.toolshop.scenarios.shop;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.shop.CartPage;
import org.openqa.selenium.WebDriver;

public final class CartScenario {

  private final CartPage page;

  public CartScenario(WebDriver driver, TestSettings settings) {
    this.page = new CartPage(driver, settings);
  }

  public void checkContains(String productName, int quantity) {
    assertThat(page.productName().getText().strip()).isEqualTo(productName);
    assertThat(Integer.parseInt(page.productQuantity().getAttribute("value"))).isEqualTo(quantity);
  }
}
