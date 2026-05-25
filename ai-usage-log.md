# AI usage log:

## Short summary (plain English)

I own the **thinking, structure, and most of the implementation** for this assignment. I used **Cursor** mainly for **speed** — drafts, boilerplate, and wording — then I **ran the tests locally**, adjusted **waits/locators/assertions**, and did the **final review** myself.

---

## What I did myself (ownership)

- **Choose the target application** — Automation Exercise for both UI and API so the integration flow is real, not stitched from unrelated sites.
- **Defined the framework shape** — where Page Objects live, separate API client, integration test idea
- **Executed and debugged tests** — ran from Eclipse / Maven, inspected **failures**, **timeouts**, and **flaky** behaviour, then updated code accordingly.
- **`test-strategy.md` and `README.md`** — coverage and risks — I wrote and refined these.
- **Final pass** — package naming, comments, and anything a reviewer must understand — I checked at the end.

---

## Where Cursor helped a little (limited scope)

- **Maven + folder skeleton** — help with an initial **`pom.xml`**, packages, and basic file layout; I changed it later where needed.
- **Boilerplate code** — first drafts for RestAssured form calls, Extent wiring; I then tuned **assertions, waits, and endpoints** after my own test runs.
- **Documentation wording** — light polish for README / docs; **technical meaning and facts** are my decisions.
- **Learning aid** — occasionally used it to clarify a pattern (“how does X usually work?”), then **applied** the approach in this project myself.

---

## One-line summary (for reviewers)

**“Design and testing decisions are mine; AI was used in a limited way for drafts and speed, and the final result was verified by running the suite locally.”**

---