package edu.utp.proyectojsg.controller;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.command.trabajador.BloqueoEmpleadoCommand;
import edu.utp.proyectojsg.command.trabajador.CambioClaveCommand;
import edu.utp.proyectojsg.command.trabajador.EditarEmpleadoCommand;
import edu.utp.proyectojsg.command.trabajador.EliminarTrabajadorCommand;
import edu.utp.proyectojsg.command.trabajador.IniciarSesionCommand;
import edu.utp.proyectojsg.command.trabajador.NuevoEmpleadoCommand;
import edu.utp.proyectojsg.command.trabajador.ObtenerTrabajadoresPaginadoCommand;
import edu.utp.proyectojsg.core.EncryptHelper;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.EmpleadoModel;
import edu.utp.proyectojsg.models.ProfesionModel;
import edu.utp.proyectojsg.repository.trabajador.ITrabajadorRepository;
import edu.utp.proyectojsg.repository.trabajador.TrabajadorRepositoryImpl;
import org.mindrot.jbcrypt.BCrypt;


public class TrabajadorController {
    
    public ITrabajadorRepository trabajadorRepository;
    
    public TrabajadorController()
    {
        this.trabajadorRepository = new TrabajadorRepositoryImpl();
    }
    
    public ResponsePaginador<EmpleadoModel> GetParofesionPaginado(String filtro, int page, int pageItems) throws Exception
    {
        try {
            IQueryResultCommand<ResponsePaginador<EmpleadoModel>> command = 
                new ObtenerTrabajadoresPaginadoCommand(trabajadorRepository,filtro,page,pageItems); 
        
        command.execute();
        return command.getResult();
        } catch (Exception e) {            
         throw new Exception("Un error ocurrio al tratar de obtener los emeplados");
        }        
        
    }
    
    public void RegistrarEmpleado(EmpleadoModel entity) throws Exception
    {
        try {
            ICommand command = new NuevoEmpleadoCommand(trabajadorRepository, entity);            
            command.execute();                    
                    
        } catch (Exception e) {
           throw new Exception(e.getMessage());
        }
    }
    
    public void ActualizarEmpleado(EmpleadoModel entity) throws Exception
    {
        try {
            ICommand command = new EditarEmpleadoCommand(trabajadorRepository, entity);            
            command.execute();                    
                    
        } catch (Exception e) {
           throw new Exception(e.getMessage());
        }
    }
    
    public void EliminarEmpleado(String id) throws Exception
    {
        try {
            ICommand command = new EliminarTrabajadorCommand(trabajadorRepository, id);            
            command.execute();                    
                    
        } catch (Exception e) {
           throw new Exception("Ocurrio un error al tratar de eliminar al emepleado");
        }
    }
    
    public void BloqueoEmpleado(String id) throws Exception
    {
        try {
            ICommand command = new BloqueoEmpleadoCommand(trabajadorRepository, id);            
            command.execute();                    
                    
        } catch (Exception e) {
           throw new Exception(e.getMessage());
        }
    }
    
    public boolean IniciarSesion(String usuario, String clave)throws Exception
    {
        try {
            IQueryResultCommand<Boolean> command = new IniciarSesionCommand(trabajadorRepository, usuario, clave);
            command.execute();
            return command.getResult();
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
    
    public void CambiarClave(String claveActual, String claveNueva, String claveNueva2)throws Exception
    {
        try {
            
            claveActual = BCrypt.hashpw(claveActual, EncryptHelper.KEY);
            claveNueva = BCrypt.hashpw(claveNueva, EncryptHelper.KEY);
            claveNueva2 = BCrypt.hashpw(claveNueva2, EncryptHelper.KEY);
            
            
            ICommand command = new CambioClaveCommand(trabajadorRepository, claveActual, claveNueva, claveNueva2);
            command.execute();
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
    
    
    
}
