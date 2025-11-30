package edu.utp.proyectojsg.models;


public class EquipoModel {
    
    private int codigo;
    private String nombre;
    private String descripcion;
    private EmpleadoModel supervisor;
    private int cntTareasAsignadas;
    private int cntColaboradores;
    
    private boolean estado;

    public EquipoModel() {
    }

    public EquipoModel(int codigo, String nombre, String descripcion, EmpleadoModel supervisor, int cntTareasAsignadas, int cntColaboradores, boolean estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.supervisor = supervisor;
        this.cntTareasAsignadas = cntTareasAsignadas;
        this.cntColaboradores = cntColaboradores;
        this.estado = estado;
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

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public EmpleadoModel getSupervisor() {
        return supervisor;
    }

    public void setSupervisor(EmpleadoModel supervisor) {
        this.supervisor = supervisor;
    }

    public int getCntTareasAsignadas() {
        return cntTareasAsignadas;
    }

    public void setCntTareasAsignadas(int cntTareasAsignadas) {
        this.cntTareasAsignadas = cntTareasAsignadas;
    }

    public int getCntColaboradores() {
        return cntColaboradores;
    }

    public void setCntColaboradores(int cntColaboradores) {
        this.cntColaboradores = cntColaboradores;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
    
    
    
    
    
}
