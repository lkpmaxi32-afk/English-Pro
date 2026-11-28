# 🏗️ Compilar APK - English Pro

## 🔧 Requisitos Previos

✅ **Java Development Kit (JDK)**
- Versión: 17 o superior
- Verificar: `java -version`

✅ **Android SDK**
- API Level: 24-34
- Build Tools: 34.0.0

✅ **Gradle**
- Se incluye Gradle Wrapper (gradlew)
- No necesitas instalar Gradle por separado

---

## 🖥️ Opción 1: Compilar desde Terminal/CMD

### En Windows:
```bash
cd c:\Users\lkpma\Desktop\app ingles
gradlew.bat assembleDebug
```

### En Mac/Linux:
```bash
cd ~/Desktop/app ingles
chmod +x gradlew
./gradlew assembleDebug
```

### Resultado:
```
✅ BUILD SUCCESSFUL
📱 APK generado en: app/build/outputs/apk/debug/app-debug.apk
```

---

## 🎯 Opciones de Compilación

### Debug APK (Desarrollo)
```bash
./gradlew assembleDebug
```
- Rápido
- No minificado
- Ideal para testing
- Archivo: `app-debug.apk`

### Release APK (Producción)
```bash
./gradlew assembleRelease
```
- Lento
- Minificado (ProGuard)
- Optimizado
- Archivo: `app-release.apk`
- ⚠️ Requiere keystore configurado

### Build Completo con Tests
```bash
./gradlew build
```
- Incluye compilación + tests
- Más lento
- Recomendado pre-release

### Clean Build
```bash
./gradlew clean assembleDebug
```
- Limpia anteriores builds
- Genera from scratch
- Útil si hay errores raros

---

## 🚀 Compilar desde Android Studio

### 1. Abrir Proyecto
- File → Open
- Selecciona: `c:\Users\lkpma\Desktop\app ingles`
- Espera a que sincronice Gradle (1-2 min)

### 2. Compilar
**Opción A - Build Menu:**
- Build → Build Bundle(s) / APK(s) → Build APK(s)

**Opción B - Run:**
- Run → Run 'app'
- Selecciona emulador o dispositivo

### 3. Ubicación del APK
Android Studio genera en:
```
app/build/outputs/apk/debug/app-debug.apk
```

---

## 🔄 GitHub Actions (Compilación Automática)

### ¿Qué hace?
Cada vez que haces push a `main` o `develop`:
1. GitHub Actions se activa automáticamente
2. Configura JDK 17
3. Ejecuta `./gradlew assembleDebug`
4. Genera el APK
5. Lo sube como artifact (disponible 30 días)

### Ver Status del Build
1. Ve a: https://github.com/tu-usuario/english-pro
2. Haz clic en: **Actions**
3. Selecciona el workflow más reciente
4. Verifica el status (✅ o ❌)

### Descargar APK de GitHub Actions
1. Actions → Build Debug APK → Run más reciente
2. Scroll down → Artifacts
3. Descargar: **app-debug**

---

## 📊 Qué Genera

### Ubicación de Outputs
```
app/build/outputs/
├── apk/
│   ├── debug/
│   │   ├── app-debug.apk ..................... APK compilado
│   │   └── output-metadata.json
│   └── release/
│       └── app-release.apk
├── bundle/
│   └── release/ ............................ Para Google Play
└── logs/
    └── manifest-merger-report.txt
```

### Tamaño Aproximado
- **Debug APK**: 50-80 MB
- **Release APK**: 20-40 MB

---

## ⚡ Problemas Comunes

### ❌ Error: "Gradle sync failed"
```
Solución:
1. File → Sync Now
2. Si persiste: Build → Clean Project
3. Luego: Build → Rebuild Project
```

### ❌ Error: "JAVA_HOME not set"
```
Windows:
1. Abre CMD como administrador
2. setx JAVA_HOME "C:\Program Files\Java\jdk-17"
3. Reinicia Android Studio

Mac/Linux:
export JAVA_HOME=/usr/libexec/java_home -v 17
```

