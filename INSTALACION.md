# 📦 Guía de Instalación - English Pro

## Requisitos Previos

✅ **Sistema Operativo**: Windows, macOS o Linux
✅ **Java**: JDK 11 o superior
✅ **Android Studio**: Última versión
✅ **Gradle**: 8.0+
✅ **SDK Android**: 
   - Min SDK: 24 (Android 7.0)
   - Target SDK: 34 (Android 14)

## Pasos de Instalación

### 1. Clonar/Descargar el Proyecto
```bash
git clone https://github.com/tu-repo/english-pro.git
cd english-pro
```

### 2. Abrir en Android Studio
- Abre Android Studio
- File → Open
- Selecciona la carpeta del proyecto
- Android Studio configurará automáticamente las dependencias

### 3. Descargar Dependencias
```bash
./gradlew build
```

O en Windows:
```bash
gradlew.bat build
```

### 4. Configurar Emulador o Dispositivo

**Opción A: Emulador**
- Abre Device Manager en Android Studio
- Crea un nuevo dispositivo virtual (Pixel 4 recomendado)
- Selecciona Android 14 (API 34)
- Inicia el emulador

**Opción B: Dispositivo Real**
- Conecta tu teléfono Android por USB
- Habilita USB Debugging:
  - Configuración → Acerca de → Versión de compilación
  - Toca 7 veces "Versión de compilación"
  - Vuelve atrás → Opciones de Desarrollador
  - Activa "Depuración por USB"

### 5. Compilar y Ejecutar
```bash
./gradlew installDebug
```

O desde Android Studio:
- Haz clic en Run → Run 'app'
- Selecciona tu emulador o dispositivo

## Estructura del Proyecto

```
english-pro/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── kotlin/
│   │   │   │   └── com/englishpro/app/
│   │   │   │       ├── MainActivity.kt
│   │   │   │       ├── ui/
│   │   │   │       │   ├── screens/
│   │   │   │       │   │   ├── HomeScreen.kt
│   │   │   │       │   │   ├── ProgramacionScreen.kt
│   │   │   │       │   │   ├── LlamadasScreen.kt
│   │   │   │       │   │   ├── DiccionarioScreen.kt
│   │   │   │       │   │   ├── BasquetScreen.kt
│   │   │   │       │   │   ├── AgentforceScreen.kt
│   │   │   │       │   │   ├── PracticaScreen.kt
│   │   │   │       │   │   └── LlamadaSimuladaScreen.kt
│   │   │   │       │   ├── theme/
│   │   │   │       │   │   └── Theme.kt
│   │   │   │       ├── services/
│   │   │   │       │   ├── SpeechRecognitionService.kt
│   │   │   │       │   └── PronunciationCheckerService.kt
│   │   │   │       ├── viewmodels/
│   │   │   │       ├── models/
│   │   │   │       └── data/
│   │   │   ├── res/
│   │   │   │   ├── values/
│   │   │   │   ├── drawable/
│   │   │   │   └── mipmap/ (iconos)
│   │   │   └── AndroidManifest.xml
│   │   └── test/
│   └── build.gradle.kts
├── gradle/
├── build.gradle.kts
├── settings.gradle.kts
└── README.md
```

## Configuración Post-Instalación

### 1. Iconografía
Coloca el icono de la app en `app/src/main/res/mipmap/`
```
ic_launcher.png (108x108)
ic_launcher_foreground.png (108x108)
ic_launcher_background.xml
```

### 2. Strings y Recursos
Edita `app/src/main/res/values/strings.xml`:
```xml
<resources>
    <string name="app_name">English Pro</string>
    <string name="subtitle">Inglés para Programadores</string>
</resources>
```

### 3. Permisos
Ya configurados en `AndroidManifest.xml`:
- RECORD_AUDIO (para micrófono)
- INTERNET (para conexión)
- ACCESS_NETWORK_STATE (para verificar red)

## Troubleshooting

### ❌ Error: "Failed to resolve dependency"
```bash
./gradlew clean
./gradlew build --refresh-dependencies
```

### ❌ Error: "Cannot find SDK"
- Abre Android Studio
- File → Settings → Appearance & Behavior → System Settings → Android SDK
- Descarga los SDKs necesarios

### ❌ El emulador no inicia
- Verifica que tu PC tenga virtualización habilitada
- Reinicia Android Studio y el emulador

### ❌ Micrófono no funciona en emulador
- El emulador de Android tiene limitaciones con audio
- Prueba con un dispositivo real o habilita audio en las opciones del emulador

## Desarrollo Local

### Hot Reload
Para cambios rápidos sin recompilar:
```bash
./gradlew installDebug
```

### Debug con Logcat
```bash
adb logcat | grep "EnglishPro"
```

### Database (Room)
Para inspeccionar la base de datos local:
```bash
adb shell
run-as com.englishpro.app
cat databases/english_pro.db
```

## Compilar APK para Distribución

### Debug APK (pruebas)
```bash
./gradlew assembleDebug
```
Archivo: `app/build/outputs/apk/debug/app-debug.apk`

### Release APK (producción)
```bash
./gradlew assembleRelease
```
Requiere keystore configurado (ver guía de signing)

## Requisitos de API

La app usa estos Google Play Services:
- Google Play Services Base
- ML Kit Speech Recognition
- TensorFlow Lite

Estos se descargarán automáticamente al compilar.

## Próximos Pasos

1. Personaliza los strings y colores en `Theme.kt`
2. Agrega tus primeras frases al módulo de Programación
3. Configura Firebase para análitica (opcional)
4. Prototipa la funcionalidad de voz

## Support

Si tienes problemas:
1. Revisa el log de Gradle: `app/build/logs/`
2. Busca el error en Stack Overflow
3. Abre un issue en el repositorio

---

**¡Listo para desarrollar! 🚀**
