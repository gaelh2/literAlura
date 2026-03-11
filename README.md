# LiterAlura - Catálogo de Libros

Una aplicación de consola Spring Boot para gestionar un catálogo de libros utilizando la API Gutendex y PostgreSQL.

## Requisitos

- Java 17 o superior
- Maven 4
- PostgreSQL 12 o superior
- IDE (IntelliJ IDEA, Eclipse, etc.)

## Configuración de la Base de Datos

1. Instalar PostgreSQL en tu sistema
2. Crear una base de datos llamada `literalura`:
   ```sql
   CREATE DATABASE literalura;
   ```
3. Actualizar las credenciales en `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:postgresql://localhost:5432/literalura
   spring.datasource.username=tu_usuario
   spring.datasource.password=tu_contraseña
   ```

## Ejecutar la Aplicación

1. Clonar o descargar el proyecto
2. Navegar al directorio del proyecto
3. Ejecutar con Maven:
   ```bash
   mvn spring-boot:run
   ```
   O ejecutar la clase `LiterAluraApplication` desde tu IDE

## Funcionalidades

La aplicación ofrece las siguientes opciones en el menú:

1. **Buscar libro por título**: Busca un libro en la API Gutendex y lo guarda en la base de datos
2. **Listar todos los libros**: Muestra todos los libros almacenados en la base de datos
3. **Listar autores**: Muestra todos los autores almacenados
4. **Listar autores vivos en determinado año**: Busca autores que estaban vivos en un año específico
5. **Listar libros por idioma**: Filtra libros por idioma (español, inglés, francés, alemán)
6. **Estadísticas de libros por idioma**: Muestra cuántos libros hay en cada idioma

## Estructura del Proyecto

```
src/main/java/com/example/literAlura/
├── LiterAluraApplication.java    # Clase principal
├── client/
│   └── GutendexClient.java      # Cliente HTTP para la API
├── dto/
│   ├── AuthorDTO.java          # DTO para autores
│   ├── BookDTO.java            # DTO para libros
│   └── GutendexResponse.java   # Respuesta de la API
├── model/
│   ├── Author.java             # Entidad Author
│   └── Book.java               # Entidad Book
├── repository/
│   ├── AuthorRepository.java   # Repositorio de autores
│   └── BookRepository.java     # Repositorio de libros
└── service/
    └── LiterAluraService.java  # Lógica de negocio y menú
```

## API Gutendex

La aplicación utiliza la API Gutendex (https://gutendex.com/books/) para obtener información de libros del Proyecto Gutenberg.

## Tecnologías Utilizadas

- Spring Boot 3.2.3
- Spring Data JPA
- PostgreSQL
- Jackson (para procesamiento JSON)
- Java HttpClient
- Maven

## Notas

- La aplicación considera que cada libro tiene un solo autor y un solo idioma para simplificar las consultas
- Los datos se persisten en PostgreSQL utilizando JPA/Hibernate
- La interfaz es completamente por consola
