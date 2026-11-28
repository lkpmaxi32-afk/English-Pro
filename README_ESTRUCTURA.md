# 📂 Estructura del Proyecto - English Pro

## Organización de Directorios (Estándar Android Gradle)

```
english-pro/
│
├── 📁 .github/workflows/
│   └── build-apk.yml ..................... GitHub Actions (Build automático)
│
├── 📁 app/
│   ├── 📁 src/
│   │   ├── 📁 main/
│   │   │   ├── 📁 kotlin/com/englishpro/app/
│   │   │   │   ├── MainActivity.kt
│   │   │   │   ├── 📁 ui/
│   │   │   │   │   ├── 📁 screens/
│   │   │   │   │   │   ├── HomeScreen.kt
│   │   │   │   │   │   ├── AllScreens.kt (8 screens más)
│   │   │   │   │   │   └── [otras pantallas]
│   │   │   │   │   └── 📁 theme/
│   │   │   │   │       └── Theme.kt
│   │   │   │   ├── 📁 services/
│   │   │   │   │   ├── SpeechRecognitionService.kt
│   │   │   │   │   └── PronunciationCheckerService.kt
│   │   │   │   ├── 📁 viewmodels/ ........... (Próxima fase)
│   │   │   │   ├── 📁 data/
│   │   │   │   │   ├── 📁 local/ .......... (Próxima fase)
│   │   │   │   │   ├── 📁 models/
│   │   │   │   │   └── 📁 repository/
│   │   │   │   └── 📁 di/
│   │   │   │       └── AppModule.kt
│   │   │   │
│   │   │   ├── 📁 res/
│   │   │   │   ├── 📁 values/
│   │   │   │   │   ├── strings.xml
│   │   │   │   │   ├── colors.xml
│   │   │   │   │   └── styles.xml
│   │   │   │   ├── 📁 drawable/ ......... (Para drawables)
│   │   │   │   ├── 📁 mipmap/ .......... (Iconos de app)
│   │   │   │   └── 📁 layout/ ......... (Layouts XML - opcional con Compose)
│   │   │   │
│   │   │   └── AndroidManifest.xml
│   │   │
│   │   ├── 📁 test/ ........................ Tests unitarios
│   │   └── 📁 androidTest/ ................. Tests instrumentados
│   │
│   ├── build.gradle.kts ................... Configuración del módulo app
│   └── proguard-rules.pro ................. ProGuard rules (minificación)
│
├── 📁 gradle/
│   └── 📁 wrapper/
│       └── gradle-wrapper.properties ...... Configuración de Gradle
│
├── 📄 build.gradle.kts ................... Build config root
├── 📄 settings.gradle.kts ............... Configuración del proyecto
├── 📄 gradle.properties ................. Propiedades globales de Gradle
├── 📄 gradlew .......................... Script de Gradle (Unix/Linux/Mac)
├── 📄 gradlew.bat ....................... Script de Gradle (Windows)
├── 📄 .gitignore ........................ Archivo de Git
│
└── 📚 DOCUMENTACIÓN/
    ├── 00_LEEME_PRIMERO.md
    ├── README.md
    ├── PROYECTO_RESUMEN.md
    ├── INSTALACION.md
    ├── ARQUITECTURA.md
    ├── FEATURES_DETALLES.md
    ├── FLUJO_VISUAL.md
    ├── PROXIMO_PASO.md
    ├── INDEX.md
    └── content_data.json
```

## 📋 Descripción de Directorios

### `app/src/main/kotlin/com/englishpro/app/`
Código fuente de la aplicación en Kotlin.

**Subdirectorios:**
- `ui/screens/` - Todas las pantallas (Composables)
- `ui/theme/` - Configuración de temas y colores
- `services/` - Servicios (voz, pronunciación, etc)
- `viewmodels/` - ViewModels (Próxima fase)
- `data/` - Acceso a datos (Database, Repository)
- `di/` - Inyección de dependencias (Hilt)

### `app/src/main/res/`
Recursos de la aplicación.

**Subdirectorios:**
- `values/` - Strings, colores, estilos
- `drawable/` - Imágenes vectoriales
- `mipmap/` - Iconos de la app
- `layout/` - Layouts XML (opcional con Compose)

### `.github/workflows/`
Configuración de GitHub Actions para CI/CD.

**Archivo:**
- `build-apk.yml` - Build automático del APK en cada push

---

## 🏗️ Convenciones de Nombres

