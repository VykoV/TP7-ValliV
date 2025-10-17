package apiRest.TP7_ValliV.model;

import jakarta.persistence.*;

import java.time.LocalDate;
@Entity
@Table (name="empleado")
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_empleado")
    private int id_empleado;
    private String apellido;
    private String nombre;
    private String cargo;
    private String tratamiento;
    private LocalDate fecha_nacimiento;
    private LocalDate  fecha_contratacion;
    private String direccion;
    private String telefono_domicilio;
    private String notas;
    private int jefe;

    public int getJefe() {
        return jefe;
    }

    public void setJefe(int jefe) {
        this.jefe = jefe;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    public String getTelefono_domicilio() {
        return telefono_domicilio;
    }

    public void setTelefono_domicilio(String telefono_domicilio) {
        this.telefono_domicilio = telefono_domicilio;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public LocalDate getFecha_contratacion() {
        return fecha_contratacion;
    }

    public void setFecha_contratacion(LocalDate fecha_contratacion) {
        this.fecha_contratacion = fecha_contratacion;
    }

    public LocalDate getFecha_nacimiento() {
        return fecha_nacimiento;
    }

    public void setFecha_nacimiento(LocalDate fecha_nacimiento) {
        this.fecha_nacimiento = fecha_nacimiento;
    }

    public String getTratamiento() {
        return tratamiento;
    }

    public void setTratamiento(String tratamiento) {
        this.tratamiento = tratamiento;
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public int getId_empleado() {
        return id_empleado;
    }

    public void setId_empleado(int id_empleado) {
        this.id_empleado = id_empleado;
    }

    public Empleado(int id_empleado, String apellido, String nombre, String cargo, String tratamiento, LocalDate fecha_nacimiento, LocalDate fecha_contratacion, String direccion, String telefono_domicilio, String notas, int jefe) {
        this.id_empleado = id_empleado;
        this.apellido = apellido;
        this.nombre = nombre;
        this.cargo = cargo;
        this.tratamiento = tratamiento;
        this.fecha_nacimiento = fecha_nacimiento;
        this.fecha_contratacion = fecha_contratacion;
        this.direccion = direccion;
        this.telefono_domicilio = telefono_domicilio;
        this.notas = notas;
        this.jefe = jefe;
    }

    @Override
    public String toString() {
        return "Empleado{" +
                "id_empleado=" + id_empleado +
                ", apellido='" + apellido + '\'' +
                ", nombre='" + nombre + '\'' +
                ", cargo='" + cargo + '\'' +
                ", tratamiento='" + tratamiento + '\'' +
                ", fecha_nacimiento=" + fecha_nacimiento +
                ", fecha_contratacion=" + fecha_contratacion +
                ", direccion='" + direccion + '\'' +
                ", telefono_domicilio='" + telefono_domicilio + '\'' +
                ", notas='" + notas + '\'' +
                ", jefe=" + jefe +
                '}';
    }


}
