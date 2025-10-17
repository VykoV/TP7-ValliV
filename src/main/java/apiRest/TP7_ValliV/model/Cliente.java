package apiRest.TP7_ValliV.model;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table(name = "cliente")
public class Cliente {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
@Column (name = "id_cliente")
    private String id_cliente;
    private String nombre_empresa;
    private String nombre_contrato;
    private String cargo_contacto;
    private String direccion;
    private String telefono;
    private String fax;
    private LocalDate fecha_alta;


    public String getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(String id_cliente) {
        this.id_cliente = id_cliente;
    }

    public String getNombre_empresa() {
        return nombre_empresa;
    }

    public void setNombre_empresa(String nombre_empresa) {
        this.nombre_empresa = nombre_empresa;
    }

    public String getNombre_contrato() {
        return nombre_contrato;
    }

    public void setNombre_contrato(String nombre_contrato) {
        this.nombre_contrato = nombre_contrato;
    }

    public String getCargo_contacto() {
        return cargo_contacto;
    }

    public void setCargo_contacto(String cargo_contacto) {
        this.cargo_contacto = cargo_contacto;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getFax() {
        return fax;
    }

    public void setFax(String fax) {
        this.fax = fax;
    }

    public void setFecha_alta(LocalDate fecha_alta) {
        this.fecha_alta = fecha_alta;
    }

    public LocalDate getFecha_alta() {
        return fecha_alta;
    }

    public Cliente(String id_cliente, String nombre_empresa, String nombre_contrato, String cargo_contacto, String direccion, String telefono, String fax, LocalDate fecha_alta) {
        this.id_cliente = id_cliente;
        this.nombre_empresa = nombre_empresa;
        this.nombre_contrato = nombre_contrato;
        this.cargo_contacto = cargo_contacto;
        this.direccion = direccion;
        this.telefono = telefono;
        this.fax = fax;
        this.fecha_alta = fecha_alta;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id_cliente='" + id_cliente + '\'' +
                ", nombre_empresa='" + nombre_empresa + '\'' +
                ", nombre_contrato='" + nombre_contrato + '\'' +
                ", cargo_contacto='" + cargo_contacto + '\'' +
                ", direccion='" + direccion + '\'' +
                ", telefono='" + telefono + '\'' +
                ", fax='" + fax + '\'' +
                ", fecha_alta=" + fecha_alta +
                '}';
    }
}
