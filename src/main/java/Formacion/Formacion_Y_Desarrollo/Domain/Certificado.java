package Formacion.Formacion_Y_Desarrollo.Domain;

import java.time.LocalDate;
import java.util.Objects;

public class Certificado {
    private Long idCertificado;
    private Long empleadoId;
    private Long capacitacionId;
    private LocalDate fechaEmision;
    private String codigoVerificacion;
    private String estado;
    private String firmaDigital;
    private String urlDocumento;


    public Certificado() {}


    public Certificado(Long idCertificado, Long empleadoId, Long capacitacionId,
                       LocalDate fechaEmision, String codigoVerificacion,
                       String estado, String firmaDigital, String urlDocumento) {
        this.idCertificado = idCertificado;
        this.empleadoId = empleadoId;
        this.capacitacionId = capacitacionId;
        this.fechaEmision = fechaEmision;
        this.codigoVerificacion = codigoVerificacion;
        this.estado = estado;
        this.firmaDigital = firmaDigital;
        this.urlDocumento = urlDocumento;
    }

    public Long getIdCertificado() { return idCertificado; }
    public void setIdCertificado(Long idCertificado) { this.idCertificado = idCertificado; }

    public Long getEmpleadoId() { return empleadoId; }
    public void setEmpleadoId(Long empleadoId) { this.empleadoId = empleadoId; }

    public Long getCapacitacionId() { return capacitacionId; }
    public void setCapacitacionId(Long capacitacionId) { this.capacitacionId = capacitacionId; }

    public LocalDate getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDate fechaEmision) { this.fechaEmision = fechaEmision; }

    public String getCodigoVerificacion() { return codigoVerificacion; }
    public void setCodigoVerificacion(String codigoVerificacion) { this.codigoVerificacion = codigoVerificacion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getFirmaDigital() { return firmaDigital; }
    public void setFirmaDigital(String firmaDigital) { this.firmaDigital = firmaDigital; }

    public String getUrlDocumento() { return urlDocumento; }
    public void setUrlDocumento(String urlDocumento) { this.urlDocumento = urlDocumento; }


    @Override
    public int hashCode() {
        return Objects.hash(idCertificado, codigoVerificacion);
    }

    // toString
    @Override
    public String toString() {
        return "Certificado{" +
                "idCertificado=" + idCertificado +
                ", empleadoId=" + empleadoId +
                ", capacitacionId=" + capacitacionId +
                ", fechaEmision=" + fechaEmision +
                ", codigoVerificacion='" + codigoVerificacion + '\'' +
                ", estado='" + estado + '\'' +
                ", firmaDigital='" + firmaDigital + '\'' +
                ", urlDocumento='" + urlDocumento + '\'' +
                '}';
    }
}