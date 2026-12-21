INSERT INTO `Estudiante`(`CI`, `P_nom`, `S_nom`, `P_ape`, `S_ape`) VALUES ('52537263','Raul','Jose','Castro','Servilla')
INSERT INTO `Estudiante`(`CI`, `P_nom`, `S_nom`, `P_ape`, `S_ape`) VALUES ('49862731','Ernesto','Fabian','Gonzalez','Gonzalez')
INSERT INTO `Estudiante`(`CI`, `P_nom`,`P_ape`) VALUES ('52537265','Sergio','Vergara')
INSERT INTO `Estudiante`(`CI`, `P_nom`, `S_nom`, `P_ape`, `S_ape`) VALUES ('49862756','Juan','Construye','Adobo','Mescla')



INSERT INTO `CURSO`(`ID_CURSO`, `Orientacion`) VALUES ('26312','Informatica')
INSERT INTO `CURSO`(`ID_CURSO`, `Orientacion`) VALUES ('12345','Electronica')
INSERT INTO `CURSO`(`ID_CURSO`, `Orientacion`) VALUES ('12346','Electricidad')

INSERT INTO `ASISTE`(`CI`, `ID_CURSO`, `GRADO`, `ANIO`, `TURNO`) VALUES ('52537263','26312','2','2021','vespertino')
INSERT INTO `ASISTE`(`CI`, `ID_CURSO`, `GRADO`, `ANIO`, `TURNO`) VALUES ('49862731','12345','3','2021','nocturno')
INSERT INTO `ASISTE`(`CI`, `ID_CURSO`, `GRADO`, `ANIO`, `TURNO`) VALUES ('49862756','26312','2','2021','vespertino')


INSERT INTO `GRUPO_PROYECTO`(`CI_LIDER`, `CI_INTEGRANTE`, `ID`, `ANIO`, `FECHA`, `NOTA_ENTREGA_1`, `NOTA_ENTREGA_2`, `NOTA_ENTREGA_3`) VALUES ('52537263','49862756','26312','2021','2021-10-10','9','11','1')
