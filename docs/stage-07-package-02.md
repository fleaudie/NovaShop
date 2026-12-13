# Signed Release & Visual Showcase

Local signing uses ignored root keystore.properties with storeFile, storePassword, keyAlias and keyPassword. Without this file release builds remain unsigned. Verify the signed APK with apksigner before publishing. Never commit credentials or keystores. Capture actual device screenshots with scripts/capture-screenshot.ps1 using fictional demo data. Existing scoped optimization is unchanged.
