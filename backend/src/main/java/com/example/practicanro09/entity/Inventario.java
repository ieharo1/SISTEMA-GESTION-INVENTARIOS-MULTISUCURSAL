package com.example.practicanro09.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "inventario")
public class Inventario {
    @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private Long sucursalId;
private Long productoId;
private Integer stock;
private Integer minimo;

    public Long getId() { return id; }
public void setId(Long id) { this.id = id; }

public Long getSucursalId() { return sucursalId; }
public void setSucursalId(Long sucursalId) { this.sucursalId = sucursalId; }

public Long getProductoId() { return productoId; }
public void setProductoId(Long productoId) { this.productoId = productoId; }

public Integer getStock() { return stock; }
public void setStock(Integer stock) { this.stock = stock; }

public Integer getMinimo() { return minimo; }
public void setMinimo(Integer minimo) { this.minimo = minimo; }
}
