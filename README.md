# TestMu SDET-2 — Selenium + Java framework

Public demo target: **Automation Exercise** (`https://automationexercise.com`). Same site is used for **UI** and **public REST APIs**, so we can do a real **API → UI** flow (create user via API, login/assert in browser, delete via API).

Before you submit, rename the GitHub repo to: `testmu-sdet-2-<yourname>` (as per the brief).

## What is inside

- **UI**: Page Object Model under `src/test/java/com/testmu/framework/pages`
- **API**: RestAssured client `com.testmu.framework.api.AutomationExerciseClient`
- **Integration**: `CreateUserApiThenLoginUiTest`
- **Cross-browser smoke**: `CrossBrowserSmokeTest` runs **Chrome + Firefox** on CI (`CI=true`), **Chrome only** locally (so you do not need Firefox installed on your laptop).
- **Reporting**: Extent Spark HTML at `target/extent/index.html` (screenshots attached on UI failures)
- **CI**: GitHub Actions workflow `.github/workflows/testmu-ci.yml` (runs `mvn test`, uploads `target/surefire-reports` + `target/extent`)

## Prerequisites

- **JDK 17+**
- **Maven 3.9+** (or use your IDE’s Maven runner)
- **Chrome** installed (required). **Firefox** optional (only used when `CI=true` for the smoke test).

## How to run

### Option A — IntelliJ / Eclipse (easiest if CLI is not set up)

1. **File → Open** the folder `testmu-sdet-2-assignment` (the one that contains `pom.xml`).
2. Let the IDE import the Maven project.
3. Open the **Maven** tool window → `testmu-sdet-2-assignment` → **Lifecycle** → double‑click **`test`**.

### Option B — Command line (needs JDK 17+ and Maven on PATH)

```powershell
cd "c:\Users\Shipra Kumari\Desktop\General searches\testmu-sdet-2-assignment"
mvn test
```

Or use the helper script (still needs `java` + `mvn` available):

```powershell
cd "c:\Users\Shipra Kumari\Desktop\General searches\testmu-sdet-2-assignment"
powershell -ExecutionPolicy Bypass -File .\scripts\run-tests.ps1
```

Optional browser for the UI suite (JUnit extension):

```powershell
mvn test -Dbrowser=firefox
```

After a successful run, open the HTML report:

```powershell
start .\target\extent\index.html
```

## Configuration

Edit `src/test/resources/config.properties` if you point to a different environment.

