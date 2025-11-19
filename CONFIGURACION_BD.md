# Configuración de Base de Datos

## Error de Autenticación

Si estás viendo el error: **"FATAL: la autentificación password falló para el usuario «postgres»"**, necesitas configurar la contraseña correcta de PostgreSQL.

## Solución Rápida

### Opción 1: Modificar el código directamente

1. Abre el archivo: `src/ventasdao/dominio/Conexion.java`
2. Busca la línea 29 que dice:
   ```java
   private static final String DEFAULT_PASS = "admin"; // CAMBIA ESTA CONTRASEÑA
   ```
3. Cambia `"admin"` por tu contraseña de PostgreSQL, por ejemplo:
   ```java
   private static final String DEFAULT_PASS = "tu_contraseña_real";
   ```
4. Guarda el archivo y recompila el proyecto

### Opción 2: Usar archivo .env (Recomendado)

1. Crea un archivo llamado `.env` en la raíz del proyecto (mismo nivel que `build.xml`)
2. Agrega el siguiente contenido:
   ```
   DB_USER=postgres
   DB_PASSWORD=tu_contraseña_aqui
   DB_URL=jdbc:postgresql://localhost:5432/ventas
   ```
3. Reemplaza `tu_contraseña_aqui` con tu contraseña real de PostgreSQL
4. El código leerá automáticamente este archivo

## Verificar tu contraseña de PostgreSQL

Si no recuerdas tu contraseña de PostgreSQL:

1. Abre pgAdmin o la línea de comandos de PostgreSQL
2. Intenta conectarte con el usuario `postgres`
3. Si no puedes, puedes cambiar la contraseña desde pgAdmin o usando:
   ```sql
   ALTER USER postgres WITH PASSWORD 'nueva_contraseña';
   ```

## Verificar que la base de datos existe

Asegúrate de que la base de datos `ventas` existe:

```sql
CREATE DATABASE ventas;
```

Luego ejecuta el script de creación de tablas:
- `database/script_completo.sql`

