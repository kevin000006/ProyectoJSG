package edu.utp.proyectojsg.controller;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.command.estadoTarea.EditarEstadoTareaCommand;
import edu.utp.proyectojsg.command.estadoTarea.ObtenerPaginadoEstadoTareaCommand;
import edu.utp.proyectojsg.command.estadoTarea.ToogleEstadoEstadoTareaCommand;
import edu.utp.proyectojsg.command.prioridadTarea.EditarPrioridadTareaCommand;
import edu.utp.proyectojsg.command.prioridadTarea.NuevaPrioridadTareaCommand;
import edu.utp.proyectojsg.command.prioridadTarea.ObtenerPaginadoPrioridadTareaCommand;
import edu.utp.proyectojsg.command.prioridadTarea.ToogleEstadoPrioridadTareaCommand;
import edu.utp.proyectojsg.command.profesion.EditarProfesionCommand;
import edu.utp.proyectojsg.command.profesion.NuevaProfesionCommand;
import edu.utp.proyectojsg.command.profesion.ObtenerProfesionPaginadoCommand;
import edu.utp.proyectojsg.command.profesion.ToogleEstadoProfesionCommand;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.core.exceptions.BusinessException;
import edu.utp.proyectojsg.models.EstadoTareaModel;
import edu.utp.proyectojsg.models.PrioridadTareaModel;
import edu.utp.proyectojsg.models.ProfesionModel;
import edu.utp.proyectojsg.repository.estadoTarea.EstadoTareaRepositoryImpl;
import edu.utp.proyectojsg.repository.estadoTarea.IEstadoTareaRepository;
import edu.utp.proyectojsg.repository.prioridadTarea.IPrioridadTareaRepository;
import edu.utp.proyectojsg.repository.prioridadTarea.PrioridadTareaRepositoryImpl;
import edu.utp.proyectojsg.repository.profesion.IProfesionRepository;
import edu.utp.proyectojsg.repository.profesion.ProfesionRepositoryImpl;
import java.util.List;


public class MaestrasControlller {
    
    public IProfesionRepository profesionRepository;
    public IEstadoTareaRepository estadoTareaRepository;
    public IPrioridadTareaRepository prioridadTareaRepository;
    
    public MaestrasControlller()
    {
        profesionRepository = new ProfesionRepositoryImpl();//DependencyFactory.getInstance().getProfesionRepository();
        estadoTareaRepository = new EstadoTareaRepositoryImpl();
        prioridadTareaRepository = new PrioridadTareaRepositoryImpl();
    }
    
   
    
    // <editor-fold defaultstate="collapsed" desc="Metodos Profesion">
    public ResponsePaginador<ProfesionModel> GetParofesionPaginado(String filtro, int page, int pageItems) throws Exception
    {
        try {
            IQueryResultCommand<ResponsePaginador<ProfesionModel>> command = 
                new ObtenerProfesionPaginadoCommand(profesionRepository,filtro,page,pageItems); 
        
        command.execute();
        return command.getResult();
        } catch (Exception e) {
            
         throw new Exception("Un error ocurrio al tratar de obtener las profesiones");
        }        
        
    }
    
    public void NuevaProfesion(ProfesionModel profesion) throws Exception
    {
        if(profesion.getNombre() == null || profesion.getNombre().trim().isEmpty())
        {
            throw new BusinessException("El campo nombre es obligatorio");
        }
        
        try {
            
            ICommand command = new NuevaProfesionCommand(profesionRepository, profesion);
            command.execute();
        } catch (Exception e) {
            throw new Exception("Ocurrio un error al intententar registrar la profesión");
        }
    }
    
    
    public void EditarProfesion(ProfesionModel profesion) throws Exception
    {
        if(profesion.getCodigo()== 0)
        {
            throw new BusinessException("El codigo de profesión no es valido");
        }
        
        if(profesion.getNombre() == null || profesion.getNombre().trim().isEmpty())
        {
            throw new BusinessException("El campo nombre es obligatorio");
        }
        
        try {
            
            ICommand command = new EditarProfesionCommand(profesionRepository, profesion);
            command.execute();
        } catch (Exception e) {
            throw new Exception("Ocurrio un error al intententar actualizar la profesión");
        }
    }
    
