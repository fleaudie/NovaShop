# Stage 06 — Package 04: Optimization & Accessibility

- Saved and recent items observe a LEFT JOIN with the cached catalog; missing catalog rows retain the saved snapshot. No schema change. Prices are last known, not guaranteed live.
- Discovery derived lists are lazy per immutable UI state instance; list content types and category keys added. Image requests remembered per thumbnail/context.
- Search label, contextual favorite and quantity descriptions, 48 dp quantity controls, compact bag image and weighted totals.
- Existing routes already use lifecycle-aware collection. Existing order placement refreshes price/discount/stock before transaction, rejects changed bag and updates changed quotes without creating an order. No change to that logic.
- Pending: device build/lint, TalkBack, font scale and narrow-screen checks, controlled price/stock regression tests, migration tests, guaranteed offline images, measured performance profiling. No performance claims.
