package Formacion.Formacion_Y_Desarrollo.Domain;

import java.util.Date;

public class Inscripcion {
    private int idInscripcion;
    private int idEmpleado;
    private int idCurso;
    private Date fechaInscripcion;
    private String estado;

    public Inscripcion() {}

    public Inscripcion(int idInscripcion, int idEmpleado, int idCurso, Date fechaInscripcion, String estado){
        this.idInscripcion = idInscripcion;
        this.idEmpleado = idEmpleado;
        this.idCurso = idCurso;
        this.fechaInscripcion = fechaInscripcion;
        this.estado = estado;
    }

    public int getIdInscripcion() {
        return idInscripcion;
    }

    public void setIdInscripcion(int idInscripcion) {
        this.idInscripcion = idInscripcion;
    }

    public int getIdEmpleado() {
        return idEmpleado;
    }

    public void setIdEmpleado(int idEmpleado) {
        this.idEmpleado = idEmpleado;
    }

    public int getIdCurso() {
        return idCurso;
    }

    public void setIdCurso(int idCurso) {
        this.idCurso = idCurso;
    }

    public Date getFechaInscripcion() {
        return fechaInscripcion;
    }

    public void setFechaInscripcion(Date fechaInscripcion) {
        this.fechaInscripcion = fechaInscripcion;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void cancelarInscripcion(){}

    public void confrimarInscripcion(){}

    @Override
    public String toString() {
        return "Inscripcion{"+
                ",idInscripcion =" + idInscripcion +
                ",idEmpleado =" +idEmpleado +
                ",idCurso  =" +idCurso +
                ",fechaInscripcion = " +fechaInscripcion +
                ",estado  = " +estado +
                '}';

    }
}
