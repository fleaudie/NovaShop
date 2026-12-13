# NovaShop — Career kit

## CV (English)
**NovaShop | Native Android E-commerce Demo** — Kotlin, Jetpack Compose, Hilt, Room, Retrofit. Built a premium lifestyle shopping experience with live catalog integration, offline catalog caching, persistent favorites and cart, transactional local demo checkout, and a reusable light/dark design system.

## CV (Türkçe)
**NovaShop | Native Android E-ticaret Demo Uygulaması** — Kotlin, Jetpack Compose, Hilt, Room ve Retrofit ile gerçek katalog API entegrasyonu, çevrimdışı katalog önbelleği, kalıcı favori ve sepet yönetimi, işlemsel yerel demo sipariş akışı ve yeniden kullanılabilir açık/koyu tasarım sistemi geliştirdim.

## ATS bullets
- Implemented feature-based MVVM and unidirectional state flow using Kotlin coroutines, StateFlow and Jetpack Compose.
- Integrated DummyJSON using Retrofit, OkHttp and Kotlinx Serialization; persisted catalog and shopping data with Room and preferences with DataStore.
- Implemented local transactional order creation, price/stock validation and duplicate-submission safeguards.
- Designed reusable Material 3 components, responsive layouts, light/dark themes, gallery gestures and accessibility improvements.

## GitHub description
Modern native Android shopping demo with Jetpack Compose, live catalog API, offline caching, local checkout and a premium light/dark design system.

## Topics
android, kotlin, jetpack-compose, material3, mvvm, clean-architecture, room, retrofit, hilt, coroutines, ecommerce, android-portfolio

## LinkedIn Projects
NovaShop is a native Android portfolio project focused on the intersection of UI/UX and engineering. It combines a live DummyJSON catalog, Room-backed persistence, local demo checkout and a custom Modern Lifestyle design system. Built with Kotlin, Compose, Hilt and Retrofit. https://github.com/fleaudie/NovaShop

## LinkedIn post (publish after release)
I'm excited to share NovaShop, my latest native Android portfolio project. While Finora focused on engineering practices and financial workflows, NovaShop explores how thoughtful visual design and modern Android architecture can work together.

I built a live product discovery experience, persistent shopping bag and favorites, simulated checkout and order history, and a cohesive light/dark design system using Kotlin, Jetpack Compose, Hilt, Room and Retrofit.

NovaShop is a demo, not a real commerce or payment platform. The source code and release information are available on GitHub: https://github.com/fleaudie/NovaShop

#AndroidDevelopment #Kotlin #JetpackCompose #MobileDevelopment

## Portfolio website
NovaShop — Discover your style. A native Android shopping demo that pairs editorial product discovery with a complete local shopping journey. The project showcases API integration, persistent state, reusable UI components and interaction design through a warm, modern visual identity.

## Interview pitch (45 seconds)
NovaShop is my Android project focused on visual quality and end-to-end shopping UX. I used Compose and a feature-based MVVM architecture with StateFlow, Hilt, Retrofit and Room. The catalog comes from DummyJSON, while favorites, cart and orders persist locally. Checkout validates current prices and stock before creating a local order transaction. I also built a reusable design system, light/dark themes and zoomable galleries. Unlike Finora, which emphasizes engineering process, NovaShop emphasizes the connection between UI design and reliable application state. It is explicitly a demo, with no real payments or fulfillment.

## Technical interview questions
1. **Why Room?** Structured local persistence, observable data and transactional updates; it supports offline catalog browsing and durable shopping state.
2. **Why StateFlow and UDF?** ViewModels expose observable state; screens render it and dispatch actions, reducing competing sources of UI state.
3. **How does pagination work?** Remote catalog pages are fetched and cached; local display progressively reveals cached products. It is not a Paging 3 implementation.
4. **How do you prevent duplicate orders?** Submission protection and transactional local persistence reduce duplicate actions and keep order creation and bag clearing consistent. There is no server-side idempotency guarantee.
5. **How do you handle stale prices?** Checkout and Buy Again validate current catalog price and stock online; historical order snapshots remain independent of current catalog values.
6. **What works offline?** Cached catalog and local shopping/account records; images depend on Coil cache. Final order submission requires connectivity.
7. **Why Hilt?** It centralizes dependency wiring and separates repository contracts from infrastructure implementations.
8. **How is theme persisted?** Preferences DataStore stores appearance choices and Compose applies the selected theme.
9. **What happened in release testing?** Scoped optimization produced an IllegalAccessError during coroutine initialization. Disabling optimization restored startup in manual testing; the exact optimizer defect remains unisolated.
10. **What would you improve next?** Migration tests, checkout edge-case tests, offline image guarantees, performance benchmarks, accessibility audit and safe R8 configuration.
