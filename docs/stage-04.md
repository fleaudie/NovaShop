# Stage 04 — Cart & Checkout

## Delivered
- Persistent Room shopping bag, quantity and stock controls, removal, navigation badge and pricing summary.
- Two-step checkout with address validation, delivery and demo payment selection, NOVA10 promotion and order review.
- Checkout draft retained during in-app navigation; reset after successful order creation.
- Order creation with API price and stock validation, duplicate submission protection, transactional local order persistence and bag clearing.
- Order confirmation and continue-shopping navigation.
- Room migrations 3 to 4 and 4 to 5; previous migration chain retained.

## Verification
User-reported debug builds and manual smoke checks:
- Shopping Bag: 16/16.
- Checkout Experience: 17/17.
- Checkout State Retention Fix: 6/6.
- Order Creation & Checkout Polish: 15/15.
- Stage total: 54/54; cumulative: 151/151.

Final aggregate build, unit tests and lint: passed.

## Demo rules and limitations
- USD pricing; NOVA10 applies 10% after product discounts.
- Standard delivery costs $4.99, free at $75 after discounts; express costs $9.99.
- Demo card and pay on delivery are simulations; no real card data or payment processing.
- Orders are local records; DummyJSON is not an order backend and remote stock is not decremented.
- Order submission requires internet access for current price and stock validation. Offline bag and checkout remain available.
- Checkout draft is in-memory and may be lost when the app process terminates.
- Price/stock change scenarios and migration-specific automated coverage remain follow-up verification items.

## Known limitations and follow-up
- Guaranteed offline product images, gallery pinch-to-zoom and saved price freshness remain open.
- Related products are category-based, not personalized.
- Manrope, Inter, onboarding and remaining design system polish are deferred to Stage 06.

## Next stage
Stage 05 — Orders, Profile & Settings: order history, order details, local profile, saved addresses, default address and checkout autofill, and settings. No real authentication backend is required for the local demo profile.

