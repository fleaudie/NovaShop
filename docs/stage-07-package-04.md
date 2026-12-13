# Stage 07 — Final Release & Project Closure

Release candidate: 1.0.0 (version code 1), application ID `com.fleaudie.novashop`, min SDK 26, target/compile SDK 37. Room schema remains v7.

Developer-reported checks before final closure: 320 through Stage 06, 17 branding, 27 release/showcase, 8 runtime fix and 12 portfolio checks (384 total). These are manual/checklist results, not automated test coverage. Final local build, signature verification, runtime checks and publication remain to be performed.

## Technical debt
- Git line endings: `.gitattributes` added and normalization check reported successful.
- R8: scoped optimization caused an observed release startup IllegalAccessError; disabling optimization resolved the reported crash. Keep optimization, minification and resource shrinking disabled for this release. Investigate separately.
- Guaranteed offline images, automated migration tests, targeted checkout price/stock tests, quantitative benchmarks and comprehensive accessibility audit remain open.
- Android system backup is enabled; use demo data only.
- Third-party dependency license/notice and product imagery redistribution review remains a publication gate; see third-party-resources.md.

## Release gates
Final debug build, unit tests, lint, signed release build, signature and checksum verification, release device smoke checks, source and asset review, clean Git tree, v1.0.0 tag and published release with APK/checksum. Do not include signing credentials in any archive.
