
package edu.utp.proyectojsg.models;

public class PrioridadTareaModel {
    
    private int codigo;
    private String nombre;
    private String descripcion;
    private String colorTag;
    private String colorTexto;
    private boolean estado;
    private int orden;

    public PrioridadTareaModel() {
    }

    public PrioridadTareaModel(int codigo, String nombre, String descripcion, String colorTag, String colorTexto, boolean estado, int orden) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.colorTag = colorTag;
        this.colorTexto = colorTexto;
        this.estado = estado;
        this.orden = orden;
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

    public String getColorTag() {
        return colorTag;
    }

    public void setColorTag(String colorTag) {
        this.colorTag = colorTag;
    }

    public String getColorTexto() {
        return colorTexto;
    }

    public void setColorTexto(String colorTexto) {
        this.colorTexto = colorTexto;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public int getOrden() {
        return orden;
    }

    public void setOrden(int orden) {
        this.orden = orden;
    }
    
    
    
    
}
