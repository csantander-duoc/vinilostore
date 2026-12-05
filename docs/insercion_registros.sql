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