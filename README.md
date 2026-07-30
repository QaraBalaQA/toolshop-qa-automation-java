# Toolshop QA Automation — Java

[![QA Checks](https://github.com/QaraBalaQA/toolshop-qa-automation-java/actions/workflows/qa.yml/badge.svg)](https://github.com/QaraBalaQA/toolshop-qa-automation-java/actions/workflows/qa.yml)

> **AI authorship disclosure**
>
> The code and documentation in this repository were produced with OpenAI
> Codex. I defined the requirements, selected the architectural direction,
> reviewed the results, coordinated the iterations, validated the behavior,
> and approved the final implementation. This project is presented as
> AI-assisted work under my coordination, not as unaided manual authorship.

## English

### About

A Java UI test automation portfolio project for
[Practice Software Testing](https://practicesoftwaretesting.com/), built with
JUnit, Selenium WebDriver, AssertJ, Maven, and headless Chrome.

It is a functional counterpart to the
[Ruby implementation](https://github.com/QaraBalaQA/toolshop-qa-automation)
and the
[Python implementation](https://github.com/QaraBalaQA/toolshop-qa-automation-python).
All three repositories cover the same 17 business scenarios while showing how
one test architecture can be expressed in different ecosystems.

### Stack

- Java 21 LTS;
- JUnit 6;
- Selenium 4 and Selenium Manager;
- AssertJ;
- Maven, Spotless, and JaCoCo;
- GitHub Actions.

### Architecture

```text
src/test/java/.../toolshop/
├── account/               # Authentication, registration, reset
├── contact/               # Contact-form validation
├── journeys/              # Critical end-to-end flows
├── shop/                  # Catalog and product rules
└── support/               # Browser lifecycle and CI contract

src/main/java/.../toolshop/
├── pages/                 # Locators and page elements
├── scenarios/             # User actions and assertions
├── config/                # Environment-based settings
└── data/                  # Unique test-data generation
```

The framework has three clear layers:

1. JUnit tests describe business intent.
2. Scenario classes provide reusable actions and assertions.
3. Page Objects encapsulate selectors and Selenium element access.

`BasePage` owns URL navigation and explicit waits. Tests contain no selectors,
and Page Objects contain no complete business journeys.

### Test coverage

The project contains 17 UI tests plus one framework-contract test used by CI.

| Suite | Scope | Command |
|---|---|---|
| `smoke` | Two critical end-to-end journeys | `mvn test -Dgroups=smoke` |
| `regression` | All positive, negative, and boundary UI checks | `mvn test -Dgroups=regression` |
| `framework` | Test inventory and tag contract, no browser | `mvn test -Dgroups=framework` |

Critical journeys:

- catalog search → product details → quantity selection → cart;
- registration → login → account access → logout → password-reset request.

Additional checks cover required fields, invalid emails, unknown credentials,
protected pages, catalog search/reset/sorting, out-of-stock products, minimum
quantity, registration validation, and password length.

### Stability approach

- Explicit waits replace arbitrary sleeps and implicit waits.
- Every test gets an isolated Chrome session that is always closed.
- Selenium Manager resolves the driver automatically.
- Registration uses unique data for every run.
- Address auto-completion is awaited before registration continues.
- A screenshot is saved automatically when a UI test fails.
- The framework contract prevents accidental loss of tests or suite tags.

### Setup and run

Requirements: Java 21, Maven 3.9+, and Google Chrome.

```bash
mvn test -Dgroups=framework
mvn test -Dgroups=smoke
mvn test -Dgroups=regression
```

Headless mode is enabled by default. To watch the browser:

```bash
HEADLESS=false mvn test -Dgroups=smoke
```

Quality checks:

```bash
mvn spotless:check
mvn verify -Dgroups=regression
```

The second command runs the full regression suite, produces a JaCoCo report in
`target/site/jacoco/`, and enforces at least 80% instruction coverage.

### Configuration

| Variable | Default | Purpose |
|---|---|---|
| `WEB_URL` | `https://practicesoftwaretesting.com` | Target environment |
| `HEADLESS` | `true` | Browser visibility |
| `SELENIUM_WAIT_TIME` | `5` | Explicit-wait timeout in seconds |
| `AVAILABLE_PRODUCT_NAME` | `Combination Pliers` | Product used by the shopping journey |

Failure screenshots are written to `artifacts/screenshots/`.

### CI

On each push and pull request, GitHub Actions installs Java 21 in a clean
environment and verifies formatting, compilation, the 17-test inventory, and
the smoke/regression tag contract.

Live browser tests are intentionally not run on GitHub-hosted runners because
the public target presents datacenter IP addresses with an interactive
Cloudflare challenge. A production team would use an allow-listed staging
network or an approved self-hosted runner. CI performs real framework checks;
it does not bypass the challenge or suppress E2E failures.

### Known limitations

- The target is a shared public environment outside this repository's control.
- The account journey creates a user, but no supported cleanup API is exposed.
- Password reset stops after request acceptance; email delivery and token use
  are not covered.
- The suite targets Chrome only and depends on the live public catalog.

### AI collaboration model

OpenAI Codex generated the implementation and documentation. My contribution
was the human coordination layer: defining scope, choosing the reference
architecture, selecting smoke and regression coverage, reviewing the design,
directing revisions, validating runs, and approving publication. The
disclosure is prominent so reviewers can assess both the artifact and my
ability to direct and verify AI-assisted engineering work.

---

## Русский

> **Раскрытие использования AI**
>
> Код и документация этого репозитория созданы с помощью OpenAI Codex. Я
> определял требования, выбирал архитектурное направление, проверял результат,
> координировал итерации, валидировал поведение и принимал финальную реализацию.
> Проект представлен как работа, выполненная AI под моей координацией, а не как
> код, полностью написанный мной вручную без помощи AI.

### О проекте

Java-версия portfolio-проекта по автоматизации UI-тестирования
[Practice Software Testing](https://practicesoftwaretesting.com/) на JUnit,
Selenium WebDriver, AssertJ, Maven и headless Chrome.

Это функциональный аналог
[Ruby-версии](https://github.com/QaraBalaQA/toolshop-qa-automation) и
[Python-версии](https://github.com/QaraBalaQA/toolshop-qa-automation-python).
Все три репозитория покрывают одинаковые 17 бизнес-сценариев и показывают
реализацию одной тестовой архитектуры в разных экосистемах.

### Стек

- Java 21 LTS;
- JUnit 6;
- Selenium 4 и Selenium Manager;
- AssertJ;
- Maven, Spotless и JaCoCo;
- GitHub Actions.

### Архитектура

```text
src/test/java/.../toolshop/
├── account/               # Авторизация, регистрация, reset
├── contact/               # Валидация contact form
├── journeys/              # Критические end-to-end flow
├── shop/                  # Каталог и правила товара
└── support/               # Browser lifecycle и CI-контракт

src/main/java/.../toolshop/
├── pages/                 # Локаторы и элементы страниц
├── scenarios/             # Действия пользователя и assertions
├── config/                # Настройки из environment
└── data/                  # Генерация уникальных тестовых данных
```

Framework состоит из трёх слоёв:

1. JUnit tests описывают бизнес-цель.
2. Scenario-классы содержат переиспользуемые действия и проверки.
3. Page Objects инкапсулируют селекторы и Selenium elements.

`BasePage` отвечает за URL-навигацию и explicit waits. В тестах нет селекторов,
а Page Objects не содержат полных бизнес-journey.

### Тестовое покрытие

Проект содержит 17 UI-тестов и один framework-contract test для CI.

| Suite | Покрытие | Команда |
|---|---|---|
| `smoke` | Два критических end-to-end journey | `mvn test -Dgroups=smoke` |
| `regression` | Все позитивные, негативные и граничные UI-проверки | `mvn test -Dgroups=regression` |
| `framework` | Количество тестов и tags без браузера | `mvn test -Dgroups=framework` |

Критические journey:

- поиск в каталоге → карточка товара → количество → корзина;
- регистрация → login → личный кабинет → logout → запрос reset password.

Дополнительно проверяются обязательные поля, формат email, неизвестные
credentials, защищённая страница, поиск/reset/сортировка каталога,
out-of-stock, минимальное количество, регистрация и длина пароля.

### Стабильность

- Используются explicit waits без произвольных `sleep` и implicit waits.
- Каждый тест получает изолированный Chrome session, который всегда закрывается.
- Selenium Manager автоматически подбирает driver.
- Регистрация использует уникальные данные.
- Address auto-completion ожидается явно.
- При падении UI-теста автоматически сохраняется screenshot.
- Framework-contract защищает от случайного удаления тестов или tags.

### Установка и запуск

Нужны Java 21, Maven 3.9+ и Google Chrome.

```bash
mvn test -Dgroups=framework
mvn test -Dgroups=smoke
mvn test -Dgroups=regression
```

По умолчанию используется headless mode. Для запуска с видимым браузером:

```bash
HEADLESS=false mvn test -Dgroups=smoke
```

Проверки качества:

```bash
mvn spotless:check
mvn verify -Dgroups=regression
```

Последняя команда запускает regression, создаёт JaCoCo report в
`target/site/jacoco/` и требует минимум 80% instruction coverage.

### Конфигурация

| Переменная | По умолчанию | Назначение |
|---|---|---|
| `WEB_URL` | `https://practicesoftwaretesting.com` | Тестовый environment |
| `HEADLESS` | `true` | Видимость браузера |
| `SELENIUM_WAIT_TIME` | `5` | Таймаут explicit wait в секундах |
| `AVAILABLE_PRODUCT_NAME` | `Combination Pliers` | Товар для shopping journey |

Screenshots падений сохраняются в `artifacts/screenshots/`.

### CI

На каждый push и pull request GitHub Actions устанавливает Java 21 в чистом
environment и проверяет форматирование, компиляцию, наличие 17 UI-тестов и
контракт smoke/regression tags.

Live browser tests не запускаются на GitHub-hosted runners: публичный target
показывает datacenter IP интерактивную Cloudflare-проверку. В production
понадобился бы allow-listed staging network или согласованный self-hosted
runner. CI выполняет реальные framework checks, не обходя challenge и не
подавляя E2E failures.

### Ограничения

- Публичный target не контролируется этим репозиторием.
- Account journey создаёт пользователя, но cleanup API не предоставлен.
- Password reset покрыт до принятия запроса, без проверки письма и token.
- Suite рассчитан на Chrome и зависит от live-каталога.

### Модель работы с AI

OpenAI Codex создал реализацию и документацию. Мой вклад — координация:
определение scope, выбор архитектуры, формирование smoke/regression,
ревью дизайна, постановка правок, валидация запусков и решение о публикации.
Раскрытие сделано заметным, чтобы reviewer мог оценить как технический
артефакт, так и мою способность направлять и проверять AI-assisted работу.
