# Importas USA — Spring Boot

Evidencia GA7-220501096-AA3-EV01 | SENA ADSO | Ficha 3186688.
Aprendiz: Jairo Leonardo Lemow Calderón. Instructor: JULIO CESAR ARGAEZ LENIS.

Módulo web de inventario: Spring MVC, Thymeleaf, Spring Data JPA, MySQL y validación Jakarta. Reutiliza la tabla producto de AA2, sin modificar su estructura ni sus registros iniciales. Código separado en controller, service, repository y model; nombres camelCase y PascalCase, indentación de cuatro espacios y comentarios descriptivos.

## Ejecución en PowerShell
Java 21, Maven y MySQL en ejecución. Si no existe la base de datos, ejecutar database/importas_usa.sql como administrador y crear un usuario local con permisos SELECT, INSERT, UPDATE y DELETE sobre importas_usa.*. En el entorno ya configurado no es necesario repetirlo.

```powershell
$env:DB_USER = 'importas_app'
$cred = Get-Credential -UserName $env:DB_USER -Message 'Contraseña MySQL'
$env:DB_PASSWORD = $cred.GetNetworkCredential().Password
$env:DB_URL = 'jdbc:mysql://localhost:3307/importas_usa'
mvn spring-boot:run
```

Abrir http://localhost:8081/productos. Ctrl+C detiene el servidor. Solo escucha en localhost; no tiene autenticación de usuarios, es un módulo académico local. No guardar contraseñas en Git.

## Funcionalidades implementadas
- Listado y búsqueda por nombre o marca (GET).
- Registro y edición mediante formularios (GET/POST).
- Eliminación por POST con confirmación.
- Validaciones de campos obligatorios, longitud, cantidad e importes.

## Verificación pendiente
Compilar con `mvn clean package`, ejecutar con las credenciales locales y comprobar cada operación CRUD y sus validaciones. No se han ejecutado pruebas de integración en el entorno de creación del archivo.

## Versionamiento
Crear un repositorio vacío ImportasUSA-SpringBoot en GitHub, actualizar REPOSITORIO.txt con el enlace real, revisar los archivos y realizar commit y push. Entregar el ZIP descargado del repositorio.
