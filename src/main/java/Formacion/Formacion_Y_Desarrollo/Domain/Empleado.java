package Formacion.Formacion_Y_Desarrollo.Domain;

import java.time.LocalDate;

public class Empleado extends Usuario {

    private LocalDate hireDate;
    private String position;
    private double salary;
    private Departamento departamento; // stays as is
    private String contractType;
    private String educationLevel;
    private int yearsOfService;
    private Empleado manager;


    public Empleado(int userId, String firstName, String lastName, String email,
                    String phone, String documentNumber, String password, String role, boolean status,
                    LocalDate creationDate, LocalDate hireDate, String position, double salary,
                    Departamento departamento, String contractType, String educationLevel,
                    int yearsOfService, Empleado manager) {
        super(userId, firstName, lastName, email, phone, documentNumber, password, role, status, creationDate);
        this.hireDate = hireDate;
        this.position = position;
        this.salary = salary;
        this.departamento = departamento;
        this.contractType = contractType;
        this.educationLevel = educationLevel;
        this.yearsOfService = yearsOfService;
        this.manager = manager;
    }


    public LocalDate getHireDate() { return hireDate; }
    public void setHireDate(LocalDate hireDate) { this.hireDate = hireDate; }

    public String getPosition() { return position; }
    public void setPosition(String position) { this.position = position; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public Departamento getDepartamento() { return departamento; }
    public void setDepartamento(Departamento departamento) { this.departamento = departamento; }

    public String getContractType() { return contractType; }
    public void setContractType(String contractType) { this.contractType = contractType; }

    public String getEducationLevel() { return educationLevel; }
    public void setEducationLevel(String educationLevel) { this.educationLevel = educationLevel; }

    public int getYearsOfService() { return yearsOfService; }
    public void setYearsOfService(int yearsOfService) { this.yearsOfService = yearsOfService; }

    public Empleado getManager() { return manager; }
    public void setManager(Empleado manager) { this.manager = manager; }

    // toString
    @Override
    public String toString() {
        return "Empleado{" +
                "hireDate=" + hireDate +
                ", position='" + position + '\'' +
                ", salary=" + salary +
                ", departamento=" + departamento +
                ", contractType='" + contractType + '\'' +
                ", educationLevel='" + educationLevel + '\'' +
                ", yearsOfService=" + yearsOfService +
                ", manager=" + manager +
                '}';
    }
}