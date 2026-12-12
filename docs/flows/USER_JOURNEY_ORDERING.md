# Ordering User Journey

End-to-end flow for discovering and ordering medicines in MediGo:

1. **Browse (`HomeScreen`)**: Filter by search query or `CategoryChip`, or tap the `+` button on a `MedicineCard` to quick-add.
2. **Inspect (`ProductDetailScreen`)**: View generic name, rating, manufacturer, description, dosage, and `Rx` badge; select quantity and tap `"Add to Cart"`.
3. **Review (`CartScreen`)**: Adjust item quantities, review subtotal + `$2.99` delivery fee, and tap `"Proceed to Checkout"`.
4. **Checkout (`CheckoutScreen`)**: Confirm delivery address, choose payment method (`Cash on Delivery`, `Credit / Debit Card`, or `Mobile Wallet (eSewa/Khalti)`), and tap `"Confirm & Place Order"`.
5. **Track (`OrderHistoryScreen`)**: Cart clears automatically and `NavGraph` navigates to `Routes.ORDERS` (`popUpTo(Routes.HOME)`).
