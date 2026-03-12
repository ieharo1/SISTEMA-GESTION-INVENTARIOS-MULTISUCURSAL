package com.example.practicanro09.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transferencia")
public class Transferencia {
    @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long id;
private Long origenId;
private Long destinoId;
private LocalDateTime fecha;
private String estado;
private String observacion;

    public Long getId() { return id; }
public void setId(Long id) { this.id = id; }

public Long getOrigenId() { return origenId; }
public void setOrigenId(Long origenId) { this.origenId = origenId; }

public Long getDestinoId() { return destinoId; }
public void setDestinoId(Long destinoId) { this.destinoId = destinoId; }

public LocalDateTime getFecha() { return fecha; }
public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

public String getEstado() { return estado; }
public void setEstado(String estado) { this.estado = estado; }

public String getObservacion() { return observacion; }
public void setObservacion(String observacion) { this.observacion = observacion; }
}
