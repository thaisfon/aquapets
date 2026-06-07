# Plan Maestro de Proyecto - ACUAPETS

Este documento contiene la planificación, arquitectura y diseño de la aplicación. Es un documento vivo que se actualizará conforme avance el desarrollo.

## 1. Visión General
Acuapets es una aplicación diseñada para ayudar a los acuaristas a diseñar, gestionar y mantener sus acuarios mediante herramientas inteligentes, alertas personalizadas e integración con IA (Gemini).

## 2. Arquitectura Técnica
- **Patrón:** Clean Architecture (Capa de Dominio, Datos y UI).
- **UI:** Jetpack Compose (Declarativa).
- **DI:** Hilt (Dagger).
- **Persistencia:** Room (Local-first).
- **IA:** Google Gemini SDK.
- **Idiomas:** Soporte multiidioma (preparado para traducción automática de Google Play).

## 3. Diseño Visual
- **Colores:**
    - Fondos: Degradados en tonos de azul (`DeepSeaBlue`, `OceanBlue`).
    - Acentos: Blanco, Verde (plantas), Rosa, Amarillo y Morado (peces/corales).
- **Estética:** Estilo acuático con fondos de burbujas y componentes redondeados.

## 4. Estructura de Pantallas y Flujos

### Home (Pantalla Principal)
- **Opción 1: Introducir acuario existente**
    - Sub-opción A: "Ya lo tengo montado" -> Datos técnicos (litros, nombre) -> Selección de habitantes (peces, plantas, invertebrados) con buscador y cantidades.
    - Sub-opción B: "Está inacabado" -> Formulario "¿Qué tengo?" y "¿Qué quiero?" -> Planificación generada por Gemini.
- **Opción 2: Empezar de 0 mi acuario**
    - Asistente de decisión: Si no sabe los litros, pregunta tipo de agua (Dulce/Salada) y objetivos -> Recomendación de tamaño.
    - Registro completo desde cero.

### Carpeta de Acuario (Detalle)
- Vista individual por acuario registrado.
- Registro de nombres individuales de mascotas.
- **Alertas:**
    - Cambio de agua (frecuencia).
    - Alimentación diaria.
    - Cría (alertas específicas según especie).
- **IA Gemini:** Análisis de fotos para diagnóstico de enfermedades o estado de plantas.
- **Ampliación:** Sugerencias inteligentes de nuevas especies compatibles.

## 5. Roadmap de Implementación
- [x] Configuración inicial y arquitectura.
- [x] Sistema de Temas y Colores.
- [x] Flujo de "Introducir acuario existente" (UI base).
- [ ] Implementación de "Empezar de 0 mi acuario".
- [ ] Base de Datos Room para guardar acuarios y especies.
- [ ] Integración real con Gemini API.
- [ ] Sistema de Notificaciones/Alertas.

## 6. Notas de Futuro
- Subida de fotos reales de alta calidad.
- Expansión de la base de datos de especies (caracoles, gambas, anémonas, corales).
