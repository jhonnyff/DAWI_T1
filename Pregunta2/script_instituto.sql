create database `institulo`;

use `institulo`;

CREATE TABLE Alumno (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `nombre` VARCHAR(100) NOT NULL,
    `email` VARCHAR(100) NOT NULL
);

CREATE TABLE Curso (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `nombre` VARCHAR(100) NOT NULL,
    `creditos` INT NOT NULL
);

CREATE TABLE Matricula (
    `id` BIGINT AUTO_INCREMENT PRIMARY KEY,
    `alumno_id` BIGINT NOT NULL,
    `curso_id` BIGINT NOT NULL,
    CONSTRAINT FK_Matricula_Alumno FOREIGN KEY (alumno_id) REFERENCES Alumno(id),
    CONSTRAINT FK_Matricula_Curso FOREIGN KEY (curso_id) REFERENCES Curso(id)
);


INSERT INTO `institulo`.`curso` (`nombre`, `creditos`) VALUES ('Algoritmo I', 4);
INSERT INTO `institulo`.`curso` (`nombre`, `creditos`) VALUES ('Azure Avanzada', 5);
INSERT INTO `institulo`.`curso` (`nombre`, `creditos`) VALUES ('Lenguaje VB Net', 2);
INSERT INTO `institulo`.`curso` (`nombre`, `creditos`) VALUES ('Lenguaje Java', 3);
INSERT INTO `institulo`.`curso` (`nombre`, `creditos`) VALUES ('Algoritmo II', 4);


INSERT INTO `institulo`.`Alumno` (`nombre`, `email`) VALUES ('Jhonny Ferre Flores', 'jhonyff@abc.com');
INSERT INTO `institulo`.`Alumno` (`nombre`, `email`) VALUES ('Oscar Iparraguirre', 'oiparraguirre@abc.com');
INSERT INTO `institulo`.`Alumno` (`nombre`, `email`) VALUES ('Ernesto Garcia', 'egarcia@abc.com');
INSERT INTO `institulo`.`Alumno` (`nombre`, `email`) VALUES ('Katiusca Mendizaval', 'kmendizaval@abc.com');


INSERT INTO `institulo`.`Matricula` (`alumno_id`, `curso_id`) VALUES (1, 2);
INSERT INTO `institulo`.`Matricula` (`alumno_id`, `curso_id`) VALUES (2, 5);
INSERT INTO `institulo`.`Matricula` (`alumno_id`, `curso_id`) VALUES (3, 4);
INSERT INTO `institulo`.`Matricula` (`alumno_id`, `curso_id`) VALUES (4, 1);

