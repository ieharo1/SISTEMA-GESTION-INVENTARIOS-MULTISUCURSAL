CREATE TABLE sucursal (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(255),
    direccion VARCHAR(255),
    telefono VARCHAR(255)
);

CREATE TABLE producto (
    id BIGSERIAL PRIMARY KEY,
    nombre VARCHAR(255),
    descripcion VARCHAR(255),
    precio NUMERIC(12,2),
    stock INT,
    categoria_id BIGINT,
    proveedor_id BIGINT,
    sku VARCHAR(255),
    imei_serial VARCHAR(255)
);

CREATE TABLE inventario (
    id BIGSERIAL PRIMARY KEY,
    sucursal_id BIGINT,
    producto_id BIGINT,
    stock INT,
    minimo INT
);

CREATE TABLE transferencia (
    id BIGSERIAL PRIMARY KEY,
    origen_id BIGINT,
    destino_id BIGINT,
    fecha TIMESTAMP,
    estado VARCHAR(255),
    observacion VARCHAR(255)
);

CREATE TABLE venta (
    id BIGSERIAL PRIMARY KEY,
    cliente_id BIGINT,
    fecha TIMESTAMP,
    total NUMERIC(12,2),
    estado VARCHAR(255)
);

CREATE TABLE venta_detalle (
    id BIGSERIAL PRIMARY KEY,
    venta_id BIGINT,
    producto_id BIGINT,
    cantidad INT,
    precio_unitario NUMERIC(12,2),
    subtotal NUMERIC(12,2)
);

CREATE TABLE usuario (
    id BIGSERIAL PRIMARY KEY,
    username VARCHAR(255) UNIQUE,
    password VARCHAR(255),
    role VARCHAR(255),
    enabled BOOLEAN
);