### ❌ Error: "Task 'assembleDebug' not found"
```
Solución:
./gradlew clean
./gradlew build
```

### ❌ Error: "Insufficient permissions"
```
Mac/Linux:
chmod +x gradlew
./gradlew assembleDebug
```

### ❌ Error: "SDK not found"
```
Solución:
1. Android Studio → Tools → SDK Manager
2. Instala: Android 13, 14 (API 33, 34)
3. Instala Build Tools (34.0.0)
4. Reinicia Android Studio
```

---

## 🎯 Verificar APK Generado

### Después de compilar:
```bash
# Windows
dir app\build\outputs\apk\debug\

# Mac/Linux
ls -lh app/build/outputs/apk/debug/
```

### Instalar en Dispositivo
```bash
# Dispositivo conectado
adb install app/build/outputs/apk/debug/app-debug.apk

# Emulador
./gradlew installDebug
```

### Ver Logs
```bash
adb logcat | grep EnglishPro
```

---

## 📈 Tiempo de Compilación

**Primera vez:** 3-5 minutos
- Descarga dependencias
- Configura gradle daemon

**Compilaciones siguientes:** 30-60 segundos
- Reutiliza caché
- Gradle daemon activo

**Con `-Dorg.gradle.parallel=true`:** Más rápido (~30 seg)

---

## 🔐 Generando Release Build Firmado

### Crear Keystore (Una sola vez)
```bash
keytool -genkey -v -keystore english-pro.keystore \
  -keyalg RSA -keysize 2048 -validity 10000 \
  -alias english-pro
```

### Compilar Release Firmado
```bash
./gradlew assembleRelease \
  -Pandroid.injected.signing.store.file=english-pro.keystore \
  -Pandroid.injected.signing.store.password=PASSWORD \
  -Pandroid.injected.signing.key.alias=english-pro \
  -Pandroid.injected.signing.key.password=PASSWORD
```

---

## 🚀 Próximos Pasos Después de Compilar

### 1. Instalar APK
```bash
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

### 2. Ejecutar App
```bash
adb shell am start -n com.englishpro.app/.MainActivity
```

### 3. Ver Logs
```bash
adb logcat -s EnglishPro
```

### 4. Debuggear
```bash
adb shell am start -D -n com.englishpro.app/.MainActivity
```

---

## 📝 Tips & Trucos

### Compilación más rápida
```gradle
// En gradle.properties
org.gradle.parallel=true
org.gradle.caching=true
org.gradle.jvmargs=-Xmx4096m
```

### Usar Gradle Daemon
```bash
./gradlew --daemon assembleDebug
```

### Ver Progreso Detallado
```bash
./gradlew assembleDebug --info
```

### Compilar sin conexión
```bash
./gradlew assembleDebug --offline
```

---

## ✅ Checklist Final

Antes de considerar el build exitoso:

- [x] APK archivo existe
- [x] Tamaño > 0 MB
- [x] Sin warnings críticos
- [x] Build SUCCESSFUL en logs
- [x] Se puede instalar en dispositivo
- [x] App inicia sin crashes

---

## 🎓 Referencia Rápida

```bash
# Compilar debug
./gradlew assembleDebug

# Compilar release
./gradlew assembleRelease

# Instalar en dispositivo
./gradlew installDebug

# Tests
./gradlew test

# Limpiar
./gradlew clean

# Build completo
./gradlew build

# Ver tareas disponibles
./gradlew tasks
```

---

## 📞 Soporte

Si tienes problemas:

1. Revisa: **INSTALACION.md**
2. Consulta: **ARQUITECTURA.md**
3. Lee: **build.gradle.kts** (configuración)
4. Ve: `.github/workflows/build-apk.yml` (CI/CD)

---

**¡Tu APK está listo para instalar y distribuir! 🎉**
