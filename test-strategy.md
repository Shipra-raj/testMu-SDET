# Test strategy — TestMu SDET-2

## Scope (what we cover)

- **UI**: login (positive via API precondition + negative data-driven), products/cart flow, contact form validation + happy path.
- **API**: products list + search, auth verify, account lifecycle (create → read → update → delete), contract errors (400/405/404).
- **Integration**: create account via API → `verifyLogin` API sanity → login/assert UI → delete account via API.

## Why Automation Exercise

Single public product with **matching UI + API**, so the integration story is real (not two unrelated demos stitched without context).

## Coverage choices (what we skipped on purpose)

- **True 5xx** is not forced on a third-party demo (not reliable / not ethical to hammer). We still cover **4xx/405** and assert response bodies/messages where stable.
- **WebKit/Safari** is not in the default local path to reduce local setup friction; CI runs **Chrome + Firefox** for the dedicated smoke test.

