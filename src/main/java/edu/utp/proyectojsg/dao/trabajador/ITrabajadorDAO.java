package edu.utp.proyectojsg.dao.trabajador;

import edu.utp.proyectojsg.dao.IGenericDAO;
import edu.utp.proyectojsg.models.EmpleadoModel;
import java.sql.SQLException;

public interface ITrabajadorDAO extends IGenericDAO<EmpleadoModel,String>{
    
    void toogleBloqueado(String id) throws SQLException;
    boolean iniciarSesion(String usuario, String clave)throws SQLException;
    
    void cambiarClave(String claveActual, String claveNueva, String claveNueva2)throws SQLException;
    
    
    
}
