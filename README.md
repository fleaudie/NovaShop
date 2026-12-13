<div align="center">
  <img src="docs/branding/novashop-mark.svg" width="88" alt="NovaShop logo" />
  <h1>NovaShop</h1>
  <p><strong>Discover your style.</strong> A modern lifestyle shopping experience for Android.</p>
  <img src="https://img.shields.io/badge/Kotlin-2.2.10-7F52FF" alt="Kotlin" />
  <img src="https://img.shields.io/badge/Jetpack-Compose-4285F4" alt="Compose" />
  <img src="https://img.shields.io/badge/Android-API%2026%2B-3DDC84" alt="Android API 26+" />
  <img src="https://img.shields.io/badge/Version-1.0.0-93452F" alt="Version" />
</div>

![NovaShop discovery experience](docs/branding/hero.jpg)

NovaShop is a native Android portfolio project combining editorial product discovery, a cohesive design system and a complete **demo** shopping journey. It uses live catalog data from DummyJSON and local persistence for shopping and account experiences.

## Key features

- Browse categories, search, filter, sort and progressively display products from a cached catalog.
- Explore product details, reviews, related items, recently viewed products and a zoomable gallery.
- Save favorites and manage a persistent shopping bag with quantity and stock safeguards.
- Review delivery options, apply `NOVA10` and place simulated orders with duplicate-submission protection.
- View local order history, cancel demo orders and buy again with current catalog validation.
- Manage a local profile, saved addresses and persistent System, Light or Dark appearance.

![Shopping journey](docs/branding/shopping-journey.jpg)

## Design system & experience

Modern Lifestyle styling combines warm terracotta, ivory and espresso tones with Manrope and Inter typography, reusable Compose components and Material 3. Navigation fades, image crossfade, skeleton loading, haptic feedback, accessible labels and improved touch targets support the experience.

![Light and dark appearance](docs/branding/themes.jpg)

<details>
<summary>More application screenshots</summary>

<p align="center">
  <img src="docs/screenshots/02-onboarding.png" width="22%" alt="onboarding" />
  <img src="docs/screenshots/02-search.png" width="22%" alt="search" />
  <img src="docs/screenshots/02-catalog.png" width="22%" alt="catalog" />
  <img src="docs/screenshots/02-gallery.png" width="22%" alt="gallery" />
</p>

<p align="center">
  <img src="docs/screenshots/02-saved.png" width="22%" alt="saved" />
  <img src="docs/screenshots/02-myorders.png" width="22%" alt="myorders" />
  <img src="docs/screenshots/02-orderdetails.png" width="22%" alt="orderdetails" />
  <img src="docs/screenshots/02-profile.png" width="22%" alt="profile" />
</p>

<p align="center">
  <img src="docs/screenshots/02-addresses.png" width="22%" alt="addresses" />
  <img src="docs/screenshots/02-settings.png" width="22%" alt="settings" />
  <img src="docs/screenshots/02-dark-bag.png" width="22%" alt="dark-bag" />
</p>

</details>

## Tech stack

| Area | Technologies |
| --- | --- |
| UI | Kotlin, Jetpack Compose, Material 3, Navigation Compose |
| State | MVVM, unidirectional data flow, StateFlow, coroutines |
| Networking | Retrofit, OkHttp, Kotlinx Serialization |
| Persistence | Room, Preferences DataStore |
| Dependency injection | Hilt |
| Images | Coil |
| Build | Gradle Kotlin DSL, Version Catalog |

## Architecture & data flow

Feature-based Clean Architecture principles organize a single Android app module. Compose screens render state and dispatch actions; ViewModels coordinate repositories through domain contracts. Hilt wires implementations and infrastructure.

```mermaid
flowchart TD
    UI[Compose screens] -->|Actions| VM[ViewModels]
    VM -->|StateFlow UI state| UI
    VM --> R[Domain repository contracts]
    R --> I[Data repository implementations]
    I --> DB[(Room)]
    I --> API[Retrofit / DummyJSON]
    API --> I
    DB --> I
    VM --> P[Preferences DataStore via repositories]
```

```text
app/src/main/java/com/fleaudie/novashop/
  core/       Design system and navigation
  feature/    Discovery, product, saved, bag, checkout,
              orders, account, settings and onboarding
  domain/     Models and repository contracts
  data/       Local, remote and repository implementations
  di/         Dependency injection
  ui/theme/   Theme and typography
```

### API & offline strategy

The catalog uses [DummyJSON](https://dummyjson.com/) over HTTPS. Remote products are fetched in pages and cached transactionally in Room; local filtering, sorting and progressive display operate on cached products. Room v7 persists favorites, bag, orders, profile and addresses, with migrations from versions 1 through 7. DataStore stores onboarding and appearance preferences. Coil caches images on a best-effort basis. Order submission and Buy Again require online price and stock validation.

## Testing & quality assurance

Development records document 320 successful manual smoke checks through Stage 06, plus 17 branding checks, 27 release and visual showcase checks, 8 release runtime fix checks and 12 portfolio checks, as reported by the developer. Debug build, unit test and lint checks were reported successful during development. Manual checks are not automated test coverage. See [development notes](docs/stage-06.md) and [release readiness](docs/stage-07-package-01.md).

## Getting started

Clone the repository, open it in a compatible Android Studio installation and install Android SDK 37. The minimum supported Android version is API 26.

```powershell
git clone https://github.com/fleaudie/NovaShop.git
cd NovaShop
.\gradlew.bat assembleDebug test lint
```

Run the app on an emulator or Android device. Internet access is needed for initial catalog loading. Release signing uses a local, ignored `keystore.properties` file; never commit signing credentials.

### APK download

Visit the [GitHub Releases page](https://github.com/fleaudie/NovaShop/releases) for published builds when available. Verify the APK against the published SHA-256 checksum before installation. Android may require permission to install from your chosen source.

## Demo limitations & technical debt

NovaShop does not implement real authentication, payments, remote order processing, fulfillment or live inventory reservation. Profiles and orders are local demo records; do not enter sensitive personal information. Android system backup is enabled and may include local demo data. Offline images depend on cache availability, and checkout drafts may be lost on process termination.

Remaining work: automated Room migration and checkout price/stock scenario tests, guaranteed offline images, quantitative performance benchmarks, comprehensive accessibility auditing and R8 release compatibility. Release shrinking and optimization are disabled after a runtime compatibility issue; no measured performance or APK size claims are made.

## Third-party resources & licenses

- Catalog data and product imagery: [DummyJSON](https://dummyjson.com/); third-party product names and imagery remain subject to their respective rights.
- Manrope and Inter: bundled SIL Open Font License notices in [assets/licenses](app/src/main/assets/licenses).
- AndroidX, Kotlin, Hilt, Retrofit, OkHttp, Coil and other dependencies: see the [version catalog](gradle/libs.versions.toml) and [app dependencies](app/build.gradle.kts). Their respective licenses apply.
- A project-wide open-source license has not yet been selected. See [third-party resource review](docs/third-party-resources.md).

## Author

**Fleaudie** — [GitHub](https://github.com/fleaudie)
