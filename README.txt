BARBER QUOTES - README

Aplicación de gestión para barbería desarrollada como Proyecto Integrado de 2º DAM.

Autor: Diego Garcia Escobedo
Versión: 1.0

DESCRIPCIÓN
Barber Quotes permite gestionar una barbería mediante dos perfiles principales:

- Peluquero:
  Gestión de agenda, personal, clientes, servicios, informes y conexión de base de datos.

- Cliente:
  Reserva de citas, consulta de agenda, gestión de citas y perfil personal.

FUNCIONALIDADES PRINCIPALES
- Login con roles de usuario.
- Gestión CRUD de clientes, peluqueros, servicios y citas.
- Visualización de datos relacionados mediante consultas y tablas.
- Cambio dinámico de conexión entre MySQL y SQLite.
- Conexión SFTP para gestión de imágenes.
- Informes con JasperReports.
- Informes con gráficos y parámetros.
- Manual de usuario incluido en PDF.
- Interfaz gráfica desarrollada con Java Swing.

REQUISITOS
Para ejecutar la aplicación es necesario tener instalado Java 17 o superior.

ARCHIVOS INCLUIDOS
- BarberQuotes.jar: aplicación principal.
- lib/: librerías necesarias.
- imagenes/: recursos gráficos.
- ManualBarber.pdf: manual de uso de la aplicación.
- dgaresc1105_BBDD: base de datos SQLite local.

USUARIOS DE PRUEBA
Peluquero:
Usuario: peluquero1
Contraseña: 1234

Cliente:
Usuario: cliente1
Contraseña: 1234

EJECUCIÓN
La aplicación puede iniciarse desde el acceso directo creado por el instalador.

También puede ejecutarse manualmente con:

java -jar BarberQuotes.jar

NOTAS
La conexión MySQL requiere que el servidor remoto esté disponible.
La conexión SQLite funciona de forma local con el archivo de base de datos incluido.