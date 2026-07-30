package io.github.qarabalaqa.toolshop.scenarios.shop;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.shop.CatalogPage;
import java.util.ArrayList;
import java.util.regex.Pattern;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public final class CatalogScenario {

  private final WebDriver driver;
  private final CatalogPage page;

  public CatalogScenario(WebDriver driver, TestSettings settings) {
    this.driver = driver;
    this.page = new CatalogPage(driver, settings);
  }

  public void openPage() {
    page.open("/");
  }

  public void search(String query) {
    replace(page.searchInput(), query);
    page.searchButton().click();
  }

  public void resetSearch() {
    page.searchResetButton().click();
  }

  public void sortBy(String option) {
    page.sortSelect().selectByVisibleText(option);
  }

  public void checkProductShown(String productName) {
    assertThat(page.productCard(productName).isDisplayed()).isTrue();
  }

  public void checkAllProductsMatch(String query) {
    var resultPattern =
        Pattern.compile(
            "products? found for '" + Pattern.quote(query) + "'", Pattern.CASE_INSENSITIVE);
    assertThat(resultPattern.matcher(page.searchResultCount().getText().strip()).find()).isTrue();

    var productNames =
        page.until(
            ignored -> {
              var names = page.productNames();
              return !names.isEmpty() && names.stream().allMatch(name -> name.contains(query))
                  ? names
                  : null;
            });
    assertThat(productNames).hasSizeGreaterThan(1).allMatch(name -> name.contains(query));
  }

  public void checkSearchReset() {
    page.until(ignored -> page.searchInput().getAttribute("value").isEmpty());
    assertThat(page.productNames()).isNotEmpty();
    assertThat(driver.findElements(By.cssSelector("[data-test='no-results']"))).isEmpty();
  }

  public void checkProductsSortedByPriceAscending() {
    var prices =
        page.until(
            ignored -> {
              var actual = page.productPrices();
              var sorted = new ArrayList<>(actual);
              sorted.sort(Double::compareTo);
              return actual.equals(sorted) ? actual : null;
            });
    assertThat(prices).isSorted();
  }

  public void openProduct(String productName) {
    page.productCard(productName).click();
  }

  public void checkNoResults(String query) {
    var expectedCount = "0 products found for '" + query + "'";
    page.until(ignored -> page.searchResultCount().getText().strip().equals(expectedCount));
    assertThat(page.noResults().getText().strip()).isEqualTo("There are no products found.");
  }

  public String openOutOfStockProduct() {
    var productCard = page.outOfStockProductCard();
    var productName = page.productName(productCard);
    productCard.click();
    return productName;
  }

  private static void replace(WebElement element, String value) {
    element.clear();
    element.sendKeys(value);
  }
}
