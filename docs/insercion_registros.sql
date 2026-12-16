DELETE FROM genero;
DELETE FROM tipo_producto;


INSERT INTO genero (id,nombre)
VALUES
    (1,'Rock'),
    (2,'Metal'),
    (3,'Jazz'),
    (4,'Hip-hop'),
    (5,'Blues'),
    (6,'Electronica'),
    (7,'Romantica'),
    (8,'Reggae');


INSERT INTO tipo_producto (id,nombre)
VALUES
    (1,'Vinilo'),
    (2,'CD');

INSERT INTO velocidad (id,rpm)
VALUES
    (1,"33"),
    (2,"45"),
    (3,"78");

INSERT INTO velocidad (id,rpm)
VALUES
    (1,"33 1/3 RPM"),
    (2,"45 RPM"),
    (3,"78 RPM");

INSERT INTO tamanio (id,nombre)
VALUES
    (1,"7 pulgadas"),
    (2,"10 pulgadas"),
    (3,"12 pulgadas");
