package com.mycompany.despachodeabogados.logica;

import java.io.Serializable;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;

@Entity
public class Abogado implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private int id_abogado;
    private String nombre;
    private String celAbogado;  

    public Abogado() {
    }

    public Abogado(int id_abogado, String nombre, String celAbogado) {
        this.id_abogado = id_abogado;
        this.nombre = nombre;
        this.celAbogado = celAbogado;
    }

    public int getId_abogado() {
        return id_abogado;
    }

    public void setId_abogado(int id_abogado) {
        this.id_abogado = id_abogado;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCelAbogado() {
        return celAbogado;
    }

    public void setCelAbogado(String celAbogado) {
        this.celAbogado = celAbogado;
    }
    
    
    
}
