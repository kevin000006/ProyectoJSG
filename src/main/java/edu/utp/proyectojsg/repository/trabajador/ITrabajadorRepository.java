package edu.utp.proyectojsg.repository.trabajador;

import edu.utp.proyectojsg.models.EmpleadoModel;
import edu.utp.proyectojsg.repository.IObservableRepository;
import edu.utp.proyectojsg.repository.IRepository;



public interface ITrabajadorRepository extends IRepository<EmpleadoModel, String> ,IObservableRepository<EmpleadoModel>{
    
    void toogleBloqueado(String id) throws Exception;
    boolean iniciarSesion(String usuario, String clave)throws Exception;
    
    
    void cambiarClave(String claveActual, String claveNueva, String claveNueva2)throws Exception;
    
    
}
