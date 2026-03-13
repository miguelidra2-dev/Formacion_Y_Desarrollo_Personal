package Formacion.Formacion_Y_Desarrollo.Domain;

import java.time.LocalDate;

public class Instructor extends Usuario{

    private String especialidad;
    private int aniosExperiencia;
    private String certificacion;
    private String tipoInstructor;
    private String nivelEducacion;
    private String areaFormacion;
    private double tarifaPorHora;
    private String modalidad;


    public Instructor(int idUsuario, String nombre, String apellido, String correoElectronico,
                      String telefono, String numeroDocumento, String contrasena, String rol,
                      boolean estado, LocalDate fechaCreacion, String especialidad, int aniosExperiencia,
                      String certificacion, String tipoInstructor, String nivelEducacion, String areaFormacion,
                      double tarifaPorHora, String modalidad) {
        super(idUsuario, nombre, apellido, correoElectronico, telefono, numeroDocumento, contrasena, rol, estado, fechaCreacion);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
        this.certificacion = certificacion;
        this.tipoInstructor = tipoInstructor;
        this.nivelEducacion = nivelEducacion;
        this.areaFormacion = areaFormacion;
        this.tarifaPorHora = tarifaPorHora;
        this.modalidad = modalidad;
    }

    public String getEspecialidad() {return especialidad;}
    public void setEspecialidad(String especialidad) {this.especialidad = especialidad;}

    public int getAniosExperiencia() {return aniosExperiencia;}
    public void setAniosExperiencia(int aniosExperiencia) {this.aniosExperiencia = aniosExperiencia;}

    public String getCertificacion() {return certificacion;}
    public void setCertificacion(String certificacion) {this.certificacion = certificacion;}

    public String getTipoInstructor() {return tipoInstructor;}
    public void setTipoInstructor(String tipoInstructor) {this.tipoInstructor = tipoInstructor;}

    public String getNivelEducacion() {return nivelEducacion;}
    public void setNivelEducacion(String nivelEducacion) {this.nivelEducacion = nivelEducacion;}

    public String getAreaFormacion() {return areaFormacion;}
    public void setAreaFormacion(String areaFormacion) {this.areaFormacion = areaFormacion;}

    public double getTarifaPorHora() {return tarifaPorHora;}
    public void setTarifaPorHora(double tarifaPorHora) {this.tarifaPorHora = tarifaPorHora;}

    public String getModalidad() {return modalidad;}
    public void setModalidad(String modalidad) {this.modalidad = modalidad;}

    @Override
    public String toString() {
        return "Instructor{" +
                "especialidad='" + especialidad + '\'' +
                ", aniosExperiencia=" + aniosExperiencia +
                ", certificacion='" + certificacion + '\'' +
                ", tipoInstructor='" + tipoInstructor + '\'' +
                ", nivelEducacion='" + nivelEducacion + '\'' +
                ", areaFormacion='" + areaFormacion + '\'' +
                ", tarifaPorHora=" + tarifaPorHora +
                ", modalidad='" + modalidad + '\'' +
                '}';
    }
}
