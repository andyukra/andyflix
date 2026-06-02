# ANDYFLIX
## simulador de plataforma peliculera online
![Homepage de andyflix](https://res.cloudinary.com/dwbm8g4o5/image/upload/v1780441167/af1.jpg)

> *Homepage de **andyflix***

## Descripción

Proyecto demostrativo del uso de java **SpringBoot** como back end, y **react** como front end. El objetivo principal es demostrar el conocimiento del manejo de springboot (el front es un *plus*) en una plataforma de películas online.

Consiste en una apiREST sencilla capaz de interactuar con una base de datos relacional (PostgreSQL) mediante JPA/hibernate y su driver correspondiente para realizar tareas básicas de CRUD.

![Página del player simulado](https://res.cloudinary.com/dwbm8g4o5/image/upload/v1780441167/af2.jpg)

> *Página de player simulado(es solo una imágen que simula ser un reproductor)*

## Funcionalidades

Las funcionalidades de la plataforma son las siguientes:

* Visualizar todas las películas disponibles
* Seleccionar una para poder verla (simulado)
* Registrarse / Loguearse
* Comentar con texto y calificación (1 al 5)
* Editar (administrador) (**dashboard**)
* Eliminar (administrador) (**dashboard**)
* Agregar (administrador) (**dashboard**)

![Modal de edición de andyflix en el dashboard administrativo](https://res.cloudinary.com/dwbm8g4o5/image/upload/v1780441167/af3.jpg)

> *Modal de edición de **andyflix** en el dashboard administrativo*

![Dashboard administrativo](https://res.cloudinary.com/dwbm8g4o5/image/upload/v1780441168/af4.jpg)

> *Dashboard administrativo*

## Tecnologías y/o características utilizadas

El enfoque del proyecto es el back end **java con springboot**, por eso se omitiran detalles del front. Las tecnologías y/o características utilizadas son:

* **Spring security** (autenticación y protección de rutas)
* **JWT** (sistema de tokens para evitar almacenar datos en memoria)
* **JPA/hibernate** (comunicación con la base de datos)
* **PostgreSQL driver** (driver de postgre)
* **Lombok** (para agilizar el desarrollo y código limpio)
* **Junit y Mockito** (testings unitarios)

![Página de signup](https://res.cloudinary.com/dwbm8g4o5/image/upload/v1780441167/af5.jpg)

> *Página de **registro***

## Estructura (arquitectura)

Se utilizó la arquitectura por capas para mantener un código escalable, desacoplado, entendible y limpio. Las capas implementadas son:

* Controladores (Puntos de entrada)
* Servicios (Lógica de negocio)
* Repositorios (Base de datos)
* Modelos o entidades (Objetos de negocio)
* Configuración (Configuraciónes de la app)
* Excepciones (Manejo de errores personalizados)
* DTOs (Objetos de transferencia de datos)
* Seguridad (Autenticación y protección de rutas)
* Utilidades (Algunas utilidades de la app)

## Demo en youtube
### https://youtu.be/OIjti9qUy6A?si=ZPH0HGZ5lB3gCgSS