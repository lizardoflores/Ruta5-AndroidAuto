# Ruta5-Auto

Aplicación nativa Android con soporte **Android Auto (Modo POI)** mediante `androidx.car.app:app:1.4.0` (`PlaceListMapTemplate`).

## Estructura
- `app/src/main/assets/pois.json`: Base de datos local de paradas en modo offline.
- `app/src/main/java/com/lizardo/ruta5auto/auto/`: Servicio (`Ruta5CarAppService`), sesión (`Ruta5Session`) y pantalla POI (`Ruta5PoiScreen`).
- `.github/workflows/build-apk.yml`: Compilación automática del APK de depuración con GitHub Actions.

## Uso en Android Auto
1. Sube este contenido a un repositorio en GitHub.
2. En la pestaña **Actions**, descarga el artefacto `Ruta5-Auto-debug-apk` e instala `app-debug.apk` en el teléfono.
3. En el teléfono: **Ajustes > Android Auto > Versión** (tocar 10 veces) > menú de tres puntos > **Ajustes de desarrollador > Fuentes desconocidas** (activar).
4. Conecta el teléfono al vehículo y abre **Ruta5 Auto**.
