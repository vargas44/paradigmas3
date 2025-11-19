# Diagrama de Clases - Sistema VentasDAO

## 📊 Descripción del Diagrama

Este documento describe el diagrama de clases del sistema VentasDAO, que implementa un sistema de gestión de ventas con facturación.

## 📁 Estructura del Diagrama

El diagrama está organizado en los siguientes paquetes:

### 1. **ventasdao.objetos** (Capa de Dominio)
Contiene las entidades del negocio:

- **Cliente**: Representa a los clientes del sistema
  - Relación: Asociación con `TipoCliente` (1 a 0..1)
  
- **TipoCliente**: Clasificación de clientes (Persona Física, Persona Jurídica, Consumidor Final)
  
- **Producto**: Representa los productos a vender
  - Relación: Asociación con `Categoria` (1 a 1)
  
- **Categoria**: Clasificación de productos
  
- **Factura**: Documento de venta
  - Relación: Asociación con `Cliente` (1 a 1)
  - Relación: Composición con `LineaFactura` (1 a muchos)
  
- **LineaFactura**: Detalle de cada producto en una factura
  - Relación: Asociación con `Factura` (muchos a 1)
  - Relación: Asociación con `Producto` (1 a 1)

### 2. **ventasdao.controladores** (Capa de Lógica de Negocio)
Implementa el patrón DAO (Data Access Object):

- **ICrud<T>**: Interfaz genérica que define las operaciones CRUD básicas
  - `crear(T)`: Crear nueva entidad
  - `eliminar(T)`: Eliminar entidad
  - `extraer(int)`: Obtener entidad por ID
  - `modificar(T)`: Actualizar entidad
  - `listar()`: Obtener todas las entidades

- **CategoriaControlador**: Implementa `ICrud<Categoria>`
- **ClienteControlador**: Implementa `ICrud<Cliente>`
- **ProductoControlador**: Implementa `ICrud<Producto>`
- **TipoClienteControlador**: Implementa `ICrud<TipoCliente>`
- **FacturaControlador**: Implementa `ICrud<Factura>`
  - Métodos adicionales:
    - `cargarLineasFactura()`: Carga las líneas de una factura
    - `generarNumeroFactura()`: Genera número único de factura

### 3. **ventasdao.dominio** (Capa de Acceso a Datos)
- **Conexion**: Gestiona la conexión a la base de datos PostgreSQL
  - Métodos estáticos para obtener y cerrar conexiones
  - Soporte para archivo `.env` de configuración

### 4. **ventasdao.ui** (Capa de Presentación)
- **Principal**: Ventana principal de la aplicación
  - Contiene el menú principal
  - Gestiona la apertura de las diferentes pantallas ABM

### 5. **ventasdao.ui.abm** (Pantallas de Alta, Baja y Modificación)
- **AbmCategoria**: Pantalla para gestionar categorías
- **AbmCliente**: Pantalla para gestionar clientes
- **AbmProducto**: Pantalla para gestionar productos
- **AbmTipoCliente**: Pantalla para gestionar tipos de cliente
- **AbmFactura**: Pantalla para gestionar facturas
  - Permite agregar múltiples productos
  - Calcula el total automáticamente
  - Gestiona líneas de factura

### 6. **ventasdao.ui.grilla** (Modelos de Tabla)
Todas las grillas extienden `AbstractTableModel` de Swing:

- **GrillaCategoria**: Modelo de tabla para categorías
- **GrillaCliente**: Modelo de tabla para clientes
- **GrillaProducto**: Modelo de tabla para productos
- **GrillaTipoCliente**: Modelo de tabla para tipos de cliente
- **GrillaFactura**: Modelo de tabla para facturas
- **GrillaLineaFactura**: Modelo de tabla para líneas de factura
  - Métodos especiales:
    - `agregarLinea()`: Agrega una línea a la factura
    - `eliminarLinea()`: Elimina una línea
    - `calcularTotal()`: Calcula el total de la factura

## 🔗 Relaciones Principales

### Relaciones de Asociación (Objetos)
1. **Cliente → TipoCliente**: Un cliente tiene un tipo de cliente (opcional)
2. **Producto → Categoria**: Un producto pertenece a una categoría
3. **Factura → Cliente**: Una factura está asociada a un cliente
4. **LineaFactura → Factura**: Una línea pertenece a una factura
5. **LineaFactura → Producto**: Una línea referencia un producto

### Relaciones de Implementación
- Todos los Controladores implementan la interfaz `ICrud<T>`

### Relaciones de Dependencia
- Todos los Controladores dependen de `Conexion` para acceder a la BD
- Las pantallas ABM dependen de sus respectivos Controladores
- Las pantallas ABM dependen de sus respectivas Grillas
- Las Grillas dependen de las entidades que muestran

### Relaciones de Herencia
- Todas las Grillas extienden `AbstractTableModel` (Swing)

## 🎯 Patrones de Diseño Utilizados

1. **DAO (Data Access Object)**: Los Controladores encapsulan el acceso a datos
2. **CRUD Pattern**: Interfaz genérica `ICrud<T>` para operaciones estándar
3. **Table Model Pattern**: Las Grillas implementan el patrón de modelo de tabla de Swing
4. **MVC (Modelo-Vista-Controlador)**:
   - **Modelo**: Objetos (entidades)
   - **Vista**: Pantallas ABM y Grillas
   - **Controlador**: Controladores que manejan la lógica de negocio

## 📝 Notas Importantes

- **Conexión a BD**: Todos los controladores usan `Conexion.obtenerConexion()` para obtener conexiones
- **Transacciones**: `FacturaControlador` maneja transacciones para garantizar integridad al crear facturas con múltiples líneas
- **Validaciones**: Las pantallas ABM implementan validaciones de:
  - Campos de texto: mínimo 3 caracteres
  - Campos numéricos: valores mayores a 0
  - Fechas: validación de rangos razonables

## 🔧 Cómo Visualizar el Diagrama

El diagrama está disponible en múltiples formatos:

### Archivos Disponibles:
- ✅ **`diagrama_clases.puml`** - Código fuente PlantUML (editable)
- ✅ **`diagrama_clases.png`** - Imagen PNG (657 KB) - **Listo para incluir en el TP**
- ✅ **`DiagramaClases_VentasDAO.png`** - Imagen PNG original
- ✅ **`DiagramaClases_VentasDAO.svg`** - Imagen SVG (vectorial, escalable)

### Opciones para Visualizar:

1. **Ver la imagen directamente**: Abre `diagrama_clases.png` con cualquier visor de imágenes
2. **Editar el diagrama**: Abre `diagrama_clases.puml` con:
   - **VS Code**: Instala la extensión "PlantUML"
   - **IntelliJ IDEA**: Instala el plugin "PlantUML integration"
   - **NetBeans**: Instala el plugin "PlantUML"
3. **Online**: Visita http://www.plantuml.com/plantuml/uml/ y pega el contenido del archivo `.puml`
4. **Herramientas online**: 
   - http://www.plantuml.com/plantuml/
   - https://kroki.io/

## 📊 Resumen de Clases

| Paquete | Cantidad de Clases | Descripción |
|---------|-------------------|-------------|
| objetos | 6 | Entidades del dominio |
| controladores | 6 (1 interfaz + 5 implementaciones) | Lógica de acceso a datos |
| dominio | 1 | Gestión de conexiones |
| ui | 1 | Ventana principal |
| ui.abm | 5 | Pantallas de gestión |
| ui.grilla | 6 | Modelos de tabla |

**Total: 25 clases principales**

---

**Fecha de creación**: Noviembre 2025  
**Versión del sistema**: VentasDAO v1.0

