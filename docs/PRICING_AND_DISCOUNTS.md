# Pricing & Discount Calculations

## Unit Pricing (`Medicine` & `CartItem`)
- Each `Medicine` defines `price: Double` and optional `discountPrice: Double?`.
- `MedicineCard` displays `discountPrice ?: price` as the active price and renders `price` with `TextDecoration.LineThrough` when `discountPrice != null`.
- `CartItem.totalPrice` computes `(medicine.discountPrice ?: medicine.price) * quantity`.

## Cart & Checkout Totals
- **Subtotal**: `cartItems.sumOf { it.totalPrice }`.
- **Delivery Fee**: `$2.99` when the cart is non-empty (`$0.00` when empty).
- **Total Payable**: `subtotal + deliveryFee` formatted to two decimal places (`Locale.US`).
