# Input & Business Validation Rules

## Authentication (`AuthRepository`)
- **`login`**: Rejects blank `email` or `pass` (`"Email and password cannot be empty."`).
- **`register`**: Rejects blank `fullName`, `email`, or `pass` (`"Please fill in all required fields."`).
- **`resetPassword`**: Rejects blank `email` (`"Please enter your email address."`).

## Orders (`OrderRepository`)
- **`placeOrder`**:
  - Rejects empty `items` (`"Cart is empty."`).
  - Rejects blank `deliveryAddress` (`"Please provide a valid delivery address."`).

## Cart (`CartRepository`)
- **`updateQuantity`**: Automatically removes the item when `newQuantity <= 0`.
