# Guía de Publicación en Google Play Store - Padrón Itauguá 2026

Este documento contiene toda la información, textos y requerimientos obligatorios para completar la ficha de la aplicación en **Google Play Console**.

---

## 1. Ficha Principal de Play Store (Metadatos)

### Título de la Aplicación (Máximo 30 caracteres)
```text
Padrón Itauguá 2026
```

### Descripción Breve (Máximo 80 caracteres)
```text
Consulta tu local de votación, mesa y orden para el distrito de Itauguá 2026.
```

### Descripción Completa (Máximo 4000 caracteres)
```text
Consulta rápida y sencilla de los datos de votación para electores habilitados en el distrito de Itauguá (Paraguay) para los comicios del año 2026.

DESCARGO DE RESPONSABILIDAD Y FUENTE DE INFORMACIÓN:
--------------------------------------------------
1. Esta aplicación NO es una aplicación oficial del Estado paraguayo ni del Tribunal Superior de Justicia Electoral (TSJE), ni representa a ninguna entidad gubernamental.
2. Los datos electorales provienen de los registros de consulta pública emitidos por el Tribunal Superior de Justicia Electoral (TSJE) de la República del Paraguay.
3. Para consultas oficiales del padrón nacional, cambios de domicilio o reclamos, diríjase al portal web oficial del TSJE: https://padron.tsje.gov.py/

CARACTERÍSTICAS PRINCIPALES:
----------------------------
• Búsqueda por número de Cédula de Identidad de forma inmediata.
• Información detallada: Local de votación, número de mesa, número de orden y tipo de voto.
• Funcionamiento sin conexión: La base de datos se consulta de manera local en el dispositivo.
• Privacidad total: No se recopilan ni envían datos personales a servidores externos.
• Opción de compartir: Permite enviar la información del lugar de votación a familiares y conocidos a través de tus aplicaciones favoritas.
• Acceso directo al padrón nacional del TSJE en caso de no figurar en el registro distrital de Itauguá.
```

---

## 2. Sección "Seguridad de los Datos" (Data Safety Form)

En la consola de Google Play, se le solicitará completar el formulario de Seguridad de los Datos. Estas son las respuestas exactas que debe seleccionar:

| Pregunta en Play Console | Respuesta requerida |
| :--- | :--- |
| **¿Tu app recopila o comparte alguno de los tipos de datos de usuario obligatorios?** | **No** |
| **¿Los datos se transmiten a través de una conexión segura?** | N/A (No recopila datos) |
| **¿Proporcionas un mecanismo para que los usuarios soliciten la eliminación de sus datos?** | N/A (No recopila datos) |

*Nota explicativa:* Las búsquedas por cédula se ejecutan exclusivamente en la base de datos SQLite local dentro del teléfono. Ningún dato sale del dispositivo.

---

## 3. Política de Contenido del Gobierno y Elecciones (CRUCIAL)

Google Play tiene políticas muy estrictas sobre apps que ofrecen información gubernamental o electoral:
1. **Fuente de información visible:** Se debe incluir la URL oficial (`https://padron.tsje.gov.py/`) tanto en la descripción de la tienda como en la política de privacidad.
2. **Exención de responsabilidad (Disclaimer):** Debe quedar explícito que la app **no representa a una entidad gubernamental**.
3. **Categoría y Público objetivo:**
   - Categoría sugerida: **Noticias y revistas** o **Herramientas / Productividad**.
   - Público objetivo (Target Age): Seleccionar **18 años o más** (edad de votación legal).
   - No dirigida a niños (Declaración de familias: No).

---

## 4. Requisitos Gráficos Obligatorios

| Elemento | Dimensiones | Formato | Notas |
| :--- | :--- | :--- | :--- |
| **Ícono de la aplicación** | 512 x 512 px | PNG (32 bits), hasta 1 MB | Sin transparencias en el fondo |
| **Gráfico de funciones (Feature Graphic)** | 1024 x 500 px | JPEG o PNG (24 bits) | Banner promocional de cabecera |
| **Capturas de pantalla (Teléfono)** | Mínimo 2 capturas | PNG o JPEG (16:9 o 9:16) | Pantalla de inicio, búsqueda y resultados |

---

## 5. Requisitos Técnicos y Generación del .aab Firmado

- **Identificador de Paquete (`applicationId`):** Configurado como `com.eamarilla.padronitaugua`.
- **Formato requerido:** Android App Bundle (`.aab`).

### Método 1: Desde Android Studio (Recomendado)
1. Abre el proyecto en Android Studio.
2. En el menú superior, ve a **Build** > **Generate Signed Bundle / APK...**.
3. Selecciona **Android App Bundle** y haz clic en **Next**.
4. En la ventana del Keystore:
   - Si no tienes una clave de firma, presiona **Create new...** y guarda el archivo `.jks` en una carpeta segura fuera del repositorio o en una ruta protegida.
   - Define las contraseñas, Alias y completa los datos del certificado (Nombre, Organización, etc.).
5. Selecciona la variante de compilación **release**.
6. Haz clic en **Finish**.
7. Android Studio generará el archivo `.aab` firmado listo para subir a Google Play Console en:
   `app/release/app-release.aab` (o en la carpeta que elijas).

### Método 2: Por línea de comandos con `keystore.properties`
1. Copia `keystore.properties.example` como `keystore.properties`.
2. Completa los valores de tu clave (`storeFile`, `storePassword`, `keyAlias`, `keyPassword`).
3. Ejecuta en tu terminal:
   ```bash
   ./gradlew bundleRelease
   ```
4. El archivo generado se ubicará en:
   `app/build/outputs/bundle/release/app-release.aab`.
