# Shopping Cart Test Documentation

## 1. Test Case Components

Each test case follows this structure:

- Test Case ID: unique identifier
- Test Title: short description of what is tested
- Objective: what the test tries to verify
- Preconditions: what must be true before the test runs
- Test Data: inputs used in the test
- Steps: ordered actions to perform
- Expected Result: what should happen if the system works correctly
- Actual Result: what actually happened, filled in after execution
- Status: Pass, Fail, or Blocked
- Priority: importance of the test

## 2. Example of a Well-Constructed Test Case

TC-CART-001 below is an example of a well-constructed test case because it includes the objective, preconditions, test data, test steps, expected result, actual result, status, and priority.

## 3. Manual Test Cases for Periplus Shopping Cart

### TC-CART-001: Add one product to cart

Objective: Verify that a logged-in user can add one available product to the cart.

Preconditions: User has a registered Periplus account. The product is available.

Test Data: Search keyword: python

Steps:
1. Open the Periplus website.
2. Log in with valid credentials.
3. Search for a product.
4. Open the product detail page.
5. Click Add to Cart.
6. Open the cart page.

Expected Result: The selected product appears in the cart.

Actual Result: To be filled after execution.

Status: To be filled after execution.

Priority: High

---

### TC-CART-002: View cart after adding product

Objective: Verify that the cart page shows the added product correctly.

Preconditions: User is logged in. At least one product has been added to the cart.

Test Data: Existing added product.

Steps:
1. Open the cart page.
2. Check the product title, quantity, and price.

Expected Result: Product title, quantity, and price are displayed correctly.

Actual Result: To be filled after execution.

Status: To be filled after execution.

Priority: High

---

### TC-CART-003: Increase product quantity in cart

Objective: Verify that a user can increase the quantity of a product in the cart.

Preconditions: User is logged in. One product is in the cart with quantity 1.

Test Data: New quantity: 2

Steps:
1. Open the cart page.
2. Change the product quantity from 1 to 2.
3. Confirm or update the cart.

Expected Result: Product quantity changes to 2 and the subtotal updates accordingly.

Actual Result: To be filled after execution.

Status: To be filled after execution.

Priority: Medium

---

### TC-CART-004: Remove product from cart

Objective: Verify that a user can remove a product from the cart.

Preconditions: User is logged in. At least one product is in the cart.

Test Data: Existing cart item.

Steps:
1. Open the cart page.
2. Click the Remove button next to the product.
3. Confirm removal if prompted.

Expected Result: The product is removed. The cart becomes empty or shows remaining items.

Actual Result: To be filled after execution.

Status: To be filled after execution.

Priority: High

---

### TC-CART-005: Cart persists after page refresh

Objective: Verify that cart contents remain after the page is refreshed.

Preconditions: User is logged in. At least one product is in the cart.

Test Data: Existing cart item.

Steps:
1. Open the cart page.
2. Refresh the page.
3. Check the cart contents.

Expected Result: The product remains in the cart after refresh with the same title, quantity, and price.

Actual Result: To be filled after execution.

Status: To be filled after execution.

Priority: Medium


---
Reference note:
The test case structure is adapted from common software testing documentation practices, including ISTQB test case concepts and IEEE 829-style software test documentation. I simplified the format to fit this assignment by using Test Case ID, Test Title, Objective, Preconditions, Test Data, Steps, Expected Result, Actual Result, Status, and Priority.