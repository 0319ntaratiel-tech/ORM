package com.act1.entitys;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity 
@Table (name="roles")
public class Roles {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id_rol")
    private int idRol;


    @Column (name = "nombre")
    private String nombre;

    @ManyToMany(mappedBy = "roles")
    private Set<Permisos> permisos = new HashSet<>();
    

    public Roles() {
    }


    public Roles( String nombre) {
        this.nombre = nombre;
    }


    public int getIdRol() {
        return idRol;
    }


    public void setIdRol(int idRol) {
        this.idRol = idRol;
    }


    public String getNombre() {
        return nombre;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }


    public Set<Permisos> getPermisos() {
        return permisos;
    }


    public void setPermisos(Set<Permisos> permisos) {
        this.permisos = permisos;
    }


    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString();
    }




    

    
}
