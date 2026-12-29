# Ruta5-Auto

Aplicación Android unificada con soporte **Android Auto (Modo POI)** y la aplicación web completa **16.14** en el teléfono.

## Correcciones incluidas en v4 (Detección en selector de Android Auto)
- Se incorporaron los iconos nativos `mipmap-*` (`ic_launcher`, `ic_launcher_round`) y se declararon en `AndroidManifest.xml`.
- Se configuró `android:permission="androidx.car.app.ACCESS_SURFACE"` en `Ruta5CarAppService` y se agregó `androidx.car.app.NAVIGATION_TEMPLATES` / `androidx.car.app.MAP_TEMPLATES` para compatibilidad con hosts de Android Auto.
- Se declaró el `<meta-data android:name="com.google.android.gms.car.application" ... />` y `androidx.car.app.minCarApiLevel` (`1`).
- Se mantuvo `WebViewAssetLoader` bajo `https://appassets.androidplatform.net/assets/www/index.html` y el versionado automático a GitHub Releases.
