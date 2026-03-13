package Formacion.Formacion_Y_Desarrollo.Domain;

import java.time.LocalDate;

public class Empleado extends Usuario{


    private LocalDate fechaContratacion;
    private String cargo;
    private double salario;
    private Departamento departamento;
    private String tipoContrato;
    private String nivelEducacion;
    private int aniosServicio;
    private Empleado jefe;

    public Empleado(int idUsuario, String nombre, String apellido, String correoElectronico,
                    String telefono, String numeroDocumento, String contrasena, String rol, boolean estado,
                    LocalDate fechaCreacion, LocalDate fechaContratacion, String cargo, double salario,
                    Departamento departamento, String tipoContrato, String nivelEducacion,
                    int aniosServicio, Empleado jefe) {
        super(idUsuario, nombre, apellido, correoElectronico, telefono, numeroDocumento, contrasena, rol, estado, fechaCreacion);
        this.fechaContratacion = fechaContratacion;
        this.cargo = cargo;
        this.salario = salario;
        this.departamento = departamento;
        this.tipoContrato = tipoContrato;
        this.nivelEducacion = nivelEducacion;
        this.aniosServicio = aniosServicio;
        this.jefe = jefe;
    }

    public LocalDate getFechaContratacion() {return fechaContratacion;}
    public void setFechaContratacion(LocalDate fechaContratacion) {this.fechaContratacion = fechaContratacion;}

    public String getCargo() {return cargo;}
    public void setCargo(String cargo) {this.cargo = cargo;}

    public double getSalario() {return salario;}
    public void setSalario(double salario) {this.salario = salario;}

    public Departamento getDepartamento() {return departamento;}
    public void setDepartamento(Departamento departamento) {this.departamento = departamento;}

    public String getTipoContrato() {return tipoContrato;}
    public void setTipoContrato(String tipoContrato) {this.tipoContrato = tipoContrato;}

    public String getNivelEducacion() {return nivelEducacion;}
    public void setNivelEducacion(String nivelEducacion) {this.nivelEducacion = nivelEducacion;}

    public int getAniosServicio() {return aniosServicio;}
    public void setAniosServicio(int aniosServicio) {this.aniosServicio = aniosServicio;}

    public Empleado getJefe() {return jefe;}
    public void setJefe(Empleado jefe) {this.jefe = jefe;}

    @Override
    public String toString() {
        return "Empleado{" +
                "fechaContratacion=" + fechaContratacion +
                ", cargo='" + cargo + '\'' +
                ", salario=" + salario +
                ", departamento=" + departamento +
                ", tipoContrato='" + tipoContrato + '\'' +
                ", nivelEducacion='" + nivelEducacion + '\'' +
                ", aniosServicio=" + aniosServicio +
                ", jefe=" + jefe +
                '}';
    }
}
