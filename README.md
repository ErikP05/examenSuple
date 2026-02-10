# BioSystem Laboratory - Sistema de Gestión de Laboratorio Biológico

## 📋 Descripción General

**BioSystem Laboratory** es una aplicación Java con interfaz gráfica JavaFX para la gestión integral de biólogos y animales mutados en un laboratorio de investigación. El sistema implementa una arquitectura de capas con persistencia en JSON.

### Características Principales

- ✅ **Autenticación por Consola**: Credenciales fijas (usuario: `patmic`, contraseña: `123`)
- ✅ **Interfaz Gráfica Completa**: JavaFX (FXML) con diseño profesional
- ✅ **Gestión de Biólogos**: CRUD completo con especialidades y experiencia
- ✅ **Gestión de Animales Mutados**: Registro y monitoreo de experimentos
- ✅ **Persistencia JSON**: Almacenamiento automático en archivos JSON
- ✅ **Dashboard Interactivo**: Estadísticas en tiempo real
- ✅ **Arquitectura Modular**: Separación en capas (controllers, services, repositories)

---

## 🛠️ Tecnologías Utilizadas

| Tecnología | Versión | Propósito |
|-----------|---------|----------|
| **Java** | 17+ | Lenguaje principal |
| **JavaFX** | 21 | Interfaz gráfica (FXML) |
| **Gson** | 2.10.1 | Serialización JSON |
| **Maven** | 3.9+ | Gestión de dependencias |

---

## 📁 Estructura del Proyecto

```
BioSystem-Lab/
├── pom.xml                          # Configuración Maven
├── src/main/java/app/
│   ├── main/
│   │   └── MainApp.java            # Aplicación principal (punto de entrada)
│   ├── models/
│   │   ├── Biologo.java            # Modelo de Biólogo
│   │   └── AnimalMutado.java       # Modelo de Animal Mutado
│   ├── controllers/
│   │   ├── WelcomeController.java  # Controlador bienvenida
│   │   ├── DashboardController.java # Controlador dashboard
│   │   ├── BiologoController.java  # Controlador gestión biólogos
│   │   └── AnimalMutadoController.java # Controlador gestión animales
│   ├── services/
│   │   ├── BiologoService.java     # Lógica de negocio biólogos
│   │   └── AnimalMutadoService.java # Lógica de negocio animales
│   ├── repositories/
│   │   ├── BiologoRepository.java  # Persistencia biólogos
│   │   └── AnimalMutadoRepository.java # Persistencia animales
│   └── utils/
│       ├── ConsoleAuth.java        # Autenticación por consola
│       └── JsonUtil.java           # Utilidades JSON
└── src/main/resources/
    ├── fxml/
    │   ├── dashboard.fxml          # Interfaz principal
    │   ├── biologo.fxml            # Tab gestión biólogos
    │   ├── animal_mutado.fxml      # Tab gestión animales
    │   └── welcome.fxml            # Pantalla bienvenida
    ├── styles/
    │   └── style.css               # Estilos CSS
    └── data/
        ├── biologos.json           # Datos persistentes biólogos
        └── animales_mutados.json   # Datos persistentes animales
```

---

## 🔐 Autenticación

### Credenciales

- **Usuario**: `patmic`
- **Contraseña**: `123`

### Comportamiento

1. Al iniciar la aplicación, se solicitan credenciales mediante consola
2. Si son incorrectas, se muestra error y se termina la ejecución
3. Si son correctas, se inicia inmediatamente la interfaz JavaFX
4. Las credenciales **NO se almacenan** en JSON
5. Las credenciales **NO se pueden cambiar** desde la interfaz

---

## 🚀 Instalación y Ejecución

### Requisitos Previos

- Java 17 o superior
- Maven 3.9 o superior
- Windows/Linux/macOS

### Pasos de Ejecución

#### Opción 1: Con Maven (IDE - VS Code con Maven)

```bash
# Navegar al directorio del proyecto
cd BioSystem-Lab

# Compilar el proyecto
mvn clean compile

# Ejecutar desde Maven
mvn javafx:run
```

#### Opción 2: Compilar JAR ejecutable

```bash
# Compilar y empaquetar
mvn clean package

# Ejecutar el JAR
java -jar target/BioSystem-Lab.jar
```

#### Opción 3: Desde el IDE (VS Code / IntelliJ)

1. Abrir el proyecto en el IDE
2. Ir a la clase `app.main.MainApp`
3. Click derecho → "Run" o presionar Shift+F10
4. Ingresar credenciales en la consola cuando se solicite

---

## 📱 Uso de la Aplicación

### Dashboard Principal

