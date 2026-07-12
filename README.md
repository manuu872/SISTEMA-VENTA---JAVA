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

## Base de datos

El acceso a datos está centralizado en `Modelo/Conexion.java`, que se conecta a una instancia
de **SQL Server** local (`jdbc:sqlserver://localhost:1433;databaseName=SistemaVentas`).

> **Nota**: la conexión no está configurada/activa en este repositorio (credenciales de
> ejemplo hardcodeadas). Para levantar la base es necesario crear el esquema `SistemaVentas`
> con las tablas `Usuarios`, `Clientes`, `Productos`, `Proveedores` y `Ventas`, y agregar el
> driver `mssql-jdbc` al classpath del proyecto.

## Cómo ejecutar

1. Abrir la carpeta del proyecto con NetBeans (proyecto Ant/Java estándar).
2. Verificar que las librerías de `librerias/librerias/` estén asociadas en el classpath
   (ya configurado en `nbproject/project.properties`).
3. Ejecutar el proyecto — el punto de entrada (`sistemaventa.SistemaVenta`) abre la ventana
   de **Login**.
