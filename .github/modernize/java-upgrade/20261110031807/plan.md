# Upgrade Plan: Project_205 (20261110031807)

- **Generated**: 2026-11-09
- **HEAD Branch**: main
- **HEAD Commit ID**: N/A (not returned by the version-control status tool)

## Available Tools

**JDKs**
- JDK 21.0.8: `C:\Program Files\Java\jdk-21` (base JDK, used for baseline)
- JDK 25: **<TO_BE_INSTALLED>** (required for upgrade and final validation)

**Build Tools**
- Maven: **<TO_BE_INSTALLED>** (install Maven 3.9.15; no wrapper is present)

## Guidelines

> Note: You can add any specific guidelines or constraints for the upgrade process here if needed, bullet points are preferred.

## Options

- Working branch: appmod/java-upgrade-20261110031807
- Run tests before and after the upgrade: true

## Upgrade Goals

- Java runtime: 25 (latest LTS)

## Technology Stack

| Technology/Dependency | Current | Min Compatible Version | Why Incompatible |
| --------------------- | ------- | ---------------------- | ---------------- |
| Java | 21 | 25 | User requested latest LTS |
| Maven | not installed | 3.9.15 | Required to execute reproducible Maven baseline and verification |
| Maven Compiler Plugin | 3.15.0 (Maven default lifecycle) | 3.15.0 | Already supports modern `release` configuration |
| OpenJFX Controls/FXML | 21 | 21 | No known Java 25 incompatibility; dependency upgrade is outside the requested runtime change |

## Derived Upgrades

- Configure Maven compilation with `maven.compiler.release=25`; the current compiler plugin is already 3.15.0.
- Configure the VS Code Java project runtime to use the installed JDK 25 so launch/debug uses the upgraded runtime.
- Configure Maven to compile Java files from either the current root-level `house` layout or the previous `src/house` layout; neither is Maven's default source directory.

## Impact Analysis

### Dependency Changes

| File | Dependency | Current | Action | Target | Reason |
|------|-----------|---------|--------|--------|--------|
| pom.xml | maven-compiler-plugin | 3.15.0 (implicit) | pin | 3.15.0 | Pin the already-selected version used to compile Java 25 and avoid Maven model warnings |
| pom.xml | javafx-controls | 21 | keep | 21 | Not required to change for the runtime target |
| pom.xml | javafx-fxml | 21 | keep | 21 | Not required to change for the runtime target |

### Source Code Changes

No source API migration is identified; the target changes only the Java runtime/compiler level.

### Configuration Changes

| File | Property/Setting | Current | Required Change | Reason |
|------|------------------|---------|-----------------|--------|
| pom.xml | compiler source/target | 21 | Replace with `maven.compiler.release=25` | Compile against Java 25 language/API level |
| pom.xml | source directory | Maven default (`src/main/java`) | Set the project root as the source root and include `house/**/*.java` and `src/house/**/*.java` | The checked-out branch has root-level `house` sources; the earlier `src/house` layout must also remain supported |
| .vscode/settings.json | `java.configuration.runtimes` | Not configured | Register installed JDK 25 as default runtime | Make VS Code Java launch/debug use Java 25 |

### CI/CD Changes

No CI/CD files were found in the workspace.

### Risks & Warnings

- **No automated test suite is present**: `HouseListTester` is a console `main` class, not a framework test. **Mitigation**: Ensure Maven compiles all files under `src`, run Maven tests, and record the absence of discovered tests; retain the console tester for manual functional checks.
- **JavaFX runtime linkage**: The POM declares JavaFX 21 while local VS Code settings reference a JavaFX 27 SDK. **Mitigation**: Keep existing dependency versions unchanged and verify the upgraded project compiles; report any runtime linkage problem rather than silently upgrading unrelated dependencies.

## Upgrade Steps

- Step 1: Setup Environment
  - **Rationale**: Java 25 and Maven are not installed; both are needed for baseline and target validation.
  - **Changes to Make**: Install JDK 25 and Maven 3.9.15.
  - **Verification**: List installed JDKs and Mavens; Java 25 and Maven 3.9.15 must be available.
- Step 2: Setup Baseline
  - **Rationale**: Establish current-JDK compilation and test results before changing project configuration.
  - **Changes to Make**: No project files; run the baseline commands as specified.
  - **Verification**: `mvn clean compile test-compile -q` then `mvn clean test -q`, using JDK 21.0.8. Record compilation and test outcomes.
- Step 3: Upgrade Java Runtime Configuration
  - **Rationale**: Apply the requested Java 25 target and ensure the existing source tree and VS Code runtime use it.
  - **Changes to Make**: Apply the Configuration Changes above; leave JavaFX versions unchanged.
  - **Verification**: Review the diff, then `mvn clean test-compile -q` with JDK 25. Expected: production sources compile; no test sources are currently configured.
- Step 4: Final Validation
  - **Rationale**: Confirm all target versions and run a clean build/test on the upgraded runtime.
  - **Changes to Make**: Resolve any compilation or test failures exposed by the Java 25 build; do not defer fixes.
  - **Verification**: With JDK 25, run `mvn clean test-compile -q` and `mvn clean test -q`. Expected: both succeed; record the test count (currently no automated tests are identified).
