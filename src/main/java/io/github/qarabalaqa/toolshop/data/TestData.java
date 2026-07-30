package io.github.qarabalaqa.toolshop.data;

import java.util.UUID;

public final class TestData {

  private TestData() {}

  public static String availableProductName() {
    return System.getenv().getOrDefault("AVAILABLE_PRODUCT_NAME", "Combination Pliers");
  }

  public static Customer registrationCustomer() {
    var token = UUID.randomUUID().toString().replace("-", "");

    return new Customer(
        "QA",
        "Automation",
        "1990-01-01",
        "Kazakhstan",
        "050000",
        "10",
        "Abay Street",
        "Almaty",
        "Almaty",
        "77010000000",
        "qa.automation." + token + "@example.com",
        "Qa1!" + token);
  }
}
