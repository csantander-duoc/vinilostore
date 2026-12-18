# ViniloStore

## Documento de requerimientos

**Versión:** 1.1\
**Proyecto:** ViniloStore\
**Tipo de documento:** Requerimientos del sistema

------------------------------------------------------------------------

## 1. Introducción

### 1.1 Propósito

Este documento describe los requerimientos de ViniloStore, una
aplicación destinada a facilitar la administración del inventario de
productos musicales, permitiendo registrar, consultar, modificar y
eliminar productos de manera sencilla.

### 1.2 Descripción general

ViniloStore permitirá mantener organizada la información de los
productos disponibles en el inventario, diferenciando entre discos
compactos (CD) y discos de vinilo. Cada producto contará con información
general y, cuando corresponda, características específicas según su
formato.

## 2. Alcance del proyecto

El sistema permitirá:

-   Registrar productos musicales en el inventario.
-   Consultar los productos registrados.
-   Modificar la información de un producto.
-   Eliminar productos del inventario.
-   Clasificar los productos según su formato: CD o vinilo.
-   Registrar información general, como título, artista, precio, stock,
    año y género musical.
-   Registrar características particulares de los discos de vinilo, como
    su velocidad de reproducción y tamaño.

Las operaciones de creación, modificación y eliminación se realizarán
sobre un producto a la vez.

## 3. Descripción del sistema

### 3.1 Usuarios

El sistema está orientado a las personas encargadas de administrar el
inventario de la tienda. Estas podrán gestionar los productos
registrados mediante una interfaz gráfica.

### 3.2 Entorno tecnológico

La aplicación será desarrollada utilizando las siguientes tecnologías:

-   **Lenguaje de programación:** Java 21.
-   **Interfaz gráfica:** JavaFX y FXML.
-   **Gestión del proyecto:** Maven.
-   **Entorno de desarrollo:** IntelliJ IDEA.
-   **Base de datos:** MySQL.

La aplicación utilizará una organización interna basada en el patrón
Modelo-Vista-Controlador (MVC) y el patrón DAO para gestionar el acceso
a los datos.

## 4. Requerimientos funcionales

  -----------------------------------------------------------------------
  Código                              Requerimiento
  ----------------------------------- -----------------------------------
  RF-01                               El sistema deberá permitir
                                      visualizar el inventario de
                                      productos registrados.

  RF-02                               El sistema deberá permitir
                                      registrar un nuevo producto en el
                                      inventario.

  RF-03                               Al registrar un producto, el
                                      usuario deberá poder indicar si
                                      corresponde a un CD o a un disco de
                                      vinilo.

  RF-04                               El sistema deberá permitir
                                      seleccionar las características
                                      correspondientes al producto,
                                      incluyendo su género musical y,
                                      cuando corresponda, las
                                      características propias de un
                                      vinilo.

  RF-05                               El sistema deberá permitir
                                      modificar la información de un
                                      producto seleccionado. La
                                      modificación se realizará sobre un
                                      producto a la vez.

  RF-06                               El sistema deberá permitir eliminar
                                      un producto seleccionado,
                                      solicitando confirmación antes de
                                      completar la eliminación.

  RF-07                               El sistema deberá validar la
                                      información ingresada para evitar
                                      registros incompletos o datos no
                                      válidos.

  RF-08                               Después de crear, modificar o
                                      eliminar un producto, el inventario
                                      deberá reflejar los cambios
                                      realizados.

  RF-09                               La información presentada deberá
                                      permitir distinguir los productos
                                      según su tipo y mostrar sus
                                      características correspondientes.
  -----------------------------------------------------------------------

## 5. Requerimientos no funcionales

  -----------------------------------------------------------------------
  Código                              Requerimiento
  ----------------------------------- -----------------------------------
  RNF-01                              La interfaz deberá ser clara y
                                      sencilla de utilizar.

  RNF-02                              La información de los productos
                                      deberá mantenerse íntegra y
                                      consistente.

  RNF-03                              Los datos registrados deberán
                                      permanecer almacenados para futuras
                                      consultas, incluso después de
                                      cerrar la aplicación.

  RNF-04                              El sistema deberá informar al
                                      usuario cuando ocurra un error
                                      durante una operación.

  RNF-05                              La consulta y actualización del
                                      inventario deberán realizarse en
                                      tiempos adecuados para el uso
                                      habitual de la aplicación.
  -----------------------------------------------------------------------

## 6. Modelo de productos

El inventario contempla una estructura de productos que comparte
información general y permite distinguir características propias de cada
formato.

### 6.1 Producto

Representa la información común de los productos musicales:

-   Identificador.
-   Título.
-   Artista.
-   Precio.
-   Stock.
-   Año.
-   Género musical.
-   Tipo de producto.

### 6.2 CD

Representa un disco compacto. Hereda la información general de
`Producto` y permite identificar los productos cuyo formato corresponde
a CD.

### 6.3 Vinilo

Representa un disco de vinilo. Hereda la información general de
`Producto` e incorpora características propias de este formato:

-   Velocidad de reproducción.
-   Tamaño.
