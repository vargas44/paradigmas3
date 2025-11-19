-- ============================================================================
-- SCRIPT PARA AGREGAR COLUMNAS FALTANTES A LA TABLA CLIENTES
-- ============================================================================
-- Este script agrega las columnas 'apellido' y 'fecha_nacimiento' 
-- a la tabla clientes si no existen.
-- 
-- Ejecutar este script si la base de datos ya fue creada con los scripts anteriores
-- y necesitas agregar estas columnas.
-- ============================================================================

-- Agregar columna apellido si no existe
DO $$ 
BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM information_schema.columns 
        WHERE table_schema = 'public' 
        AND table_name = 'clientes' 
        AND column_name = 'apellido'
    ) THEN
        ALTER TABLE public.clientes
            ADD COLUMN apellido character varying(60) COLLATE pg_catalog."default";
    END IF;
END $$;

-- Agregar columna fecha_nacimiento si no existe
DO $$ 
BEGIN
    IF NOT EXISTS (
        SELECT 1 FROM information_schema.columns 
        WHERE table_schema = 'public' 
        AND table_name = 'clientes' 
        AND column_name = 'fecha_nacimiento'
    ) THEN
        ALTER TABLE public.clientes
            ADD COLUMN fecha_nacimiento date;
    END IF;
END $$;

-- ============================================================================
-- FIN DEL SCRIPT
-- ============================================================================

