package io.github.qarabalaqa.toolshop.pages.shop;

import io.github.qarabalaqa.toolshop.config.TestSettings;
import io.github.qarabalaqa.toolshop.pages.BasePage;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public final class CatalogPage extends BasePage {

  private static final By PRODUCT_NAMES = By.cssSelector("[data-test='product-name']");
  private static final By PRODUCT_PRICES = By.cssSelector("[data-test='product-price']");

  public CatalogPage(WebDriver driver, TestSettings settings) {
    super(driver, settings);
  }

  public WebElement searchInput() {
    return visible(By.cssSelector("[data-test='search-query']"));
  }

  public WebElement searchButton() {
    return clickable(By.cssSelector("[data-test='search-submit']"));
  }

  public WebElement searchResetButton() {
    return clickable(By.cssSelector("[data-test='search-reset']"));
  }

  public Select sortSelect() {
    return new Select(visible(By.cssSelector("[data-test='sort']")));
  }

  public WebElement productCard(String productName) {
    return allPresent(PRODUCT_NAMES).stream()
        .filter(product -> product.getText().strip().equals(productName))
        .findFirst()
        .orElseThrow(() -> new AssertionError("Product not found: " + productName))
        .findElement(By.xpath("./ancestor::a[starts-with(@data-test, 'product-')]"));
  }

  public WebElement outOfStockProductCard() {
    return visible(By.cssSelector("[data-test='out-of-stock']"))
        .findElement(By.xpath("./ancestor::a[starts-with(@data-test, 'product-')]"));
  }

  public String productName(WebElement productCard) {
    return productCard.findElement(By.cssSelector("[data-test='product-name']")).getText().strip();
  }

  public WebElement searchResultCount() {
    return visible(By.cssSelector("[data-test='search-result-count']"));
  }

  public List<String> productNames() {
    return allPresent(PRODUCT_NAMES).stream().map(element -> element.getText().strip()).toList();
  }

  public List<Double> productPrices() {
    return allPresent(PRODUCT_PRICES).stream()
        .map(element -> element.getText().replace("$", "").replace(",", ""))
        .map(Double::parseDouble)
        .toList();
  }

  public WebElement noResults() {
    return visible(By.cssSelector("[data-test='no-results']"));
  }
}
