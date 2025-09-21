package com.MascotasPerdidas.entidad;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "ubicacion_reportes")
public class UbicacionReporte {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_ubicacion")
    private Long idUbicacion;

    @Column(nullable = false)
    private Double latitud;

    @Column(nullable = false)
    private Double longitud;

    @Column(name = "fecha_avistamiento", nullable = false)
    private LocalDateTime fechaAvistamiento;

    private String descripcion;

    @ManyToOne
    @JoinColumn(name = "id_mascota", referencedColumnName = "id_mascota", nullable = false)
    private Mascota mascota;

    @ManyToOne
    @JoinColumn(name = "id_usuario", referencedColumnName = "id_usuario", nullable = false)
    private Usuario usuario;

    // Constructores
    public UbicacionReporte() {
        this.fechaAvistamiento = LocalDateTime.now();
    }

    public UbicacionReporte(Double latitud, Double longitud, String descripcion, Mascota mascota, Usuario usuario) {
        this.latitud = latitud;
        this.longitud = longitud;
        this.fechaAvistamiento = LocalDateTime.now();
        this.descripcion = descripcion;
        this.mascota = mascota;
        this.usuario = usuario;
    }

    public Long getIdUbicacion() { return idUbicacion; }
    public void setIdUbicacion(Long idUbicacion) { this.idUbicacion = idUbicacion; }
    public Double getLatitud() { return latitud; }
    public void setLatitud(Double latitud) { this.latitud = latitud; }
    public Double getLongitud() { return longitud; }
    public void setLongitud(Double longitud) { this.longitud = longitud; }
    public LocalDateTime getFechaAvistamiento() { return fechaAvistamiento; }
    public void setFechaAvistamiento(LocalDateTime fechaAvistamiento) { this.fechaAvistamiento = fechaAvistamiento; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public Mascota getMascota() { return mascota; }
    public void setMascota(Mascota mascota) { this.mascota = mascota; }
    public Usuario getUsuario() { return usuario; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }

    @Override
    public String toString() {
        return "UbicacionReporte{" +
                "idUbicacion=" + idUbicacion +
                ", latitud=" + latitud +
                ", longitud=" + longitud +
                ", mascota=" + (mascota != null ? mascota.getNombre() : "N/A") +
                ", usuario=" + (usuario != null ? usuario.getNombre() : "N/A") +
                '}';
    }
}
