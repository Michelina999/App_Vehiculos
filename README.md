# AppVehiculos

Aplicación Android desarrollada en Kotlin para la gestión y administración de vehículos y sus servicios de mantenimiento.

El sistema permite registrar vehículos, consultar su información, actualizar sus datos y administrar los servicios realizados a cada vehículo, incluyendo información como tipo de servicio, descripción, fecha, costo y mecánico responsable.

## Descripción

AppVehiculos es una aplicación orientada al control de vehículos y al seguimiento de sus servicios de mantenimiento.

El proyecto implementa una base de datos local mediante Room y utiliza una arquitectura organizada por capas para separar la lógica de datos, repositorios, ViewModels y componentes de la interfaz de usuario.

La aplicación está diseñada para facilitar el registro y consulta de información de vehículos, así como mantener un historial de los servicios asociados a cada uno.

## Funcionalidades

### Gestión de vehículos

* Registrar nuevos vehículos.
* Consultar vehículos registrados.
* Buscar vehículos por información disponible.
* Editar los datos de un vehículo.
* Eliminar vehículos.
* Visualizar información organizada mediante listas.

### Gestión de servicios

* Registrar servicios asociados a un vehículo.
* Consultar los servicios realizados.
* Editar información de los servicios.
* Eliminar servicios.
* Registrar tipo de servicio, descripción, fecha, costo y mecánico.
* Consultar los servicios correspondientes a cada vehículo.
* Obtener el costo total de los servicios realizados.

### Persistencia de datos

La aplicación utiliza Room como sistema de persistencia local, permitiendo almacenar la información de vehículos y servicios directamente en el dispositivo.

La relación entre vehículos y servicios permite mantener organizados los registros correspondientes a cada vehículo.

## Tecnologías utilizadas

* Kotlin
* Android SDK
* AndroidX
* Material Design
* Room Database
* SQLite
* ViewModel
* LiveData
* Kotlin Coroutines
* RecyclerView
* View Binding
* Gradle Kotlin DSL

## Arquitectura

El proyecto utiliza una estructura organizada por responsabilidades:

```text
app/
└── src/
    └── main/
        ├── java/
        │   └── com/
        │       └── tuapp/
        │           └── controlvehiculos/
        │               ├── data/
        │               │   ├── dao/
        │               │   ├── database/
        │               │   └── entities/
        │               │
        │               ├── repository/
        │               │
        │               ├── ui/
        │               │   ├── activities/
        │               │   └── adapters/
        │               │
        │               └── viewmodel/
        │
        └── res/
            ├── drawable/
            ├── layout/
            ├── mipmap/
            └── values/
```

### Capas principales

**Data**

Contiene las entidades, DAO y configuración de la base de datos Room.

**Repository**

Gestiona el acceso a los datos y sirve como intermediario entre la base de datos y los ViewModels.

**ViewModel**

Administra la información necesaria para las interfaces y mantiene separada la lógica de presentación de las Activities.

**UI**

Contiene las Activities y Adapters utilizados para construir la interfaz y mostrar la información de vehículos y servicios.

## Modelo de datos

La aplicación trabaja principalmente con dos entidades:

### Vehículo

Contiene la información correspondiente a cada vehículo registrado.

Entre los datos administrados se encuentran:

* Marca
* Modelo
* Año
* Placa
* Color
* Propietario

### Servicio

Contiene los datos relacionados con los servicios realizados a un vehículo:

* Tipo de servicio
* Descripción
* Fecha
* Costo
* Mecánico
* Vehículo asociado

La estructura permite relacionar los servicios con el vehículo correspondiente.

## Requisitos

Para ejecutar el proyecto se requiere:

* Android Studio
* JDK compatible con la versión de Android Studio utilizada
* Android SDK
* Gradle
* Un dispositivo Android físico o un emulador

## Instalación

1. Clonar el repositorio:

```bash
git clone https://github.com/Michelina999/App_Vehiculos.git
```

2. Abrir el proyecto desde Android Studio.

3. Esperar a que Gradle sincronice las dependencias.

4. Configurar un dispositivo físico o iniciar un emulador.

5. Ejecutar la aplicación desde Android Studio.

## Estructura de funcionalidades

El flujo principal de la aplicación puede resumirse de la siguiente manera:

```text
Vehículos
    |
    +-- Registrar vehículo
    |
    +-- Consultar vehículos
    |
    +-- Editar vehículo
    |
    +-- Eliminar vehículo
    |
    +-- Consultar servicios
            |
            +-- Registrar servicio
            |
            +-- Editar servicio
            |
            +-- Eliminar servicio
            |
            +-- Consultar costo total
```

## Capturas de pantalla

Las siguientes secciones pueden utilizarse para documentar visualmente la aplicación:

### Pantalla principal

![Pantalla principal](screenshots/pantalla-principal.png)

### Registro de vehículo

![Registro de vehículo](screenshots/registro-vehiculo.png)

### Lista de servicios

![Lista de servicios](screenshots/lista-servicios.png)

### Registro de servicio

![Registro de servicio](screenshots/registro-servicio.png)

> Las imágenes pueden agregarse posteriormente dentro de una carpeta llamada `screenshots`.

## Objetivo del proyecto

El objetivo de AppVehiculos es proporcionar una solución sencilla para administrar información de vehículos y mantener un registro organizado de sus servicios de mantenimiento.

El proyecto también demuestra la implementación de conceptos de desarrollo Android como persistencia local, arquitectura por capas, RecyclerView, ViewModel, Repository y operaciones CRUD.

## Estado del proyecto

Proyecto académico funcional desarrollado como aplicación Android.

## Autor

Desarrollado por Michelle Montoya.

## Licencia

Este proyecto fue desarrollado con fines académicos y educativos.
