# SecureToken

App Android (Kotlin) que demuestra el ingreso seguro de un token, su almacenamiento cifrado con `EncryptedSharedPreferences` (Jetpack Security), y su uso en una llamada de red autenticada usando Retrofit + Coroutines.

## Compilar el APK desde el móvil (sin PC)

Cada vez que hagas `push` a `main`, GitHub Actions compila el APK automáticamente.

1. Ve a la pestaña **Actions** del repo.
2. Espera a que termine el job **"Build APK"** (~5 minutos la primera vez).
3. Abre el job → baja a **Artifacts** → descarga **`SecureToken-debug-apk`**.
4. Descomprime el ZIP, instala el APK en tu Android (activa "Instalar de fuentes desconocidas" si te lo pide).

También puedes lanzarlo manualmente: **Actions → Build APK → Run workflow**.

## Estructura

```
app/
  src/main/
    java/com/example/securetoken/
      data/SecureTokenStorage.kt      ← EncryptedSharedPreferences wrapper
      network/ApiClient.kt            ← Retrofit + OkHttp
      ui/MainActivity.kt
      ui/TokenManagementActivity.kt   ← guardar / limpiar token
      ui/SecureActionActivity.kt      ← llamada autenticada
      ui/SecureActionViewModel.kt     ← Coroutines + LiveData
    res/layout/                       ← XML layouts
    AndroidManifest.xml
  build.gradle.kts
build.gradle.kts
settings.gradle.kts
.github/workflows/build-apk.yml       ← CI que compila el APK
```

## Funcionalidad

- **Configurar Token:** abre la pantalla de gestión, ingresas el token (campo `textPassword`), se cifra con AES-256-GCM y se guarda con `EncryptedSharedPreferences`. Botón "Limpiar Token" para eliminarlo.
- **Ejecutar Acción Segura:** descifra el token, lo envía como `Authorization: Bearer <token>` en una llamada GET a `https://httpbin.org/headers` y muestra la respuesta JSON.

## Requisitos del dispositivo

- Android 6.0+ (API 23)
- Internet
