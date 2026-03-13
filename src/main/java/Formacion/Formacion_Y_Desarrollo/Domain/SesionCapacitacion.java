package Formacion.Formacion_Y_Desarrollo.Domain;

import java.util.Date;

public class SesionCapacitacion {

    private int idSesion;
    private String tema;
    private Date fecha;
    private int duracion;

    public SesionCapacitacion() {
    }

    public SesionCapacitacion(int idSesion, String tema, Date fecha, int duracion) {
        this.idSesion = idSesion;
        this.tema = tema;
        this.fecha = fecha;
        this.duracion = duracion;
    }

    public int getIdSesion() {
        return idSesion;
    }

    public void setIdSesion(int idSesion) {
        this.idSesion = idSesion;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public int getDuracion() {
        return duracion;
    }

    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
}