# AGENTS.md

This repository is a Java 21, Maven-based BDD automation project built with Playwright, Cucumber, and TestNG.

## Project map

- Feature files live under `src/test/resources/features`.
- Step definitions live under `src/test/java/stepdefinitions`.
- Page Object Model classes live under `src/test/java/pages`.
- Browser lifecycle and shared state live under `src/test/java/base` and `src/test/java/hooks`.
- The runner entry point is `src/test/java/runners/TestRunners.java`.

## How to run tests

Use Maven from the repo root:

- `mvn test` — run the default Cucumber/TestNG suite.
- `mvn test -Dtest=TestRunners` — run the runner explicitly.
- `mvn -DskipTests compile` — compile without executing tests.

The runner currently targets the `@SmokeTest` tag, so new scenarios should be added to the correct feature file and tag set when intended for the default run.

## Architecture and conventions

- Keep browser startup and teardown in the shared hooks and `TestContext` flow rather than creating new Playwright instances in individual step definitions.
- Keep selectors and page actions in page classes; step definitions should orchestrate user flows, not contain low-level UI logic.
- Favor TestNG assertions for explicit validation and the existing soft-assert wrapper for non-fatal checks tied to screenshots.
- Use `Page` objects to encapsulate waits, locators, and reusable actions.
- Prefer small, scenario-driven methods in step definitions that map directly to Gherkin steps.

## Claude-specific guidance

When working in this repo, treat the project as a Playwright BDD stack, not a generic Java app. Preserve the current pattern:

1. Add or update feature files in Gherkin.
2. Implement missing step definitions in the matching step class.
3. Add page-object methods for new UI actions or assertions.
4. Keep all browser lifecycle code centralized in the shared hooks/factory classes.
5. Validate with the smallest relevant Maven command before finishing work.

## Do not do

- Do not introduce direct browser code in step definitions or page tests.
- Do not bypass the shared `TestContext` flow for browser setup or cleanup.
- Do not add new test frameworks without updating the Maven configuration and runner setup.
- Do not rename the runner or feature glue paths without updating the Cucumber configuration in `TestRunners.java`.
