package com.mycompany.despachodeabogados.logica;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.OneToOne;

@Entity
public class Cliente implements Serializable {
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id_cliente;
    private String nombre;
    private String apellido;
    private String dni;
    private String cuil;
    private String cuit;
    private String telefono;
    private String domicilio;
    private String empresa;
    @OneToOne
    private Abogado unAbogado;

    public Cliente() {
    }

    public Cliente(int id_cliente, String nombre, String apellido, String dni, String cuil, String cuit, String telefono, String domicilio, String empresa, Abogado unAbogado) {
        this.id_cliente = id_cliente;
        this.nombre = nombre;
        this.apellido = apellido;
        this.dni = dni;
        this.cuil = cuil;
        this.cuit = cuit;
        this.telefono = telefono;
        this.domicilio = domicilio;
        this.empresa = empresa;
        this.unAbogado = unAbogado;
    }

    public int getId_cliente() {
        return id_cliente;
    }

    public void setId_cliente(int id_cliente) {
        this.id_cliente = id_cliente;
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

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getCuil() {
        return cuil;
    }

    public void setCuil(String cuil) {
        this.cuil = cuil;
    }

    public String getCuit() {
        return cuit;
    }

    public void setCuit(String cuit) {
        this.cuit = cuit;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public Abogado getUnAbogado() {
        return unAbogado;
    }

    public void setUnAbogado(Abogado unAbogado) {
        this.unAbogado = unAbogado;
    }
    
    
     
}
