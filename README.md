# English Pro - Inglés para Programadores

Una app Android gamificada diseñada para que Maxi (y otros QA Testers y programadores) aprendan inglés 100% orientado a programación, testing y Agentforce.

## 🎯 Objetivo

Preparar profesionales de testing y desarrollo para:
- Defenderse en entrevistas en inglés
- Participar en reuniones de trabajo
- Escribir mails y mensajes en inglés
- Mejorar pronunciación y fluidez

## 👤 Usuario Target

**Maxi** - QA Tester de Mendoza, Argentina
- Estudia Testing y Agentforce (plataforma de Salesforce)
- Busca trabajar para el extranjero cuando tenga su certificado
- Practica 10-15 minutos en el colectivo cada día
- Necesita inglés técnico, no general

## 📱 Características Principales

### Pantalla Principal
- **Niveles**: A1, A2, B1, B2 con progreso visual
- **Gamificación**: Puntos, rachas diarias (🔥), y estadísticas
- **Acceso rápido a módulos**

### 5 Módulos de Aprendizaje

#### 1️⃣ **Programación**
Vocabulario y frases de programación y testing
- "Hi, I'm Maxi, I'm a QA Tester"
- "I found a bug in the login page"
- Daily Meeting: qué hice ayer, qué hago hoy, si estoy bloqueado
- Mails y Slack profesionales
- Vocabulario Testing/QA, Salesforce, Agentforce

#### 2️⃣ **Simulador de Llamadas de Trabajo**
Practica con personajes virtuales (Team Leads, Reclutadores, Managers)
- Notificación: "Tenés una Daily Meeting"
- El bot habla en inglés, el usuario responde hablando
- Si se equivoca, la llamada se pausa → muestra la frase correcta → repite
- Reporte final: pronunciación, vocabulario, fluidez, áreas a mejorar
- Corrección de pronunciación en tiempo real (rojo=mal, verde=bien)

#### 3️⃣ **Mi Diccionario / Glosario**
Palabras personalizadas
- El usuario escribe una palabra que no entiende
- App muestra: significado, pronunciación, ejemplo en programación
- Se guarda para repasar
- Botón para practicar

#### 4️⃣ **Recreo - Básquet** 🏀
Sección de descanso y diversión
- Frases cortas de cancha: "Nice shot!", "Pass the ball!", "Good defense!"
- Sin presión, solo para divertirse
- Apropiado para hablar con angloparlantes en la cancha

#### 5️⃣ **Agentforce y Buscar Trabajo**
Preparación profesional conectada a su capacitación
- Editor de Perfil: "QA Tester | Manual Testing | Salesforce Agentforce | Looking for remote jobs"
- Editor de CV en inglés
- Alertas: "Salió un trabajo para vos, ¿practicamos?"
- Simulador: Pega una URL de oferta → app simula la entrevista para esa oferta

## 🎮 Formas de Responder (Intercaladas)

- **Escritura**: Escribe la frase
- **Voz**: Habla y la app reconoce
- **Selección múltiple**: A, B, C (ideal para colectivo)

El app intercala automáticamente, sin hacer siempre lo mismo.

## 🎨 Diseño

**Colores Principales**
- Violeta: `#7C3AED` (principal)
- Azul Oscuro: `#1E3A5F` (secundario)
- Celeste: `#0EA5E9` (acentos)

**Icono de la App**
- Ejecutivo simple con camisa blanca
- Corbata violeta
- Fondo violeta

**Tono**
- Amigable, simple, motivador
- Sin palabras difíciles
- Instrucciones en español, práctica en inglés
- Celebra pequeños logros

## 🏗️ Estructura Técnica

### Stack Recomendado
- **Lenguaje**: Kotlin
- **UI**: Jetpack Compose (Material 3)
- **Base de Datos**: Room
- **Reconocimiento de Voz**: ML Kit + TensorFlow Lite
- **Navegación**: Jetpack Navigation
- **Coroutines**: Kotlin Coroutines
- **Inyección de Dependencias**: Hilt

### Componentes Clave

```
MainActivity
├── HomeScreen (Pantalla principal)
├── ProgramacionScreen
├── LlamadasScreen (Simulador)
├── DiccionarioScreen
├── BasquetScreen
├── AgentforceScreen
├── PracticaScreen (Ejercicios interactivos)
├── LlamadaSimuladaScreen (Llamadas con voz)
└── EntrevistaTrabajoScreen

Services
├── SpeechRecognitionService (Reconocimiento de voz)
└── PronunciationCheckerService (Validación de pronunciación)
```

## 📊 Gamificación

- **Puntos**: Por completar ejercicios (50-200 puntos cada uno)
- **Racha diaria**: 🔥 Contador de días consecutivos
- **Niveles**: A1 → A2 → B1 → B2
- **Logros**: Insignias por milestones
- **Progreso visual**: Barras de progreso, porcentajes

## 🔧 Configuración e Instalación

### Requisitos
- Android 7.0+ (API 24)
- Micrófono (para reconocimiento de voz)
- Conexión a internet (para algunas features opcionales)

### Build & Run
```bash
./gradlew build
./gradlew installDebug
```

## 🚀 Roadmap

**MVP (Fase 1)**
- [ ] Pantalla principal con módulos
- [ ] Módulo Programación (básico)
- [ ] Módulo Diccionario
- [ ] Simulador de llamadas (versión 1)
- [ ] Gamificación básica

**Fase 2**
- [ ] Integración con APIs de pronunciación avanzada
- [ ] Más personajes y escenarios
- [ ] Análisis de sentimiento en respuestas
- [ ] Integración con Agentforce real
- [ ] Push notifications para alertas de trabajo

**Fase 3**
- [ ] IA para generar preguntas personalizadas
- [ ] Análisis de progreso detallado
- [ ] Comparación con otros usuarios
- [ ] Certificados de logros

## 📝 Notas Importantes

- La app siempre explica en ESPAÑOL, pero la práctica es 100% en INGLÉS
- El reconocimiento de voz es local (TensorFlow Lite) para privacidad
- No requiere suscripción - es gratuita
- Funciona offline para la mayoría de features
- Optimizada para sesiones cortas (10-15 minutos)

## 👨‍💻 Desarrollo

Creada como proyecto educativo y profesional para Maxi.
Stack moderno, escalable y fácil de mantener.

---

**¡Vamos a aprender inglés de programador! 🚀**
