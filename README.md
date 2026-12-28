# Ruta5-Auto

Aplicación Android unificada que integra:
1. **En el teléfono:** La aplicación completa de Ruta 5 (versión `16.14`) servida mediante `WebViewAssetLoader` bajo origen seguro `https://appassets.androidplatform.net/assets/www/index.html` (soporta `fetch()`, `IndexedDB`, `localStorage`, Service Worker y evita bloqueos de CORS/`file://`).
2. **En el vehículo (Android Auto):** Soporte nativo mediante `androidx.car.app:app:1.4.0` (`PlaceListMapTemplate` en Modo POI).

## Puente de sincronización Web -> Android Auto
`MainActivity.kt` expone `window.Ruta5AutoBridge.savePoisJson(json)`. Al invocarse desde la app web, guarda las paradas en `filesDir/auto_pois.json`, archivo priorizado por `PoiRepository.kt` sobre el respaldo offline `assets/pois.json`.

## Versionado automático y GitHub Releases
- Cada *push* a `main` incrementa automáticamente `versionCode` (`github.run_number`), `versionName` (`1.0.<run_number>`) y el nombre del APK en **Releases**.
- Asegúrate de habilitar **Settings > Actions > General > Workflow permissions > Read and write permissions**.
