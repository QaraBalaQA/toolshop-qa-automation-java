package io.github.qarabalaqa.toolshop.shop;

import io.github.qarabalaqa.toolshop.scenarios.shop.CatalogScenario;
import io.github.qarabalaqa.toolshop.support.BaseUiTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("regression")
@DisplayName("Product catalog")
public class CatalogTest extends BaseUiTest {

  @Test
  @DisplayName("shows an empty state when no products match the query")
  void noSearchResults() {
    var catalog = new CatalogScenario(driver, settings);
    var query = "no-such-product-qa-987654";

    catalog.openPage();
    catalog.search(query);
    catalog.checkNoResults(query);
  }

  @Test
  @DisplayName("returns only products matching a partial-name query")
  void partialNameSearch() {
    var catalog = new CatalogScenario(driver, settings);
    var query = "Pliers";

    catalog.openPage();
    catalog.search(query);
    catalog.checkAllProductsMatch(query);
  }

  @Test
  @DisplayName("restores the catalog after resetting a search")
  void resetSearch() {
    var catalog = new CatalogScenario(driver, settings);
    var query = "no-such-product-qa-987654";

    catalog.openPage();
    catalog.search(query);
    catalog.checkNoResults(query);
    catalog.resetSearch();
    catalog.checkSearchReset();
  }

  @Test
  @DisplayName("sorts products by price from low to high")
  void sortByAscendingPrice() {
    var catalog = new CatalogScenario(driver, settings);

    catalog.openPage();
    catalog.sortBy("Price (Low - High)");
    catalog.checkProductsSortedByPriceAscending();
  }
}
