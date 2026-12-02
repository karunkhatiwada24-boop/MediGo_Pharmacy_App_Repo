# QA Testing Checklist

Use this checklist to verify core user journeys before merging changes to `main`.

## Authentication
- [ ] Blank email or password displays validation error on login.
- [ ] Valid login navigates to `home` and clears the auth back stack.
- [ ] Registration creates a user session and navigates to `home`.
- [ ] Forgot password handles empty email validation and reset requests.
- [ ] Logout clears `currentUser` and returns to `login`.

## Catalog & Search
- [ ] Search query filters medicines by name, generic name, and category.
- [ ] Selecting `"All"` or a specific category chip updates `filteredMedicines`.
- [ ] Tapping a medicine card opens `ProductDetailScreen` with accurate details.

## Cart & Checkout
- [ ] Adding the same medicine increments its `CartItem` quantity.
- [ ] Bottom navigation Cart badge reflects `cartItems.sumOf { it.quantity }`.
- [ ] Updating quantity to `0` removes the item from the cart.
- [ ] Checkout rejects empty delivery addresses and creates `ORD-...` orders on valid submission.
