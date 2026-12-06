ELEMENTAL POWERS - Minecraft Java 1.16.5 / Forge

Contenido inicial:
- M abre el menú de poderes.
- R activa el poder seleccionado.
- Fuego: lanza una pequeña bola de fuego.
- Hielo: ralentiza criaturas cercanas.
- Rayo: invoca un relámpago sobre la criatura cercana.
- Viento: empuja criaturas cercanas.
- Oscuridad: daña y ciega brevemente criaturas cercanas.
- Teletransporte: intenta desplazarte 5 bloques hacia donde miras.

IMPORTANTE:
Este es el proyecto fuente, no un .jar ya compilado. Para compilarlo necesitas:
- Java JDK 8
- Forge MDK 1.16.5 (recomendado Forge 36.2.39)
- Gradle/ForgeGradle con acceso a Internet durante la primera compilación.

Cómo compilar:
1. Instala JDK 8.
2. Abre la carpeta del proyecto en IntelliJ IDEA como proyecto Gradle.
3. Comprueba que Gradle use JDK 8.
4. Ejecuta la tarea Gradle: build.
5. El archivo .jar aparecerá en build/libs/.
6. Copia ese .jar a la carpeta mods de tu instalación Minecraft Forge 1.16.5.

Si usas el MDK oficial:
Puedes copiar gradlew, gradlew.bat y la carpeta gradle/wrapper del MDK 1.16.5 a esta carpeta para usar ./gradlew build (Windows: gradlew.bat build).

Las teclas M y R se pueden cambiar en Opciones > Controles > Asignación de teclas.
Este proyecto no instala ni modifica TLauncher; necesitas iniciar Minecraft con el perfil Forge 1.16.5.


COMPILAR EN GITHUB SIN INSTALAR PROGRAMAS:
Sube todo el contenido de esta carpeta a un repositorio de GitHub (incluida la carpeta .github).
El flujo .github/workflows/build.yml se ejecuta al subir los archivos a la rama main.
En GitHub abre Actions > Build Elemental Powers JAR > el trabajo más reciente.
En Artifacts descarga ElementalPowers-JAR; dentro estará el .jar.
