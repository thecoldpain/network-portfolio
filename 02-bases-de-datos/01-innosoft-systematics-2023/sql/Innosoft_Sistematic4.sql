-- phpMyAdmin SQL Dump
-- version 4.9.5deb2
-- https://www.phpmyadmin.net/
--
-- Servidor: localhost:3306
-- Tiempo de generación: 20-10-2023 a las 19:51:32
-- Versión del servidor: 8.0.34-0ubuntu0.20.04.1
-- Versión de PHP: 7.4.3-4ubuntu2.19

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
SET AUTOCOMMIT = 0;
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `Innosoft_Sistematic`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `asigna`
--

CREATE TABLE `asigna` (
  `matricula` varchar(8) COLLATE utf8mb4_general_ci NOT NULL,
  `Id_Sucursal` int NOT NULL,
  `Id_Zona` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `caja`
--

CREATE TABLE `caja` (
  `Id_Caja` int NOT NULL,
  `fecha_elaboracion` datetime NOT NULL,
  `fecha_vencimiento` datetime NOT NULL,
  `Id_Pedido` int NOT NULL,
  `Id_Menu` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `caja`
--

INSERT INTO `caja` (`Id_Caja`, `fecha_elaboracion`, `fecha_vencimiento`, `Id_Pedido`, `Id_Menu`) VALUES
(1, '2023-09-13 00:00:00', '2023-12-12 00:00:00', 0, 0),
(2, '2023-09-13 00:00:00', '2023-12-27 00:00:00', 0, 0),
(3, '2023-09-13 23:14:09', '2023-10-25 00:00:00', 0, 0),
(200, '2023-10-18 00:00:00', '2023-11-12 00:00:00', 10, 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `caja/sucursal`
--

CREATE TABLE `caja/sucursal` (
  `Id_Caja` int NOT NULL,
  `Id_Sucursal` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `cliente`
--

CREATE TABLE `cliente` (
  `Id_Cliente` int NOT NULL,
  `Mail` varchar(20) COLLATE utf8mb4_general_ci NOT NULL,
  `Tel` int NOT NULL,
  `Id_Zona` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `cliente`
--

INSERT INTO `cliente` (`Id_Cliente`, `Mail`, `Tel`, `Id_Zona`) VALUES
(20, 'asd@charld.com', 9342211, 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `conforma`
--

CREATE TABLE `conforma` (
  `Id_Vianda` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `dieta`
--

CREATE TABLE `dieta` (
  `Id_Dieta` int NOT NULL,
  `tipo dieta` varchar(20) COLLATE utf8mb4_general_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `dieta`
--

INSERT INTO `dieta` (`Id_Dieta`, `tipo dieta`) VALUES
(1, 'Vegana'),
(2, 'Vegetariana'),
(3, 'Celiaca'),
(4, 'Ovolactovegetariana'),
(5, 'Ovovegetariana'),
(6, 'baja calorías');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `dieta/menu`
--

CREATE TABLE `dieta/menu` (
  `Id_Dieta` int NOT NULL,
  `Id_Menu` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `empresa`
--

CREATE TABLE `empresa` (
  `Id_Cliente` int NOT NULL,
  `Rut` int NOT NULL,
  `Nombre fant` varchar(20) COLLATE utf8mb4_general_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `envasa`
--

CREATE TABLE `envasa` (
  `Id_Caja` int NOT NULL,
  `Id_Menu` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `envasa`
--

INSERT INTO `envasa` (`Id_Caja`, `Id_Menu`) VALUES
(1, 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `estado/pedido`
--

CREATE TABLE `estado/pedido` (
  `Id_Cliente` int NOT NULL,
  `Id_Pedido` int NOT NULL,
  `Id_Estado p` int NOT NULL,
  `Id_Caja` int NOT NULL,
  `Id_Estado m` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `estados de m`
--

CREATE TABLE `estados de m` (
  `Id_Estado m` int NOT NULL,
  `tipo de estado` varchar(20) COLLATE utf8mb4_general_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `estados de m`
--

INSERT INTO `estados de m` (`Id_Estado m`, `tipo de estado`) VALUES
(1, 'solicitado'),
(2, 'En stock'),
(3, 'En producción'),
(4, 'Envasado'),
(5, 'Entregado'),
(6, 'Devuelto'),
(7, 'Desechado');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `estados_pedido`
--

CREATE TABLE `estados_pedido` (
  `estado` varchar(20) COLLATE utf8mb4_general_ci NOT NULL,
  `Id_Estado p` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `estados_pedido`
--

INSERT INTO `estados_pedido` (`estado`, `Id_Estado p`) VALUES
('solicitado', 1),
('confirmado', 2),
('enviado', 3),
('entregado', 4),
('rechazado', 5);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `idcliente_barrio`
--

CREATE TABLE `idcliente_barrio` (
  `Id_Cliente` int NOT NULL,
  `Id_Barrio` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `menu`
--

CREATE TABLE `menu` (
  `Id_Menu` int NOT NULL,
  `tipo_menu` varchar(20) COLLATE utf8mb4_general_ci NOT NULL,
  `nombre` varchar(20) COLLATE utf8mb4_general_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `menu`
--

INSERT INTO `menu` (`Id_Menu`, `tipo_menu`, `nombre`) VALUES
(1, 'Semanal', 'Anticarne'),
(2, 'Mensual', 'Menu 33'),
(3, 'Quincenal', 'Sin harina'),
(4, 'Mensual', 'Solo verdura'),
(5, 'Semanal', 'Con sal y salsa'),
(6, 'Quincenal', 'Menos sal mas vida'),
(7, 'Semanal', 'Solo huevo');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `m pasa por`
--

CREATE TABLE `m pasa por` (
  `Id_Estado m` int NOT NULL,
  `Id_Caja` int NOT NULL,
  `fecha_inicio` date NOT NULL,
  `fecha_fin` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `ofrece`
--

CREATE TABLE `ofrece` (
  `Id_Vianda` int NOT NULL,
  `Id_Menu` int NOT NULL,
  `Id_Sucursal` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pedido`
--

CREATE TABLE `pedido` (
  `Id_Pedido` int NOT NULL,
  `fecha_solicitud_pedido` date NOT NULL,
  `ID_Cliente` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `pedido`
--

INSERT INTO `pedido` (`Id_Pedido`, `fecha_solicitud_pedido`, `ID_Cliente`) VALUES
(1, '2023-07-16', 0),
(2, '2023-08-05', 0),
(3, '2023-08-05', 0),
(4, '2023-08-01', 0),
(5, '2023-08-30', 0),
(6, '2023-08-21', 0),
(7, '2023-09-18', 0),
(8, '2023-08-19', 0),
(9, '2023-08-08', 0),
(10, '2023-10-18', 20),
(11, '2023-10-18', 0);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `persona`
--

CREATE TABLE `persona` (
  `Id_Cliente` int NOT NULL,
  `CI` int NOT NULL,
  `Primer_nombre` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `Primer_apellido` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL,
  `Segundo_apellido` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `persona`
--

INSERT INTO `persona` (`Id_Cliente`, `CI`, `Primer_nombre`, `Primer_apellido`, `Segundo_apellido`) VALUES
(1, 41234567, 'Jose', 'Ramirez', 'joanico'),
(2, 47273129, 'raul', 'pontevedra', 'marino'),
(3, 41234568, 'anibal', 'serrillos', 'suarez'),
(4, 41234569, 'martin', 'schophenhauer', 'mills'),
(5, 41234564, 'sandro', 'america', 'lagos'),
(6, 41234565, 'roberto', 'carlos', 'de los santos'),
(7, 41234566, 'javier', 'guichon', 'barboza'),
(8, 41234563, 'ivan', 'romanoff', 'ivannov'),
(9, 41234562, 'carlos', 'pedrera', 'eternal'),
(10, 41234561, 'edson', 'arandes', 'do nacimento'),
(11, 41234560, 'sofocles', 'hipartia', 'ronaldo'),
(12, 41234578, 'pedro', 'amoura', 'seneca'),
(13, 41234579, 'adan', 'lagos', 'castellanos'),
(14, 41234576, 'damian', 'puerto', 'santino'),
(15, 41234573, 'esteban', 'da costa', 'romelios'),
(16, 41234572, 'fabian', 'romero', 'avalo'),
(17, 41234571, 'santiago', 'correa', 'andino'),
(18, 41234570, 'rodrigo', 'albanueva', 'martinez'),
(19, 41234584, 'armando', 'rodriguez', 'santillan'),
(20, 41234590, 'hernan', 'cortez', 'villanueva');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `pertenece`
--

CREATE TABLE `pertenece` (
  `Id_dieta` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `p pasa por`
--

CREATE TABLE `p pasa por` (
  `Id_Estado p` int NOT NULL,
  `Id_Pedido` int NOT NULL,
  `fecha_solicitud` date NOT NULL,
  `fecha_entrega` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `s pertenece`
--

CREATE TABLE `s pertenece` (
  `Id_Zona` int NOT NULL,
  `Id_Sucursal` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `stock`
--

CREATE TABLE `stock` (
  `Id_Menu` int NOT NULL,
  `stock_actual` int NOT NULL,
  `stock_minimo` int NOT NULL,
  `stock_maximo` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `stock`
--

INSERT INTO `stock` (`Id_Menu`, `stock_actual`, `stock_minimo`, `stock_maximo`) VALUES
(1, 12, 5, 20),
(2, 18, 5, 20);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `sucursal`
--

CREATE TABLE `sucursal` (
  `nombre` varchar(20) COLLATE utf8mb4_general_ci NOT NULL,
  `Id_Sucursal` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `vehiculo`
--

CREATE TABLE `vehiculo` (
  `matricula` varchar(8) COLLATE utf8mb4_general_ci NOT NULL,
  `capacidad` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `vianda`
--

CREATE TABLE `vianda` (
  `nombre` varchar(50) COLLATE utf8mb4_general_ci NOT NULL,
  `Id_Vianda` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `vianda`
--

INSERT INTO `vianda` (`nombre`, `Id_Vianda`) VALUES
('Hamburguesa de carne con puré de papas', 1),
('Solomillo al jerez con boniatos escrachados', 2),
('Risotto de hongos', 3),
('Chop suey de pollo con arroz azafrán', 4),
('Arrollado de pollo con ens. de zanahoria y cebolla', 5),
('Bondiola criolla con papas a la crema', 6),
('Suprema teriyaki con papas bravas', 7),
('Suprema sinfonía con mix Pacabó', 8),
('Cerdo agridulce con arroz', 9),
('Muslo con salsa de tomate y albahaca con puré', 10),
('Albóndigas con spaghettis', 11),
('Arroz a la valenciana', 12),
('Bondiola a la salsa naranja con puré', 13),
('Cazuela de lentejas con arroz', 14),
('Suprema a la portuguesa con boniatos escrachados', 15),
('Strogonoff de pollo con arroz', 16),
('Solomillo al jerez con zanahorias glaseadas', 17),
('Suprema limón con Puré de calabaza', 18),
('Mejillones a la marinera con arroz azafrán', 19),
('Carré con ananá con puré mixto', 20),
('Sopa quema grasas', 21),
('Sopa de vegetales', 22),
('Sopa de verduras', 23),
('Sopa de tomates', 24),
('Sopa crema de remolachas', 25),
('Sopa crema de verduras', 26),
('Sopa crema de espinacas', 27),
('Sopa crema de calabaza', 28),
('Sopa de zapallitos, espinaca, zanahoria y tomate', 29),
('Sopa de morrón, calabaza, papas y brócoli', 30),
('Sopa light de pollo', 31),
('Sopa light de pescado', 32),
('sopa light de carne', 33),
('Sopa light de cerdo', 34);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `zona`
--

CREATE TABLE `zona` (
  `nombre` varchar(20) COLLATE utf8mb4_general_ci NOT NULL,
  `Id_Zona` int NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `zona`
--

INSERT INTO `zona` (`nombre`, `Id_Zona`) VALUES
('zona 1', 1),
('zona 2', 2),
('zona 3', 3),
('zona 4', 4),
('zona 5', 5),
('zona 6', 6),
('zona 7', 7);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `asigna`
--
ALTER TABLE `asigna`
  ADD PRIMARY KEY (`matricula`,`Id_Sucursal`,`Id_Zona`),
  ADD KEY `vehiculo_matricula_asigna` (`matricula`),
  ADD KEY `sucursal_Id_Sucursal_asigna` (`Id_Sucursal`),
  ADD KEY `fk_id_zona` (`Id_Zona`);

--
-- Indices de la tabla `caja`
--
ALTER TABLE `caja`
  ADD PRIMARY KEY (`Id_Caja`,`Id_Menu`);

--
-- Indices de la tabla `caja/sucursal`
--
ALTER TABLE `caja/sucursal`
  ADD PRIMARY KEY (`Id_Sucursal`),
  ADD KEY `sucursal_Id_Sucursal_caja/sucursal` (`Id_Sucursal`),
  ADD KEY `fk_caja` (`Id_Caja`);

--
-- Indices de la tabla `cliente`
--
ALTER TABLE `cliente`
  ADD PRIMARY KEY (`Id_Cliente`),
  ADD KEY `fk25` (`Id_Zona`);

--
-- Indices de la tabla `conforma`
--
ALTER TABLE `conforma`
  ADD PRIMARY KEY (`Id_Vianda`),
  ADD KEY `vianda_Id_Vianda_conforma` (`Id_Vianda`);

--
-- Indices de la tabla `dieta`
--
ALTER TABLE `dieta`
  ADD PRIMARY KEY (`Id_Dieta`);

--
-- Indices de la tabla `dieta/menu`
--
ALTER TABLE `dieta/menu`
  ADD PRIMARY KEY (`Id_Dieta`,`Id_Menu`),
  ADD KEY `fk_id_Menu1` (`Id_Menu`),
  ADD KEY `Id_Dieta` (`Id_Dieta`);

--
-- Indices de la tabla `empresa`
--
ALTER TABLE `empresa`
  ADD PRIMARY KEY (`Id_Cliente`),
  ADD KEY `Id_Cliente` (`Id_Cliente`);

--
-- Indices de la tabla `menu`
--
ALTER TABLE `menu`
  ADD PRIMARY KEY (`Id_Menu`);

--
-- Indices de la tabla `pedido`
--
ALTER TABLE `pedido`
  ADD PRIMARY KEY (`Id_Pedido`);

--
-- Indices de la tabla `persona`
--
ALTER TABLE `persona`
  ADD PRIMARY KEY (`Id_Cliente`);

--
-- Indices de la tabla `stock`
--
ALTER TABLE `stock`
  ADD PRIMARY KEY (`Id_Menu`);

--
-- Indices de la tabla `zona`
--
ALTER TABLE `zona`
  ADD PRIMARY KEY (`Id_Zona`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `caja`
--
ALTER TABLE `caja`
  MODIFY `Id_Caja` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=201;

--
-- AUTO_INCREMENT de la tabla `cliente`
--
ALTER TABLE `cliente`
  MODIFY `Id_Cliente` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT de la tabla `dieta`
--
ALTER TABLE `dieta`
  MODIFY `Id_Dieta` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT de la tabla `empresa`
--
ALTER TABLE `empresa`
  MODIFY `Id_Cliente` int NOT NULL AUTO_INCREMENT;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `cliente`
--
ALTER TABLE `cliente`
  ADD CONSTRAINT `fk25` FOREIGN KEY (`Id_Zona`) REFERENCES `zona` (`Id_Zona`) ON DELETE RESTRICT ON UPDATE RESTRICT;

--
-- Filtros para la tabla `stock`
--
ALTER TABLE `stock`
  ADD CONSTRAINT `FK20` FOREIGN KEY (`Id_Menu`) REFERENCES `menu` (`Id_Menu`) ON DELETE RESTRICT ON UPDATE RESTRICT;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
