# Franchise Management API

API REST para la gestión de franquicias, sucursales y productos, desarrollada con Java y Spring Boot.

## Tecnologías

- Java 17
- Spring Boot 4.2.1
- Spring Data JPA
- Hibernate
- MySQL 8.0
- Maven
- Docker y Docker Compose
- Swagger / OpenAPI
- AWS Lightsail

## Arquitectura

La solución está compuesta por dos servicios principales:

- **franchise-api:** aplicación backend desarrollada con Spring Boot, expuesta en el puerto 8080.
- **mysql:** base de datos MySQL 8.0, accesible internamente desde la API mediante la red de Docker.

La persistencia de datos se garantiza mediante un volumen de Docker, que permite conservar la información aunque los contenedores sean reiniciados o recreados.

## Requisitos previos

Para ejecutar el proyecto localmente se necesita:

- Git.
- Docker Desktop.
- Docker Compose.

No es necesario instalar MySQL localmente, ya que la base de datos se ejecuta en un contenedor Docker.

## Clonar el repositorio

```bash
git clone https://github.com/jsherreram/franchise-management-api.git

cd franchise-management-api
```

## Configuración de variables de entorno

Crear un archivo `.env` en la raíz del proyecto, tomando como referencia el siguiente contenido:

```properties
DB_PASSWORD=tu_password
MYSQL_ROOT_PASSWORD=tu_password_root
```

Reemplazar los valores por contraseñas propias.

**Importante:** el archivo `.env` contiene credenciales y no debe subirse al repositorio. Está excluido mediante `.gitignore`.

## Ejecutar la aplicación

Desde la raíz del proyecto, ejecutar:

```bash
docker compose up -d --build
```

Este comando realiza las siguientes acciones:

1. Descarga las imágenes necesarias.
2. Construye la imagen de la aplicación Spring Boot.
3. Crea los contenedores de la API y MySQL.
4. Inicializa la base de datos.
5. Espera a que MySQL esté saludable antes de iniciar la API.

## Verificar los contenedores

Para consultar el estado de los servicios:

```bash
docker compose ps
```

Se espera que ambos servicios estén activos y que MySQL aparezca como `healthy`.

Para consultar los logs de la API:

```bash
docker compose logs -f franchise-api
```

Para consultar los logs de MySQL:

```bash
docker compose logs -f mysql
```

## Acceso a la aplicación

Una vez iniciados los contenedores, la API estará disponible en:

```text
http://localhost:8080
```

La documentación interactiva de Swagger estará disponible en:

```text
http://localhost:8080/swagger-ui/index.html
```

La especificación OpenAPI estará disponible en:

```text
http://localhost:8080/v3/api-docs
```

Desde Swagger es posible consultar los endpoints disponibles y ejecutar las operaciones de la API.

## Configuración de la base de datos

La aplicación utiliza la base de datos:

```text
franchise_management_db
```

En el entorno local, MySQL se encuentra disponible mediante:

| Parámetro | Valor |
|---|---|
| Motor | MySQL 8.0 |
| Host | localhost |
| Puerto | 3307 |
| Base de datos | franchise_management_db |
| Usuario | franchise_user |

La contraseña corresponde al valor configurado en `DB_PASSWORD`.

La aplicación utiliza la siguiente configuración de conexión dentro de Docker:

```text
jdbc:mysql://mysql:3306/franchise_management_db
```

El esquema de la base de datos se inicializa mediante el archivo `database/init.sql`.

Hibernate utiliza la estrategia `ddl-auto=validate`, por lo que valida el esquema existente sin modificar automáticamente su estructura.

**Nota:** El archivo `database/init.sql` se ejecuta durante la inicialización de una instancia nueva de MySQL. Si el volumen `mysql_data` ya contiene información, el script no se ejecutará nuevamente de forma automática.

## Persistencia de datos

Docker Compose configura un volumen persistente denominado `mysql_data`, asociado al directorio de datos de MySQL.

Esto permite conservar la información almacenada incluso cuando se reinician los contenedores.

Para detener los servicios:

```bash
docker compose down
```

Para volver a iniciarlos:

```bash
docker compose up -d
```

**Importante:** no utilizar `docker compose down -v` si se desea conservar la información, ya que este comando elimina también los volúmenes asociados.

## Ejecución de pruebas

Para ejecutar las pruebas automatizadas del proyecto:

```bash
mvn clean test
```

La ejecución mediante Maven requiere tener configuradas las variables de conexión a la base de datos y una instancia MySQL disponible.

## Principales funcionalidades

La API permite realizar las siguientes operaciones:

- Creación de franquicias.
- Actualización del nombre de franquicias.
- Consulta del producto con mayor stock por sucursal para una franquicia.
- Creación de sucursales.
- Actualización del nombre de sucursales.
- Creación de productos.
- Actualización del nombre de productos.
- Eliminación de productos asociado a una sucursal.
- Actualización del stock de un producto.

Para consultar los endpoints, parámetros y modelos de respuesta, acceder a la documentación interactiva Swagger.

## Despliegue en AWS

La aplicación también se encuentra desplegada en AWS Lightsail.

La infraestructura utiliza:

- Una instancia Ubuntu.
- Docker y Docker Compose.
- Spring Boot ejecutándose en un contenedor.
- MySQL 8.0 ejecutándose en un contenedor independiente.
- Volumen persistente para los datos de MySQL.

La API se publica mediante el puerto 8080. MySQL permanece dentro de la red interna de Docker y no expone su puerto al exterior.

Para consultar la documentación Swagger del entorno desplegado:

```text
http://3.148.163.165:8080/swagger-ui/index.html
```

## Consideraciones de seguridad

- No publicar credenciales ni archivos `.env` en GitHub.
- No exponer el puerto de MySQL públicamente.
- Utilizar contraseñas seguras para las conexiones a la base de datos.
- Mantener las variables sensibles fuera del código fuente.

## Autor

Ingeniero: John Steak Herrera Moreno

Proyecto desarrollado como solución técnica de gestión de franquicias, sucursales y productos.