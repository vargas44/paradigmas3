-- ============================================================================
-- SCRIPT COMPLETO DE BASE DE DATOS - VENTASDAO
-- ============================================================================
-- Nombre de la base de datos: ventas
-- 
-- Este script contiene todas las definiciones de tablas y modificaciones
-- necesarias para el proyecto VentasDAO.
-- 
-- Para crear la base de datos, ejecutar primero:
-- CREATE DATABASE ventas;
-- 
-- Luego ejecutar este script completo.
-- 
-- NOTA: Este script es idempotente, puede ejecutarse múltiples veces sin errores.
-- ============================================================================

-- ============================================================================
-- SCRIPT 01: Creación de la tabla TIPO_CLIENTE
-- (Debe crearse primero porque CLIENTES tiene foreign key hacia ella)
-- ============================================================================

CREATE TABLE IF NOT EXISTS public.tipo_cliente
(
    id serial NOT NULL,
    nombre character varying(60) NOT NULL,
    descripcion character varying(120),
    PRIMARY KEY (id)
);

-- ============================================================================
-- SCRIPT 02: Creación de la tabla CATEGORIAS
-- ============================================================================

CREATE TABLE IF NOT EXISTS public.categorias
(
    id SERIAL NOT NULL,
    denominacion character varying(60) COLLATE pg_catalog."default" NOT NULL,
    descripcion character varying(80) COLLATE pg_catalog."default",
    CONSTRAINT pk_id_categorias PRIMARY KEY (id)
);

-- ============================================================================
-- SCRIPT 03: Creación de la tabla CLIENTES
-- ============================================================================

CREATE TABLE IF NOT EXISTS public.clientes
(
    id SERIAL NOT NULL,
    nombre character varying(60) COLLATE pg_catalog."default" NOT NULL,
    cuil character varying(12) COLLATE pg_catalog."default" NOT NULL,
    razon_social character varying(60) COLLATE pg_catalog."default",
    CONSTRAINT pk_clientes_id PRIMARY KEY (id)
);

-- ============================================================================
-- SCRIPT 04: Modificación de la tabla CLIENTES
-- Agrega la columna tipo_cliente_id y la foreign key
-- ============================================================================

DO $$ 
BEGIN
    -- Agregar columna tipo_cliente_id si no existe
    IF NOT EXISTS (
        SELECT 1 FROM information_schema.columns 
        WHERE table_schema = 'public' 
        AND table_name = 'clientes' 
        AND column_name = 'tipo_cliente_id'
    ) THEN
        ALTER TABLE public.clientes
            ADD COLUMN tipo_cliente_id integer;
    END IF;
    
    -- Agregar constraint si no existe
    IF NOT EXISTS (
        SELECT 1 FROM information_schema.table_constraints 
        WHERE constraint_schema = 'public' 
        AND constraint_name = 'fk_tipo_cliente'
    ) THEN
        ALTER TABLE public.clientes
            ADD CONSTRAINT fk_tipo_cliente FOREIGN KEY (tipo_cliente_id)
            REFERENCES public.tipo_cliente (id) MATCH SIMPLE
            ON UPDATE NO ACTION
            ON DELETE NO ACTION
            NOT VALID;
    END IF;
    
    -- Nota: No se hace NOT NULL automáticamente para evitar errores si hay datos existentes
    -- Si necesitas hacer la columna NOT NULL, actualiza primero los registros existentes
END $$;

-- ============================================================================
-- SCRIPT 05: Modificación adicional de la tabla CLIENTES
-- Agrega las columnas apellido y fecha_nacimiento
-- ============================================================================

DO $$ 
BEGIN
    -- Agregar columna apellido si no existe
    IF NOT EXISTS (
        SELECT 1 FROM information_schema.columns 
        WHERE table_schema = 'public' 
        AND table_name = 'clientes' 
        AND column_name = 'apellido'
    ) THEN
        ALTER TABLE public.clientes
            ADD COLUMN apellido character varying(60) COLLATE pg_catalog."default";
    END IF;
    
    -- Agregar columna fecha_nacimiento si no existe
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
-- SCRIPT 06: Creación de la tabla PRODUCTOS
-- ============================================================================

