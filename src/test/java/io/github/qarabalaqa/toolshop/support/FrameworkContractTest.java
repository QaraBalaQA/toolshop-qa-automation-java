package io.github.qarabalaqa.toolshop.support;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.qarabalaqa.toolshop.account.AuthenticationTest;
import io.github.qarabalaqa.toolshop.account.PasswordResetTest;
import io.github.qarabalaqa.toolshop.account.RegistrationTest;
import io.github.qarabalaqa.toolshop.contact.ContactFormTest;
import io.github.qarabalaqa.toolshop.journeys.CustomerAccountJourneyTest;
import io.github.qarabalaqa.toolshop.journeys.ShoppingJourneyTest;
import io.github.qarabalaqa.toolshop.shop.CatalogTest;
import io.github.qarabalaqa.toolshop.shop.ProductRulesTest;
import java.lang.reflect.Method;
import java.util.List;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

@Tag("framework")
class FrameworkContractTest {

  private static final List<Class<?>> UI_TEST_CLASSES =
      List.of(
          AuthenticationTest.class,
          PasswordResetTest.class,
          RegistrationTest.class,
          ContactFormTest.class,
          CustomerAccountJourneyTest.class,
          ShoppingJourneyTest.class,
          CatalogTest.class,
          ProductRulesTest.class);

  @Test
  void preservesPortfolioTestCountAndSuiteTags() {
    var uiTestCount =
        UI_TEST_CLASSES.stream()
            .flatMap(testClass -> List.of(testClass.getDeclaredMethods()).stream())
            .filter(FrameworkContractTest::isTest)
            .count();
    var smokeClasses =
        UI_TEST_CLASSES.stream().filter(testClass -> hasTag(testClass, "smoke")).toList();

    assertThat(uiTestCount).isEqualTo(17);
    assertThat(UI_TEST_CLASSES).allMatch(testClass -> hasTag(testClass, "regression"));
    assertThat(smokeClasses)
        .containsExactlyInAnyOrder(CustomerAccountJourneyTest.class, ShoppingJourneyTest.class);
  }

  private static boolean isTest(Method method) {
    return method.isAnnotationPresent(Test.class);
  }

  private static boolean hasTag(Class<?> testClass, String expected) {
    return List.of(testClass.getAnnotationsByType(Tag.class)).stream()
        .map(Tag::value)
        .anyMatch(expected::equals);
  }
}
