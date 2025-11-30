package edu.utp.proyectojsg.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class BitacoraTareaModel {
    
    private int codigo;
    private TareaModel tarea;
    private EmpleadoModel empleadoResponsable;
    private EstadoTareaModel estadoOrigen;
    private EstadoTareaModel estadoDestino;
    private String comentario;
    private LocalDateTime fechaRegistro;

    public BitacoraTareaModel() {
    }

    public BitacoraTareaModel(int codigo, TareaModel tarea, EmpleadoModel empleadoResponsable, EstadoTareaModel estadoOrigen, EstadoTareaModel estadoDestino, String comentario, LocalDateTime fechaRegistro) {
        this.codigo = codigo;
        this.tarea = tarea;
        this.empleadoResponsable = empleadoResponsable;
        this.estadoOrigen = estadoOrigen;
        this.estadoDestino = estadoDestino;
        this.comentario = comentario;
        this.fechaRegistro = fechaRegistro;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public TareaModel getTarea() {
        return tarea;
    }

    public void setTarea(TareaModel tarea) {
        this.tarea = tarea;
    }

    public EmpleadoModel getEmpleadoResponsable() {
        return empleadoResponsable;
    }

    public void setEmpleadoResponsable(EmpleadoModel empleadoResponsable) {
        this.empleadoResponsable = empleadoResponsable;
    }

    public EstadoTareaModel getEstadoOrigen() {
        return estadoOrigen;
    }

    public void setEstadoOrigen(EstadoTareaModel estadoOrigen) {
        this.estadoOrigen = estadoOrigen;
    }

    public EstadoTareaModel getEstadoDestino() {
        return estadoDestino;
    }

    public void setEstadoDestino(EstadoTareaModel estadoDestino) {
        this.estadoDestino = estadoDestino;
    }

    public String getComentario() {
        return comentario;
    }

    public void setComentario(String comentario) {
        this.comentario = comentario;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(LocalDateTime fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }
    
    public String getFechaRegistroFormateada() {
        if (this.fechaRegistro == null) {          
            return ""; 
        }
        
        DateTimeFormatter FORMATTER = 
        DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return this.fechaRegistro.format(FORMATTER);
    }
    
    
    
    
}