CREATE TABLE IF NOT EXISTS public.productos
(
    id serial NOT NULL,
    categoria_id integer NOT NULL,
    nombre character varying(128) COLLATE pg_catalog."default" NOT NULL,
    stock_minimo double precision,
    stock_maximo double precision,
    precio double precision NOT NULL,
    descripcion character varying(60) COLLATE pg_catalog."default",
    fecha_creacion date NOT NULL,
    CONSTRAINT productos_pkey PRIMARY KEY (id),
    CONSTRAINT fk_categoria_id FOREIGN KEY (categoria_id)
        REFERENCES public.categorias (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
        NOT VALID
);

-- ============================================================================
-- SCRIPT 07: Creación de la tabla FACTURAS
-- ============================================================================

CREATE TABLE IF NOT EXISTS public.facturas
(
    id serial NOT NULL,
    numero_factura character varying(20) COLLATE pg_catalog."default" NOT NULL,
    cliente_id integer NOT NULL,
    fecha_generacion date NOT NULL,
    forma_pago character varying(20) COLLATE pg_catalog."default" NOT NULL,
    total double precision NOT NULL,
    observaciones character varying(255) COLLATE pg_catalog."default",
    CONSTRAINT facturas_pkey PRIMARY KEY (id),
    CONSTRAINT facturas_numero_factura_key UNIQUE (numero_factura),
    CONSTRAINT fk_factura_cliente FOREIGN KEY (cliente_id)
        REFERENCES public.clientes (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
        NOT VALID
);

-- ============================================================================
-- SCRIPT 08: Creación de la tabla LINEA_FACTURA
-- ============================================================================

CREATE TABLE IF NOT EXISTS public.linea_factura
(
    id serial NOT NULL,
    factura_id integer NOT NULL,
    producto_id integer NOT NULL,
    cantidad double precision NOT NULL,
    precio_unitario double precision NOT NULL,
    subtotal double precision NOT NULL,
    CONSTRAINT linea_factura_pkey PRIMARY KEY (id),
    CONSTRAINT fk_linea_factura FOREIGN KEY (factura_id)
        REFERENCES public.facturas (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE CASCADE
        NOT VALID,
    CONSTRAINT fk_linea_producto FOREIGN KEY (producto_id)
        REFERENCES public.productos (id) MATCH SIMPLE
        ON UPDATE NO ACTION
        ON DELETE NO ACTION
        NOT VALID
);

-- ============================================================================
-- SCRIPT 09: Inserción de datos iniciales
-- ============================================================================
-- Insertar tipos de cliente básicos si no existen
-- ============================================================================

DO $$ 
BEGIN
    -- Insertar Persona Física si no existe
    IF NOT EXISTS (SELECT 1 FROM public.tipo_cliente WHERE nombre = 'Persona Física') THEN
        INSERT INTO public.tipo_cliente (nombre, descripcion) 
        VALUES ('Persona Física', 'Cliente que es una persona física');
    END IF;
    
    -- Insertar Persona Jurídica si no existe
    IF NOT EXISTS (SELECT 1 FROM public.tipo_cliente WHERE nombre = 'Persona Jurídica') THEN
        INSERT INTO public.tipo_cliente (nombre, descripcion) 
        VALUES ('Persona Jurídica', 'Cliente que es una empresa o sociedad');
    END IF;
    
    -- Insertar Consumidor Final si no existe
    IF NOT EXISTS (SELECT 1 FROM public.tipo_cliente WHERE nombre = 'Consumidor Final') THEN
        INSERT INTO public.tipo_cliente (nombre, descripcion) 
        VALUES ('Consumidor Final', 'Cliente que compra para consumo personal');
    END IF;
END $$;

-- ============================================================================
-- FIN DEL SCRIPT
-- ============================================================================

