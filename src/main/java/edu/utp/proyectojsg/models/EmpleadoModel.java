package edu.utp.proyectojsg.models;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class EmpleadoModel {
    
    private String codigo;
    private String nombre;
    private String apellido;
    private String correo;
    private String genero;
    private int edad;
    private ProfesionModel profesion;
    private String usuario;
    private PerfilModel perfil;
    private String clave;
    private boolean bloqueado;
    private int cantidadIntentosFallidos;
    private LocalDateTime ultimaFechaIngreso;
    private boolean estado;
    private EquipoModel equipo;

    
    public EmpleadoModel() {
        
    }

    // borrar
    public EmpleadoModel(String codigo, String nombre, String apellido, String correo, String genero, int edad, ProfesionModel profesion, String usuario, PerfilModel perfil, String clave) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.genero = genero;
        this.edad = edad;
        this.profesion = profesion;
        this.usuario = usuario;
        this.perfil = perfil;
        this.clave = clave;
    }

    public EmpleadoModel(String codigo, String nombre, String apellido, String correo, String genero, int edad, ProfesionModel profesion, String usuario, PerfilModel perfil, String clave, boolean bloqueado, int cantidadIntentosFallidos, LocalDateTime ultimaFechaIngreso, boolean estado) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.correo = correo;
        this.genero = genero;
        this.edad = edad;
        this.profesion = profesion;
        this.usuario = usuario;
        this.perfil = perfil;
        this.clave = clave;
        this.bloqueado = bloqueado;
        this.cantidadIntentosFallidos = cantidadIntentosFallidos;
        this.ultimaFechaIngreso = ultimaFechaIngreso;
        this.estado = estado;
    }

    
   
    
    
    
    
    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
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

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public ProfesionModel getProfesion() {
        return profesion;
    }

    public void setProfesion(ProfesionModel profesion) {
        this.profesion = profesion;
    }

    public PerfilModel getPerfil() {
        return perfil;
    }

    public void setPerfil(PerfilModel perfil) {
        this.perfil = perfil;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getClave() {
        return clave;
    }

    public void setClave(String clave) {
        this.clave = clave;
    }

    @Override
    public String toString() {
        return nombre + " " + apellido;
                
    }

    public boolean isBloqueado() {
        return bloqueado;
    }

    public void setBloqueado(boolean bloqueado) {
        this.bloqueado = bloqueado;
    }

    public int getCantidadIntentosFallidos() {
        return cantidadIntentosFallidos;
    }

    public void setCantidadIntentosFallidos(int cantidadIntentosFallidos) {
        this.cantidadIntentosFallidos = cantidadIntentosFallidos;
    }

    public LocalDateTime getUltimaFechaIngreso() {
        return ultimaFechaIngreso;
    }

    public void setUltimaFechaIngreso(LocalDateTime ultimaFechaIngreso) {
        this.ultimaFechaIngreso = ultimaFechaIngreso;
    }
    public String getUltimaFechaIngresoFormateada() {
        if (this.ultimaFechaIngreso == null) {          
            return ""; 
        }
        
        DateTimeFormatter FORMATTER = 
        DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return this.ultimaFechaIngreso.format(FORMATTER);
    }
    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }

    public EquipoModel getEquipo() {
        return equipo;
    }

    public void setEquipo(EquipoModel equipo) {
        this.equipo = equipo;
    }

    
    
    
    
    
}
