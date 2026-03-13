package Formacion.Formacion_Y_Desarrollo.Domain;

import java.time.LocalDate;
import java.util.Objects;

public class Induccion {
    private Long idInduccion;
    private Long empleadoId;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private String instructor;
    private String estado;
    private String observaciones;


    public Induccion() {}


    public Induccion(Long idInduccion, Long empleadoId, LocalDate fechaInicio,
                     LocalDate fechaFin, String instructor, String estado,
                     String observaciones) {
        this.idInduccion = idInduccion;
        this.empleadoId = empleadoId;
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.instructor = instructor;
        this.estado = estado;
        this.observaciones = observaciones;
    }

    public Long getIdInduccion() { return idInduccion; }
    public void setIdInduccion(Long idInduccion) { this.idInduccion = idInduccion; }

    public Long getEmpleadoId() { return empleadoId; }
    public void setEmpleadoId(Long empleadoId) { this.empleadoId = empleadoId; }

    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate fechaInicio) { this.fechaInicio = fechaInicio; }

    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate fechaFin) { this.fechaFin = fechaFin; }

    public String getInstructor() { return instructor; }
    public void setInstructor(String instructor) { this.instructor = instructor; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getObservaciones() { return observaciones; }
    public void setObservaciones(String observaciones) { this.observaciones = observaciones; }

    @Override
    public int hashCode() {
        return Objects.hash(idInduccion, empleadoId);
    }

    // toString
    @Override
    public String toString() {
        return "Induccion{" +
                "idInduccion=" + idInduccion +
                ", empleadoId=" + empleadoId +
                ", fechaInicio=" + fechaInicio +
                ", fechaFin=" + fechaFin +
                ", instructor='" + instructor + '\'' +
                ", estado='" + estado + '\'' +
                ", observaciones='" + observaciones + '\'' +
                '}';
    }
}