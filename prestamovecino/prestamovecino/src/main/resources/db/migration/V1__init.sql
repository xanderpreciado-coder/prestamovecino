CREATE TABLE prestamo (
    id               BIGSERIAL PRIMARY KEY,
    objeto           VARCHAR(120) NOT NULL,
    prestatario      VARCHAR(100) NOT NULL,
    estado           VARCHAR(20)  NOT NULL DEFAULT 'PRESTADO',
    fecha_prestamo   DATE         NOT NULL DEFAULT CURRENT_DATE,
    fecha_devolucion DATE,
    CONSTRAINT chk_prestamo_estado CHECK (estado IN ('PRESTADO', 'DEVUELTO'))
);

CREATE INDEX idx_prestamo_estado ON prestamo (estado);