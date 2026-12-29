# Ruta5-Auto

Aplicación Android unificada con la aplicación web completa **16.14** en el teléfono (`WebViewAssetLoader`) y soporte nativo **Android Auto (Modo POI)** mediante `androidx.car.app`.

## Cambios en v5
- **`app/build.gradle.kts`:** Se agregó `androidx.car.app:app-projected:1.4.0` para soporte de proyección en Android Auto.
- **`app/src/main/AndroidManifest.xml`:**
  - Se eliminó `androidx.car.app.ACCESS_SURFACE` (no corresponde a `category.POI` con `PlaceListMapTemplate`).
  - Se mantuvo `androidx.car.app.MAP_TEMPLATES`, `INTERNET`, `ACCESS_FINE_LOCATION` y `ACCESS_COARSE_LOCATION`, y se agregó `VIBRATE`.
  - Se agregó el bloque `<queries>` para `com.google.android.apps.maps`, `com.waze` y esquemas `geo` / `https`.
- **`app/src/main/assets/www/js/app.js`:** Se conectó `syncToAndroidAuto()` en `loadLocalCache()` y `saveLocalCache()` para enviar automáticamente las paradas a `window.Ruta5AutoBridge.savePoisJson(...)`.
- **`Ruta5PoiScreen.kt` y `PoiRepository.kt`:** Validación de coordenadas finitas y distintas de `(0, 0)` antes de construir marcadores en `PlaceListMapTemplate`.

## Nota de instalación para pruebas en Android Auto
Si Android Auto oculta el APK instalado desde navegador/explorador de archivos por no provenir de Google Play (`com.android.vending`):
```bash
adb uninstall com.lizardo.ruta5auto
adb install -i "com.android.vending" Ruta5-Auto-v1.0.<run_number>.apk
```
Luego borra caché de **Android Auto** y reinicia el teléfono.
