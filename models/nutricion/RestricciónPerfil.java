package com.sazon.nutricion.models;

import com.sazon.nutricion.models.helpers.TipoRestricción;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "restricciones_perfil")
public class RestricciónPerfil {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo", nullable = false)
    private TipoRestricción tipo;

    @Column(name = "observacion", nullable = true, length = 255)
    private String observación;

    @Column(name = "fecha_registro", nullable = false)
    private LocalDate fechaRegistro;

    public RestricciónPerfil() {
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public TipoRestricción getTipo() {
        return tipo;
    }

    public void setTipo(TipoRestricción tipo) {
        this.tipo = tipo;
    }

    public String getObservación() {
        return observación;
    }

    public void setObservación(String observación) {
        this.observación = observación;
    }

    public LocalDate getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDate fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
}