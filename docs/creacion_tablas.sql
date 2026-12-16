DROP TABLE producto;
DROP TABLE genero;
DROP TABLE tipo_producto;

CREATE TABLE tipo_producto(
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE genero(
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(50) NOT NULL UNIQUE
);

CREATE TABLE velocidad(
    id INT AUTO_INCREMENT PRIMARY KEY,
    rpm VARCHAR(12) NOT NULL UNIQUE
);

CREATE TABLE tamanio(
    id INT AUTOINCREMENT PRIMARY KEY,
    nombre VARCHAR(12) NOT NULL UNIQUE
);

CREATE TABLE producto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    nombre_artista VARCHAR(100) NOT NULL,
    tipo_producto_id INT NOT NULL,
    precio_venta INT NOT NULL,
    stock INT NOT NULL,
    anio INT NOT NULL,
    genero_id INT NOT NULL,
    velocidad_id INT NOT NULL,
    tamanio_id INT NOT NULL,
    FOREIGN KEY (tipo_producto_id) REFERENCES tipo_producto(id),
    FOREIGN KEY (genero_id) REFERENCES genero(id),
    FOREIGN KEY (velocidad_id) REFERENCES velocidad(id),
    FOREIGN KEY (tamanio_id) REFERENCES tamanio(id)
);