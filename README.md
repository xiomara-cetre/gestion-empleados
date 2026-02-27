Este proyecto es una aplicación web para la gestión de empleados, desarrollada como parte de una prueba técnica. Permite realizar operaciones de Crear, Listar, Editar y Eliminar (CRUD).

Requisitos Técnicos 
Base de Datos: MySQL para el almacenamiento de información.

Persistencia: Uso de Spring Data JPA (equivalente seguro a PDO) para evitar inyecciones SQL.

Interfaz: HTML con CSS (Tailwind CSS).

Ordenamiento: Tabla configurada para mostrar información por fecha de ingreso de forma descendente.

Instrucciones de Ejecución Local
Base de Datos:

Iniciar MySQL en XAMPP.

Importar el archivo .sql adjunto en phpMyAdmin para crear la base de datos practi_db y la tabla empleados.

Configuración:

Abrir el proyecto en VS Code.

Verificar en src/main/resources/application.properties que el usuario sea root y la contraseña esté vacía.

Lanzamiento:

Ejecutar la clase GestionEmpleadosApplication.java (Run Java).

Abrir en el navegador: http://localhost:8080/index.html.