El dashboard muestra:
- **Total de Biólogos**: Cantidad total registrada
- **Total de Animales**: Cantidad de animales mutados
- **En Experimento**: Animales en fase experimental

### Tab de Biólogos

**Operaciones disponibles:**
- ✏️ **Agregar**: Nombre, especialidad, email, años de experiencia
- 🗑️ **Eliminar**: Seleccionar de la tabla y eliminar
- 📊 **Visualizar**: Tabla con todos los biólogos registrados

### Tab de Animales Mutados

**Operaciones disponibles:**
- ✏️ **Agregar**: Nombre, especie, mutación ADN, tasa mortalidad, biólogo asignado
- 🗑️ **Eliminar**: Seleccionar de la tabla y eliminar
- 🔬 **Iniciar Experimento**: Cambiar estado del animal
- 📊 **Visualizar**: Tabla con todos los animales registrados

### Tab de Ayuda

- Información del sistema
- Características principales
- Datos de versión

---

## 💾 Persistencia de Datos

### Archivos JSON

Los datos se guardan automáticamente en:

- `src/main/resources/data/biologos.json` - Lista de biólogos
- `src/main/resources/data/animales_mutados.json` - Lista de animales

### Formato de Datos

**Ejemplo biologos.json:**
```json
[
  {
    "id": "550e8400-e29b-41d4-a716-446655440000",
    "nombre": "Dr. Juan Pérez",
    "especialidad": "Genética",
    "email": "juan@lab.com",
    "yearsExperience": 15,
    "activo": true
  }
]
```

**Ejemplo animales_mutados.json:**
```json
[
  {
    "id": "f47ac10b-58cc-4372-a567-0e02b2c3d479",
    "nombre": "Rata Genetix-001",
    "especieOriginal": "Rattus norvegicus",
    "mutacionADN": "ADN recombinante X",
    "tasaMortalidad": 15,
    "biologoAsignado": "550e8400-e29b-41d4-a716-446655440000",
    "enExperimento": false,
    "estado": "creado"
  }
]
```

---

## 🏗️ Arquitectura de Capas

```
┌─────────────────────────────────────────┐
│       Interfaz Gráfica (JavaFX/FXML)    │ ← Controllers + Views
├─────────────────────────────────────────┤
│    Capa de Servicios (Business Logic)   │ ← Services
├─────────────────────────────────────────┤
│  Capa de Persistencia (Data Access)     │ ← Repositories
├─────────────────────────────────────────┤
│      Capa de Modelos (Entities)         │ ← Models
└─────────────────────────────────────────┘
```

---

## 🔧 Configuración de Maven

El archivo `pom.xml` incluye:

- **Compilador Java 17**
- **Dependencias JavaFX 21** (módulos: controls, fxml, graphics)
- **Gson 2.10.1** para serialización JSON
- **Plugins**: JavaFX, Assembly para JAR ejecutable
- **Configuración de recursos** para incluir FXML y CSS

---

## 🐛 Troubleshooting

| Problema | Solución |
|----------|----------|
| Error: "No se carga el FXML" | Verificar que archivos FXML estén en `src/main/resources/fxml/` |
| Error de autenticación | Credenciales correctas: `patmic` / `123` (revisar consola) |
| Datos no se guardan | Verificar permisos en `src/main/resources/data/` |
| Error de ejecución Maven | `mvn clean` y `mvn compile` antes de ejecutar |

---

## 📝 Notas Importantes

1. **Autenticación**: Se valida SOLO por consola al inicio. No hay interfaz de login gráfica.
2. **Datos**: Los archivos JSON se crean automáticamente en la primera ejecución.
3. **UUIDs**: Los IDs de entidades se generan automáticamente.
4. **Persistencia**: Todos los cambios se guardan inmediatamente en JSON.
5. **Interfaz**: Completamente funcional y evaluable desde el IDE.

---

## ✅ Checklist de Cumplimiento

- ✅ Autenticación por consola con credenciales fijas
- ✅ Interfaz JavaFX (FXML) completa y funcional
- ✅ Persistencia en JSON (Gson)
- ✅ Arquitectura de capas (Models, Controllers, Services, Repositories)
- ✅ CRUD completo para Biólogos
- ✅ CRUD completo para Animales Mutados
- ✅ Dashboard con estadísticas
- ✅ Compilable y ejecutable desde IDE
- ✅ Proyecto Maven configurado
- ✅ Documentación completa

---

## 📧 Contacto y Soporte

Para preguntas o reportar errores, contactar al equipo de desarrollo.

**BioSystem Laboratory v1.0.0** - 2024
