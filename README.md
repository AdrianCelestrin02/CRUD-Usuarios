# CRUD de Usuarios - Java Swing y SQLite

Aplicación de escritorio desarrollada en Java que implementa un sistema de gestión de usuarios mediante operaciones CRUD (Crear, Leer, Actualizar y Eliminar). La interfaz gráfica está construida con Swing y los datos se almacenan utilizando SQLite.

## Tecnologías utilizadas

* Java
* Swing
* SQLite
* JDBC
* Arquitectura MVC

## Funcionalidades

* Crear nuevos usuarios
* Listar usuarios en una tabla
* Modificar datos de usuarios existentes
* Eliminar usuarios
* Navegación entre vistas mediante CardLayout

## Estructura del proyecto

```
src/
├── modelo/
│   ├── DAO.java
│   ├── Usuario.java
│   └── ConexionBD.java
│
├── vista/
│   ├── VistaPrincipal.java
│   ├── PanelLeer.java
│   ├── PanelCrear.java
│   └── PanelModificar.java
│
├── controlador/
│   └── Controlador.java
│
└── app/
    └── Main.java
```

## Arquitectura

El proyecto sigue el patrón MVC:

* Modelo: gestión de datos y acceso a base de datos
* Vista: interfaz gráfica desarrollada con Swing
* Controlador: lógica de la aplicación y comunicación entre modelo y vista

## Cómo ejecutar el proyecto

1. Clonar el repositorio:

```
git clone https://github.com/AdrianCelestrin02/CRUD-Usuarios.git
```

2. Abrir el proyecto en un IDE como Eclipse o NetBeans

3. Ejecutar la clase principal:

```
Main.java
```

## Notas

* Es necesario disponer del driver JDBC para SQLite
* Proyecto desarrollado con fines educativos

## Mejoras futuras

* Implementar búsqueda de usuarios
* Añadir validaciones en formularios
* Mejorar la interfaz gráfica
* Optimizar el manejo de errores

## Autor

Adrián Celestrin
Proyecto realizado como práctica del ciclo formativo de Desarrollo de Aplicaciones Multiplataforma (DAM)
