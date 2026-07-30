package io.github.qarabalaqa.toolshop.journeys;

import io.github.qarabalaqa.toolshop.data.TestData;
import io.github.qarabalaqa.toolshop.scenarios.shop.CartScenario;
import io.github.qarabalaqa.toolshop.scenarios.shop.CatalogScenario;
import io.github.qarabalaqa.toolshop.scenarios.shop.ProductScenario;
import io.github.qarabalaqa.toolshop.support.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("smoke")
@Tag("regression")
@DisplayName("Shopping journey")
public class ShoppingJourneyTest extends BaseUiTest {

  @Test
  @DisplayName("finds a product, reviews it and adds the selected quantity to the cart")
  void shoppingJourney() {
    var catalog = new CatalogScenario(driver, settings);
    var product = new ProductScenario(driver, settings);
    var cart = new CartScenario(driver, settings);
    var productName = TestData.availableProductName();

    catalog.openPage();
    catalog.search(productName);
    catalog.checkProductShown(productName);
    catalog.openProduct(productName);

    product.checkPageOpened(productName);
    product.checkDetailsPresent();
    product.increaseQuantity();
    product.addToCart();
    product.openCart();

    cart.checkContains(productName, 2);
  }
}
