# Stage 02 — API & Product Discovery

- DummyJSON catalog fetched in pages of 30 and replaced transactionally in Room.
- Discovery uses Hilt ViewModel, StateFlow and action-driven Compose screens.
- Local pagination displays 20 products at a time; filters and sorting operate on cached data.
- Favorites remain temporary per ViewModel; image availability offline is not guaranteed.
- Stage 06 retains font and onboarding polish.
- Part 02 smoke checks: 13/13 reported successful after Hilt integration fix.
- Part 03 build and runtime verification pending.
