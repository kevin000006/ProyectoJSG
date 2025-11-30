package edu.utp.proyectojsg.models;

public class PerfilModel {
    
    private int codigo;
    private String nombre;
    private boolean estado;
    private String descripcion;

    public PerfilModel() {
    }

    public PerfilModel(int codigo, String nombre, boolean estado, String descripcion) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.estado = estado;
        this.descripcion = descripcion;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    
    
    
    
    
    
}
