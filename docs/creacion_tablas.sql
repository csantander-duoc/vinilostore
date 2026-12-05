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

CREATE TABLE producto (
    id INT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(150) NOT NULL,
    nombre_artista VARCHAR(100) NOT NULL,
    id_tipo INT NOT NULL,
    precio_venta INT NOT NULL,
    stock INT NOT NULL,
    anio INT NOT NULL,
    id_genero INT NOT NULL,
    rpm DECIMAL(5,2),
    tamanio INT,

    FOREIGN KEY (id_tipo) REFERENCES tipo_producto(id),
    FOREIGN KEY (id_genero) REFERENCES genero(id)
);