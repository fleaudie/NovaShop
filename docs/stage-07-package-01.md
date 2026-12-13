# Release Readiness & Branding

Source audit: Stage 06 archive. Version 1.0.0 (code 1), namespace and application ID com.fleaudie.novashop, min SDK 26, target SDK 37. Existing scoped release optimization is retained; full shrinking is not asserted. No dependency or database changes. INTERNET is the only explicit manifest permission. HTTPS catalog endpoint; no obvious embedded credentials or debug logging found in inspected Kotlin sources. This is not a comprehensive security audit. Existing Android backup behavior is retained; local profile/order data may be included in OS backups. Use fictional demo data.

Brand: original geometric N and nova spark, terracotta and ivory. Adaptive and themed icon configuration retained; legacy density assets replaced. Splash uses matching mark. Font OFL notices already bundled. Third-party dependency notices require final review.

Git: normalize tracked text with git add --renormalize . after applying patch. Never commit signing credentials. README absent from supplied archive; prepare in portfolio package. Signing and runtime verification pending. Remaining Stage 06 technical debt remains open except line ending policy, pending local normalization.