     public void ToggleEstadoProfesion(int codigoProfesion) throws Exception
    {
        if(codigoProfesion== 0)
        {
            throw new BusinessException("El codigo de profesión no es valido");
        }
        
        try {
            
            ICommand command = new ToogleEstadoProfesionCommand(profesionRepository, codigoProfesion);
            command.execute();
        } catch (Exception e) {
            throw new Exception("Ocurrio un error al actualizar el estado de la profesión");
        }
    }
    
    
    // </editor-fold>
     
    // <editor-fold defaultstate="collapsed" desc="Metodos Estado Tarea">
     
    public ResponsePaginador<EstadoTareaModel> GetEstadoTareaPaginado(String filtro, int page, int pageItems) throws Exception
    {
        try {
            IQueryResultCommand<ResponsePaginador<EstadoTareaModel>> command = 
                new ObtenerPaginadoEstadoTareaCommand(estadoTareaRepository,filtro,page,pageItems); 
        
        command.execute();
        return command.getResult();
        } catch (Exception e) {
            
         throw new Exception("Un error ocurrio al tratar de obtener las profesiones");
        }        
        
    }
    
    
    public void EditarEstadoTarea(EstadoTareaModel entity) throws Exception
    {
        if(entity.getCodigo()== 0)
        {
            throw new BusinessException("El codigo de estado tarea no es valido");
        }
        
        if(entity.getNombre() == null || entity.getNombre().trim().isEmpty())
        {
            throw new BusinessException("El campo nombre es obligatorio");
        }
        
        try {
            
            ICommand command = new EditarEstadoTareaCommand(estadoTareaRepository, entity);
            command.execute();
        } catch (Exception e) {
            throw new Exception("Ocurrio un error al intententar actualizar la profesión");
        }
    }
    
     public void ToggleEstadoEstadoTarea(int codigoProfesion) throws Exception
    {
        if(codigoProfesion== 0)
        {
            throw new BusinessException("El codigo de profesión no es valido");
        }
        
        try {
            
            ICommand command = new ToogleEstadoEstadoTareaCommand(estadoTareaRepository, codigoProfesion);
            command.execute();
        } catch (Exception e) {
            throw new Exception("Ocurrio un error al actualizar el estado de estado tarea");
        }
    }
     
    // </editor-fold>
     
    // <editor-fold defaultstate="collapsed" desc="Metodos Prioridad Tarea">
     
    public ResponsePaginador<PrioridadTareaModel> GetPrioridadTareaPaginado(String filtro, int page, int pageItems) throws Exception
    {
        try {
            IQueryResultCommand<ResponsePaginador<PrioridadTareaModel>> command = 
                new ObtenerPaginadoPrioridadTareaCommand(prioridadTareaRepository,filtro,page,pageItems); 
        
        command.execute();
        return command.getResult();
        } catch (Exception e) {
            
         throw new Exception("Un error ocurrio al tratar de obtener las profesiones");
        }        
        
    }
    
     public void NuevaPrioridadTarea (PrioridadTareaModel entity) throws Exception
    {        
        
        if(entity.getNombre() == null || entity.getNombre().trim().isEmpty())
        {
            throw new BusinessException("El campo nombre es obligatorio");
        }
        
        try {
            
            ICommand command = new NuevaPrioridadTareaCommand(prioridadTareaRepository, entity);
            command.execute();
        } catch (Exception e) {
            throw new Exception("Ocurrio un error al intententar registrar la prioridad");
        }
    }
    
    public void EditarPrioridadTarea (PrioridadTareaModel entity) throws Exception
    {
        if(entity.getCodigo()== 0)
        {
            throw new BusinessException("El codigo de prioridad tarea no es valido");
        }
        
        if(entity.getNombre() == null || entity.getNombre().trim().isEmpty())
        {
            throw new BusinessException("El campo nombre es obligatorio");
        }
        
        try {
            
            ICommand command = new EditarPrioridadTareaCommand(prioridadTareaRepository, entity);
            command.execute();
        } catch (Exception e) {
            throw new Exception("Ocurrio un error al intententar actualizar la profesión");
        }
    }
    
    public void ToggleEstadoPrioridadTarea(int codigoProfesion) throws Exception
    {
        if(codigoProfesion== 0)
        {
            throw new BusinessException("El codigo de profesión no es valido");
        }
        
        try {
            
            ICommand command = new ToogleEstadoPrioridadTareaCommand(prioridadTareaRepository, codigoProfesion);
            command.execute();
        } catch (Exception e) {
            throw new Exception("Ocurrio un error al actualizar el estado de estado tarea");
        }
    }
     
    // </editor-fold> 
     
     
    
}
