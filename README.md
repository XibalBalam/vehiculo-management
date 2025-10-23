# Sistema de Gestión de Vehículos

Este proyecto implementa un sistema completo para la gestión de vehículos utilizando Java, Spring Boot, JPA y Maven.

# Sistema de Gestión de Vehículos

Este proyecto implementa un sistema completo para la gestión de vehículos utilizando Java, Spring Boot, JPA y Maven.

## Funcionalidades Implementadas

### 1. Formulario de Adición y Modificación
- **Ubicación**: `http://localhost:8080/vehiculos`
- **Características**:
  - Formulario web responsive con Bootstrap
  - Validación de campos obligatorios
  - Modo agregar y modo editar en la misma interfaz
  - Lista en tiempo real de vehículos registrados
  - Mensajes de éxito/error

### 2. Servicio API REST
- **Base URL**: `http://localhost:8080/api/vehiculos`
- **Endpoints**:
  - `POST /api/vehiculos` - Agregar nuevo vehículo
  - `PUT /api/vehiculos/{placa}` - Actualizar vehículo existente
  - `GET /api/vehiculos` - Listar todos los vehículos
  - `GET /api/vehiculos/{placa}` - Obtener vehículo por placa

### 3. Pruebas de Funcionalidad
- **Formulario Web**: Interfaz completa para probar agregar/modificar
- **API Testing**: Botones integrados en la interfaz web para probar los endpoints
- **Validaciones**: Manejo de errores y validaciones tanto en web como API

## Arquitectura del Proyecto

```
src/
├── main/
│   ├── java/com/umg/vehiculo/
│   │   ├── VehiculoApplication.java          # Clase principal
│   │   ├── entity/
│   │   │   └── Vehiculo.java                 # Entidad JPA
│   │   ├── repository/
│   │   │   └── VehiculoRepository.java       # Repositorio JPA
│   │   ├── service/
│   │   │   └── VehiculoService.java          # Lógica de negocio
│   │   └── controller/
│   │       ├── rest/
│   │       │   └── VehiculoRestController.java # API REST
│   │       └── web/
│   │           └── VehiculoController.java    # Controlador web
│   └── resources/
│       ├── application.properties            # Configuración
│       └── templates/
│           └── vehiculos.html               # Formulario web
└── pom.xml                                  # Dependencias Maven
```

## Modelo de Datos

### Entidad Vehículo
- **Placa** (String, PK): Identificador único del vehículo
- **Modelo** (String): Modelo del vehículo
- **Color** (String): Color del vehículo  
- **Puertas** (Integer): Número de puertas (2, 3, 4, 5)

## Tecnologías Utilizadas

- **Java 17**
- **Spring Boot 3.1.5**
- **Spring Data JPA**: Para persistencia
- **H2 Database**: Base de datos en memoria para pruebas
- **Thymeleaf**: Motor de plantillas para el frontend
- **Bootstrap 5**: Framework CSS para UI responsive
- **Maven**: Gestión de dependencias y build

## Instrucciones de Ejecución

### Prerrequisitos
- Java 17 o superior
- Maven 3.6+

### Pasos para ejecutar:

1. **Compilar el proyecto**:
   ```bash
   mvn clean compile
   ```

2. **Ejecutar la aplicación**:
   ```bash
   mvn spring-boot:run
   ```

3. **Acceder a la aplicación**:
   - **Formulario Web**: http://localhost:8080/vehiculos
   - **API REST**: http://localhost:8080/api/vehiculos
   - **Base de datos H2**: http://localhost:8080/h2-console
     - JDBC URL: `jdbc:h2:mem:vehiculos`
     - Username: `sa`
     - Password: (vacío)

## Ejemplos de Uso

### 1. Usando el Formulario Web
1. Ir a `http://localhost:8080/vehiculos`
2. Llenar el formulario con los datos del vehículo
3. Hacer clic en "Agregar Vehículo"
4. Para editar, hacer clic en "Editar" en la tabla de vehículos

### 2. Usando la API REST

#### Agregar vehículo (POST):
```bash
curl -X POST http://localhost:8080/api/vehiculos \
  -H "Content-Type: application/json" \
  -d '{
    "placa": "ABC-123",
    "modelo": "Toyota Corolla 2023",
    "color": "Azul",
    "puertas": 4
  }'
```

#### Actualizar vehículo (PUT):
```bash
curl -X PUT http://localhost:8080/api/vehiculos/ABC-123 \
  -H "Content-Type: application/json" \
  -d '{
    "placa": "ABC-123",
    "modelo": "Toyota Corolla 2024",
    "color": "Rojo",
    "puertas": 4
  }'
```

#### Obtener todos los vehículos (GET):
```bash
curl http://localhost:8080/api/vehiculos
```

## Entregables Completados

1. **Formulario de adición y modificación** (1 punto)
   - Formulario web completo con validaciones
   - Interfaz responsive con Bootstrap
   - Manejo de estados (agregar/editar)

2. **Servicio API REST** (1 punto)
   - Endpoints POST para agregar
   - Endpoints PUT para actualizar
   - Manejo completo de errores y validaciones

3. **Pruebas de funcionalidad** (1 punto)
   - Formulario web funcional
   - Botones de prueba integrados para API
   - Validaciones en tiempo real

## Archivo POM incluido
El archivo `pom.xml` contiene todas las dependencias necesarias para el proyecto, incluyendo Spring Boot, JPA, H2, Thymeleaf y otras herramientas de desarrollo.

## Características Adicionales

- **Validación de datos**: Tanto en frontend como backend
- **Manejo de errores**: Respuestas HTTP apropiadas
- **Base de datos**: H2 en memoria con consola web
- **Logging**: Configurado para debugging
- **Responsive design**: Interfaz adaptable a dispositivos móviles
- **Pruebas integradas**: Botones para probar API desde la interfaz web