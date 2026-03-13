package Formacion.Formacion_Y_Desarrollo.Domain;

import java.util.Date;

public class Inscripcion {
    private int enrollmentId;
    private int employeeId;
    private int courseId;
    private Date enrollmentDate;
    private String status;

    public Inscripcion() {}

    public Inscripcion(int enrollmentId, int employeeId, int courseId, Date enrollmentDate, String status) {
        this.enrollmentId = enrollmentId;
        this.employeeId = employeeId;
        this.courseId = courseId;
        this.enrollmentDate = enrollmentDate;
        this.status = status;
    }

    public int getEnrollmentId() { return enrollmentId; }
    public void setEnrollmentId(int enrollmentId) { this.enrollmentId = enrollmentId; }

    public int getEmployeeId() { return employeeId; }
    public void setEmployeeId(int employeeId) { this.employeeId = employeeId; }

    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }

    public Date getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(Date enrollmentDate) { this.enrollmentDate = enrollmentDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public void cancelEnrollment() {}
    public void confirmEnrollment() {}

    @Override
    public String toString() {
        return "Inscripcion{" +
                "enrollmentId=" + enrollmentId +
                ", employeeId=" + employeeId +
                ", courseId=" + courseId +
                ", enrollmentDate=" + enrollmentDate +
                ", status='" + status + '\'' +
                '}';
    }
}