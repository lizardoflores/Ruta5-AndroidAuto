# Ruta5-Auto

Aplicación Android unificada que integra:
1. **En el teléfono:** La aplicación completa de Ruta 5 (versión `16.14` cargada en `WebView` desde `app/src/main/assets/www/`).
2. **En el vehículo (Android Auto):** Soporte nativo mediante `androidx.car.app:app:1.4.0` (`PlaceListMapTemplate` en Modo POI).

## Puente de sincronización Web -> Android Auto
`MainActivity.kt` expone `window.Ruta5AutoBridge.savePoisJson(json)`. Al invocarse desde la app web, guarda las paradas en `filesDir/auto_pois.json`, archivo priorizado por `PoiRepository.kt` sobre el respaldo offline `assets/pois.json`.

## Publicación automática en GitHub Releases
1. En el repositorio de GitHub: **Settings > Actions > General > Workflow permissions > Read and write permissions**.
2. Cada *push* a `main` compila el APK, incrementa la versión (`1.0.<run_number>`) y lo publica en **Releases**.
3. Opcional: agregar el secret `GOOGLE_SERVICES_JSON_BASE64` en **Settings > Secrets and variables > Actions**.

## Activar en Android Auto (APK fuera de Play Store)
1. En el teléfono: **Ajustes > Android Auto > Versión** (tocar 10 veces).
2. Menú de tres puntos > **Ajustes de desarrollador > Fuentes desconocidas** (activar).
