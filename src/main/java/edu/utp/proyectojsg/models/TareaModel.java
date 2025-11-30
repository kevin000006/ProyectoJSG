
package edu.utp.proyectojsg.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Optional;


public class TareaModel {
    
    private int codigo; 
    private String nombre;
    private String descripcion;    
    private EmpleadoModel creador; 
    private EquipoModel equipoAsignado; 
    private EmpleadoModel responsableActual;
    private EstadoTareaModel estadoActual; 
    private PrioridadTareaModel prioridad; 
    // --- Fechas y Métricas ---
    private LocalDateTime fechaCreacion;
    private LocalDateTime fechaLimite; 
    private LocalDateTime fechaCierre; 

    public TareaModel() {
    }

    public TareaModel(int codigo, String nombre, String descripcion, EmpleadoModel creador, EquipoModel equipoAsignado, EmpleadoModel responsableActual, EstadoTareaModel estadoActual, PrioridadTareaModel prioridad, LocalDateTime fechaCreacion, LocalDateTime fechaLimite, LocalDateTime fechaCierre) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.creador = creador;
        this.equipoAsignado = equipoAsignado;
        this.responsableActual = responsableActual;
        this.estadoActual = estadoActual;
        this.prioridad = prioridad;
        this.fechaCreacion = fechaCreacion;
        this.fechaLimite = fechaLimite;
        this.fechaCierre = fechaCierre;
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

    public EmpleadoModel getCreador() {
        return creador;
    }

    public void setCreador(EmpleadoModel creador) {
        this.creador = creador;
    }

    public EquipoModel getEquipoAsignado() {
        return equipoAsignado;
    }

    public void setEquipoAsignado(EquipoModel equipoAsignado) {
        this.equipoAsignado = equipoAsignado;
    }

    public EmpleadoModel getResponsableActual() {
        return responsableActual;
    }

    public void setResponsableActual(EmpleadoModel responsableActual) {
        this.responsableActual = responsableActual;
    }

    public EstadoTareaModel getEstadoActual() {
        return estadoActual;
    }

    public void setEstadoActual(EstadoTareaModel estadoActual) {
        this.estadoActual = estadoActual;
    }

    public PrioridadTareaModel getPrioridad() {
        return prioridad;
    }

    public void setPrioridad(PrioridadTareaModel prioridad) {
        this.prioridad = prioridad;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }
    
    public String getFechaCreacionFormateada() {
        if (this.fechaCreacion == null) {          
            return ""; 
        }
        
        DateTimeFormatter FORMATTER = 
        DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return this.fechaCreacion.format(FORMATTER);
    }

    public LocalDateTime getFechaLimite() {
        return fechaLimite;
    }

    public void setFechaLimite(LocalDateTime fechaLimite) {
        this.fechaLimite = fechaLimite;
    }

    public String getFechaLimiteFormateada() {
        if (this.fechaLimite == null) {          
            return "N/A"; 
        }
        
        DateTimeFormatter FORMATTER = 
        DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return this.fechaLimite.format(FORMATTER);
    }
    
    
    public LocalDateTime getFechaCierre() {
        return fechaCierre;
    }
    
    public void setFechaCierre(LocalDateTime fechaCierre) {
        this.fechaCierre = fechaCierre;
    }
    
    public String getFechaCierreFormateada() {
        if (this.fechaCierre == null) {          
            return "N/A"; 
        }
        
        DateTimeFormatter FORMATTER = 
        DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return this.fechaCierre.format(FORMATTER);
    }
    
    
    
    
    
}
