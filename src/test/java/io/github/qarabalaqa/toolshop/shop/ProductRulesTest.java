package io.github.qarabalaqa.toolshop.shop;

import io.github.qarabalaqa.toolshop.data.TestData;
import io.github.qarabalaqa.toolshop.scenarios.shop.CatalogScenario;
import io.github.qarabalaqa.toolshop.scenarios.shop.ProductScenario;
import io.github.qarabalaqa.toolshop.support.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("regression")
@DisplayName("Product rules")
public class ProductRulesTest extends BaseUiTest {

  @Test
  @DisplayName("prevents adding an out-of-stock product to the cart")
  void outOfStockProduct() {
    var catalog = new CatalogScenario(driver, settings);
    var product = new ProductScenario(driver, settings);

    catalog.openPage();
    var productName = catalog.openOutOfStockProduct();

    product.checkPageOpened(productName);
    product.checkAddToCartDisabled();
  }

  @Test
  @DisplayName("does not allow quantity to go below one")
  void minimumProductQuantity() {
    var catalog = new CatalogScenario(driver, settings);
    var product = new ProductScenario(driver, settings);
    var productName = TestData.availableProductName();

    catalog.openPage();
    catalog.search(productName);
    catalog.openProduct(productName);

    product.checkMinimumQuantity();
  }
}
