-- ============================================================================
-- SCRIPT PARA CREAR TABLAS DE FACTURAS
-- Ejecutar solo si las tablas facturas y linea_factura no existen
-- ============================================================================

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

