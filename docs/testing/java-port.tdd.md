# Java port — TDD log

## Contract first

The Java port started with eight JUnit test classes containing the same 17 UI
scenarios as the Ruby and Python implementations. The first `mvn test-compile`
failed because the Page Object, Scenario, data, configuration, and browser
support classes did not exist.

## Minimal implementation

The implementation added only the layers required by that contract:

- Page Objects own selectors and element access;
- Scenario classes own user actions and assertions;
- tests own business intent;
- shared support owns browser lifecycle, explicit waits, configuration, unique
  data, and failure screenshots.

## Verification

The framework contract checks the exact UI-test count and suite tags without
calling the live target. Live smoke and regression suites are verified
separately against Practice Software Testing.
