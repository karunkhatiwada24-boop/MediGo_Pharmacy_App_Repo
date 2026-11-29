# Data Models

All domain models live under `com.example.medigo_project.data.model`.

## `Medicine`
Represents a pharmacy product in the catalog.

| Field | Type | Default | Description |
| --- | --- | --- | --- |
| `id` | `String` | `""` | Unique medicine identifier |
| `name` | `String` | `""` | Display product name |
| `genericName` | `String` | `""` | Active/generic ingredient name |
| `category` | `String` | `""` | Category label (e.g., `Pain Relief`) |
| `price` | `Double` | `0.0` | Base unit price |
| `discountPrice` | `Double?` | `null` | Optional discounted price |
| `imageUrl` | `String` | `""` | Product image URL |
| `description` | `String` | `""` | Product overview |
| `dosage` | `String` | `""` | Recommended usage instructions |
| `manufacturer` | `String` | `""` | Manufacturer name |
| `isPrescriptionRequired` | `Boolean` | `false` | Whether a prescription is required |
| `stock` | `Int` | `50` | Available inventory count |
| `rating` | `Double` | `4.5` | Product rating |

## `Category`
Represents a medicine filter category.

| Field | Type | Default |
| --- | --- | --- |
| `id` | `String` | `""` |
| `name` | `String` | `""` |
| `iconName` | `String` | `""` |

## `CartItem`
Links a `Medicine` to a selected quantity.

- `medicine: Medicine`
- `quantity: Int` (default `1`)
- `totalPrice: Double` — computed property: `(medicine.discountPrice ?: medicine.price) * quantity`

## `User`
Represents an authenticated customer profile.

- `uid: String`
- `fullName: String`
- `email: String`
- `phone: String`
- `address: String`

## `Order`
Represents a placed pharmacy order.

- `orderId: String`
- `userId: String`
- `items: List<CartItem>`
- `totalAmount: Double`
- `deliveryAddress: String`
- `paymentMethod: String` (default `"Cash on Delivery"`)
- `status: String` (default `"Pending"`)
- `timestamp: Long` (default `System.currentTimeMillis()`)