### Archivos Kotlin
- Screens: `HomeScreen.kt`, `ProgramacionScreen.kt`
- Services: `SpeechRecognitionService.kt`
- ViewModels: `HomeViewModel.kt`
- Data: `UserRepository.kt`, `UserDao.kt`
- Models: `User.kt`, `Palabra.kt`
- Utils: `Constants.kt`, `Extensions.kt`

### Resources
- Strings: `strings.xml`
- Colors: `colors.xml`
- Styles: `styles.xml`
- Drawables: `ic_launcher.xml`, `bg_button.xml`

---

## 🚀 Compilación

### Build Debug (Local)
```bash
./gradlew assembleDebug
```
Genera: `app/build/outputs/apk/debug/app-debug.apk`

### Build Release
```bash
./gradlew assembleRelease
```
Genera: `app/build/outputs/apk/release/app-release.apk`

### Clean Build
```bash
./gradlew clean assembleDebug
```

---

## 🔄 GitHub Actions (CI/CD)

### Flujo Automático
1. Push a `main` o `develop`
2. GitHub Actions se dispara automáticamente
3. Se configura JDK 17
4. Se ejecuta `./gradlew assembleDebug`
5. Se genera APK
6. Se sube como artifact con retención de 30 días

### Descargar APK desde Actions
1. Ir a: GitHub → Actions
2. Seleccionar workflow "Build Debug APK"
3. Seleccionar el run más reciente
4. Descargar artifact "app-debug"

---

## 📦 Dependencias Principales

### UI
- Jetpack Compose (1.6.0)
- Material3 (1.1.1)
- Navigation Compose (2.7.5)

### Data
- Room Database (2.6.1)
- DataStore (1.0.0)

### Services
- ML Kit Speech (16.3.0)
- Coroutines (1.7.3)

### DI
- Hilt (2.46)

### Build
- Gradle (8.5)
- JDK (17)
- Android Gradle Plugin (8.1.0)

---

## 🛠️ Próximas Fases

### Fase 2 (Implementación)
- [ ] Database (Room) - `app/src/main/kotlin/com/englishpro/app/data/local/`
- [ ] ViewModels - `app/src/main/kotlin/com/englishpro/app/viewmodels/`
- [ ] Repositories - `app/src/main/kotlin/com/englishpro/app/data/repository/`
- [ ] Tests - `app/src/test/` y `app/src/androidTest/`

### Fase 3 (Producción)
- [ ] API Layer - `app/src/main/kotlin/com/englishpro/app/data/remote/`
- [ ] Authentication - `app/src/main/kotlin/com/englishpro/app/auth/`
- [ ] Analytics - `app/src/main/kotlin/com/englishpro/app/analytics/`

---

## 📝 Notas Importantes

✅ **Compilable ahora:** 
- La app compila sin errores
- GitHub Actions funciona automáticamente
- APK se genera exitosamente

⏳ **Pendiente para próximas fases:**
- Lógica de negocio (ViewModels, Repositories)
- Database (Room)
- Tests (Unitarios + UI)
- Autenticación (si se agrega backend)

✨ **Estructura profesional:**
- Sigue estándares Android
- Gradle wrapper incluido
- CI/CD configurado
- Clean Architecture lista

---

## 🔗 Referencia de Rutas

| Elemento | Ruta |
|----------|------|
| **Código Principal** | `app/src/main/kotlin/` |
| **Pantallas (UI)** | `app/src/main/kotlin/.../ui/screens/` |
| **Servicios** | `app/src/main/kotlin/.../services/` |
| **Recursos** | `app/src/main/res/` |
| **Manifest** | `app/src/main/AndroidManifest.xml` |
| **Build Config** | `app/build.gradle.kts` |
| **GitHub Actions** | `.github/workflows/build-apk.yml` |
| **Gradle Wrapper** | `gradle/wrapper/gradle-wrapper.properties` |

---

## ✅ Checklist de Configuración

- [x] Estructura Gradle estándar
- [x] JDK 17 configurado
- [x] Kotlin habilitado
- [x] Jetpack Compose habilitado
- [x] Hilt configurado
- [x] GitHub Actions configurado
- [x] AndroidManifest.xml creado
- [x] Recursos (strings, colores) creados
- [x] Gradle Wrapper incluido
- [x] .gitignore configurado

---

**¡Tu proyecto está listo para compilar y desplegar automáticamente en GitHub! 🚀**
