package com.act1.entitys;

import java.util.Date;
import java.util.Objects;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity 
@Table (name="usuario")
public class Usuario {

    @Id 
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private int id;

    @Column (name = "nombre")
    private String nombre;

    @Column (name = "apellidos")
    private String apellidos;

    @Column (name = "DNI")
    private String DNI;

    @Column (name = "fecha_nacimiento")
    private Date fechaNacimiento;

    @ManyToOne 
    @JoinColumn (name = "id_permiso")
    private Permisos permisos;

    @Column (name = "est_adm")
    private Boolean estudianteOadmi;

    public Usuario() {
    }

    public Usuario(String nombre, String apellidos, String dNI, Date fechaNacimiento, 
            Boolean estudianteOadmi) {
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.DNI = dNI;
        this.fechaNacimiento = fechaNacimiento;
        this.estudianteOadmi = estudianteOadmi;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getDNI() {
        return DNI;
    }

    public void setDNI(String dNI) {
        DNI = dNI;
    }

    public Date getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(Date fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }


    public Boolean getEstudianteOadmi() {
        return estudianteOadmi;
    }

    public void setEstudianteOadmi(Boolean estudianteOadmi) {
        this.estudianteOadmi = estudianteOadmi;
    }

    

    public Permisos getPermisos() {
        return permisos;
    }

    public void setPermisos(Permisos permisos) {
        this.permisos = permisos;
    }

    @Override
    public String toString() {
        // TODO Auto-generated method stub
        return super.toString();
    }

    

    public void assignPermiso(Permisos permiso) {
        if (this.permisos != null)
            throw new IllegalStateException("Permiso ya asignada");
        this.permisos = Objects.requireNonNull(permiso);
        permiso.addUsuario(this);
    }
    
    


}
