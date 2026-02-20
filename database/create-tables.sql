-- ============================================
-- Script de creación manual de tabla funcionarios
-- ============================================
-- NOTA: Normalmente NO necesitas ejecutar este script
-- Hibernate crea la tabla automáticamente con spring.jpa.hibernate.ddl-auto=update

-- Eliminar tabla si existe (CUIDADO: borra todos los datos)
-- DROP TABLE IF EXISTS funcionarios CASCADE;

-- Crear tabla funcionarios
CREATE TABLE IF NOT EXISTS funcionarios (
    id BIGSERIAL PRIMARY KEY,
    cedula VARCHAR(10) NOT NULL UNIQUE,
    nombres VARCHAR(150) NOT NULL,
    apellidos VARCHAR(150) NOT NULL,
    cargo VARCHAR(100) NOT NULL,
    estado BOOLEAN NOT NULL DEFAULT true,
    CONSTRAINT chk_cedula_length CHECK (LENGTH(cedula) = 10),
    CONSTRAINT chk_nombres_not_empty CHECK (LENGTH(TRIM(nombres)) > 0),
    CONSTRAINT chk_apellidos_not_empty CHECK (LENGTH(TRIM(apellidos)) > 0),
    CONSTRAINT chk_cargo_not_empty CHECK (LENGTH(TRIM(cargo)) > 0)
);

-- Crear índices para mejorar consultas
CREATE INDEX IF NOT EXISTS idx_funcionarios_cedula ON funcionarios(cedula);
CREATE INDEX IF NOT EXISTS idx_funcionarios_estado ON funcionarios(estado);
CREATE INDEX IF NOT EXISTS idx_funcionarios_nombres ON funcionarios(nombres);
CREATE INDEX IF NOT EXISTS idx_funcionarios_apellidos ON funcionarios(apellidos);

-- Insertar datos de prueba (opcional)
INSERT INTO funcionarios (cedula, nombres, apellidos, cargo, estado) 
VALUES 
    ('1234567890', 'Juan Carlos', 'Pérez García', 'Juez de la Corte Suprema', true),
    ('0987654321', 'María Isabel', 'González López', 'Secretaria Judicial', true),
    ('1122334455', 'Pedro Antonio', 'Martínez Ruiz', 'Fiscal General', false),
    ('5544332211', 'Ana Sofía', 'Rodríguez Sánchez', 'Mediadora', true)
ON CONFLICT (cedula) DO NOTHING;

-- Verificar que se creó correctamente
SELECT 
    COUNT(*) as total_registros,
    SUM(CASE WHEN estado = true THEN 1 ELSE 0 END) as activos,
    SUM(CASE WHEN estado = false THEN 1 ELSE 0 END) as inactivos
FROM funcionarios;

-- Ver todos los registros
SELECT * FROM funcionarios ORDER BY id;
