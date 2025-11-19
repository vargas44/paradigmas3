-- ============================================================================
-- SCRIPT PARA INSERTAR TIPOS DE CLIENTE DE EJEMPLO
-- ============================================================================
-- Este script inserta algunos tipos de cliente básicos en la tabla tipo_cliente
-- 
-- Ejecutar este script si la tabla tipo_cliente está vacía
-- ============================================================================

-- Insertar tipos de cliente de ejemplo
INSERT INTO public.tipo_cliente (nombre, descripcion) 
VALUES 
    ('Persona Física', 'Cliente que es una persona física'),
    ('Persona Jurídica', 'Cliente que es una empresa o sociedad'),
    ('Consumidor Final', 'Cliente que compra para consumo personal')
ON CONFLICT DO NOTHING;

-- Verificar los datos insertados
SELECT * FROM public.tipo_cliente;

-- ============================================================================
-- FIN DEL SCRIPT
-- ============================================================================

