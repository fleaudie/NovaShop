# Stage 05 — Orders, Profile & Settings

## Delivered

### Orders & Order Details
- Persistent local order history sorted by creation date.
- All, Confirmed and Cancelled order filters.
- Order details with historical product and pricing snapshots.
- Delivery address, shipping method and demo payment information.
- Visual order timeline and local order cancellation.
- Buy Again with current API price and stock validation.
- Transactional reorder operations.
- Navigation from order confirmation to order details.
- Offline access to locally stored order history.

### Profile & Address Management
- Premium profile and account navigation.
- Persistent local user profile with validated personal information.
- Saved address creation, editing and deletion.
- Default delivery address management.
- Saved address selection and checkout autofill.
- Manual checkout address entry and draft retention.
- Checkout draft reset after successful order creation.
- Persistent profile and address information across app restarts.

### Settings & Account Experience
- Premium settings screen.
- System, Light and Dark appearance modes.
- Persistent appearance preference using Preferences DataStore.
- Application-wide theme synchronization.
- Theme-aware system bars.
- About NovaShop with dynamic application version.
- Privacy and local demo account information.
- Consistent account navigation.

## Architecture
- Feature-based Clean Architecture.
- MVVM, UDF, StateFlow and Repository Pattern.
- Room for persistent profile, address and order data.
- Preferences DataStore for application appearance.
- Hilt dependency injection.
- Existing NovaShop Design System retained.

## Database
- Room Database Version 7.
- Migration 5 to 6: persistent order status.
- Migration 6 to 7: profile and saved address tables.
- Previous migration chain retained.
- Existing products, favorites, shopping bag and orders preserved.
- No destructive migration introduced.

## Verification
User-reported debug builds and manual smoke checks:
- Orders & Order Details: 18/18.
- Profile & Address Management: 25/25.
- Settings & Account Experience: 18/18.
- Stage total: 61/61.
- Cumulative total: 212/212.

Final aggregate build, unit tests and lint: passed.

## Demo rules and limitations
- User profiles and addresses are local demo records.
- No real authentication or remote account synchronization.
- No real payment processing or fulfillment backend.
- Order confirmation and cancellation are local demo operations.
- No fabricated shipment tracking or delivery events.
- Buy Again requires internet access for current price and stock validation.
- Historical order prices remain independent of current catalog prices.
- Android backup behavior follows the existing application configuration.

## Known limitations and technical debt
- Manrope and Inter font integration: Stage 06.
- Onboarding visual improvements: Stage 06.
- Remaining Design System improvements: Stage 06.
- Guaranteed offline product images.
- Product gallery pinch-to-zoom.
- Saved product price freshness.
- Additional order price and stock change scenario verification.
- Automated Room migration tests.
- Git line ending standardization and .gitattributes: Stage 07.

## Next stage
Stage 06 — UI Polish & Optimization.

Focus on typography, visual consistency, onboarding,
animations, accessibility, performance and overall
premium shopping experience.
