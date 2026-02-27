# False Positive Detection Rules (Section 8)

Flag and fix tests that match any of the following.

## Rules

1. **Action executed but no state change**  
   After tap/navigation/input, assert that the UI changed (e.g. new element visible, previous gone). Use `ActionWrapper.performActionAndValidate(..., true)` or `ElementSnapshotComparator.assertStateChanged(...)`.

2. **Screenshot captured but no assertion**  
   Every test must have at least one assertion (Assert.assertTrue, assertEquals, DataValidator.*). No test that only takes a screenshot and passes.

3. **API called but response not validated**  
   If a test (or app flow) triggers an API call, assert response status/schema or that UI reflects the response (e.g. list updated).

4. **Form submitted but no success/error validation**  
   After submit: assert success message or error message or navigation to next screen. Do not assume pass because no exception.

5. **Same screen remains after navigation**  
   After navigateToTab or tap that should change screen: assert target page unique element is visible and (if possible) previous screen element is gone. Use `Page.isAt(driver)` after navigation.

6. **Data displayed but never compared**  
   If test displays user name, email, or any data field, add assertion that value equals expected (or contains expected). Use `DataValidator.assertUiEqualsExpected` or `assertUiContains`.

## How to fix

- Add `AppStateGuardian.assertOnScreenOrFail(...)` before actions that must happen on a specific page.
- Add `Assert.assertTrue(...)` or `DataValidator.*` for every test.
- Use `ActionWrapper.performActionAndValidate` for actions that must change the UI.
- After form submit: wait for next screen or error element, then assert.

## Script (optional)

To find tests with no assertion string, run from repo root:

```bash
rg -l "@Test" src/test --type java | while read f; do
  if ! rg -q "Assert\.|assertTrue|assertEquals|DataValidator\.|assertStateChanged" "$f"; then
    echo "Possible no-assert: $f"
  fi
done
```

Rewrite any reported test with strict validation.
