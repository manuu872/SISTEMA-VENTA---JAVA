# Sistema de Ventas (Java / NetBeans / Swing)

Aplicación de escritorio para la gestión de ventas de un comercio, desarrollada en Java con
Swing (GUI Builder de NetBeans) y Ant como sistema de build.

## Funcionalidades

- **Login y roles de usuario**: acceso mediante correo y contraseña, con roles (por ejemplo
  Administrador / Asistente) que habilitan o deshabilitan pestañas del sistema según permisos.
- **Registro de usuarios**: alta de nuevas cuentas y cambio de contraseña.
- **Gestión de clientes**: alta, baja, modificación y listado (búsqueda por DNI).
- **Gestión de productos**: alta, baja, modificación, listado y control de stock.
- **Gestión de proveedores**: alta, baja, modificación y listado.
- **Registro de ventas**: carga de una nueva venta, cálculo de totales y generación
  automática de la factura en **PDF** (vía iText).
- **Reportes**: listado histórico de ventas y gráfico de torta (JFreeChart) de ventas por fecha.

## Estructura del proyecto

```
src/
├── Modelo/       # Entidades y DAOs (Cliente, Producto, Proveedor, login) — acceso a datos
├── Vista/        # Ventanas Swing: Login, Registro, Sistema (pantalla principal con pestañas)
├── sistemaventa/ # Punto de entrada (main)
├── TestConexion/ # Clase auxiliar para probar la conexión a la base de datos
└── Img/          # Recursos gráficos (íconos, logos)
librerias/        # Dependencias de terceros (iText, JFreeChart, JCalendar, AbsoluteLayout, etc.)
```

## Tecnologías

- Java 8
- Swing + NetBeans GUI Builder (AbsoluteLayout)
- Apache Ant (build)
- iText 5 (generación de PDF)
- JFreeChart (gráficos)
- JCalendar (selector de fechas)
- JDBC — SQL Server (driver no incluido en el repo; ver sección de base de datos)




