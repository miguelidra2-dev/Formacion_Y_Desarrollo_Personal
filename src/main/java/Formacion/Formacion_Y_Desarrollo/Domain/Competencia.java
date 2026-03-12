package Formacion.Formacion_Y_Desarrollo.Domain;

public class Competencia {

    private int idCompetencia;
    private String nombre;
    private String descripcion;
    private String nivel;
    private boolean activa;

    public Competencia(){

    }

    public Competencia(int idCompetencia, String nombre, String descripcion, String nivel, boolean activa) {
        this.idCompetencia = idCompetencia;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.nivel = nivel;
        this.activa = activa;
    }

    public int getIdCompetencia() {
        return idCompetencia;
    }

    public void setIdCompetencia(int idCompetencia) {
        this.idCompetencia = idCompetencia;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getNivel() {
        return nivel;
    }

    public void setNivel(String nivel) {
        this.nivel = nivel;
    }

    public boolean isActiva() {
        return activa;
    }

    public void setActiva(boolean activa) {
        this.activa = activa;
    }

    public void activarCompetencia(){
        this.activa = true;
    }
    public void desactivarCompetencia(){
        this.activa = false;
    }
    @Override
    public String toString() {
        return "Competencia{"+
                "idCompetencia =" + idCompetencia+
                "nombre =" + nombre +
                "descripcion =" + descripcion +
                "nivel = " + nivel +
                "activa =" + activa +
                "}";
    }

}
