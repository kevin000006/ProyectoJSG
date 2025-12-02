package edu.utp.proyectojsg.controller;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.command.tarea.AsignarResponsableTareaCommand;
import edu.utp.proyectojsg.command.tarea.CambiarEstadoTareaCommand;
import edu.utp.proyectojsg.command.tarea.EditarTareaCommand;
import edu.utp.proyectojsg.command.tarea.NuevaTareaCommand;
import edu.utp.proyectojsg.command.tarea.ObtenerBitacoraTareaCommand;
import edu.utp.proyectojsg.command.tarea.ObtenerResumenDashboardCommand;
import edu.utp.proyectojsg.command.tarea.ObtenerTareaPaginadoCommand;
import edu.utp.proyectojsg.command.tarea.TareasActivasEquipoCommand;
import edu.utp.proyectojsg.command.tarea.TareasActivasTrabajadorEquipoCommand;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.BitacoraTareaModel;
import edu.utp.proyectojsg.models.DashboardResumen;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.repository.tarea.ITareaRepository;
import edu.utp.proyectojsg.repository.tarea.TareaRepositoryImpl;
import java.util.List;


public class TareaController {
 
    public ITareaRepository tareaRespository;
    public TareaController()
    {
        this.tareaRespository = new TareaRepositoryImpl();
    }
    
     public ResponsePaginador<TareaModel> GetTareaPaginado(String filtro, int page, int pageItems) throws Exception
     {
          try {
            IQueryResultCommand<ResponsePaginador<TareaModel>> command = 
                new ObtenerTareaPaginadoCommand(tareaRespository,filtro,page,pageItems); 
        
        command.execute();
        return command.getResult();
        } catch (Exception e) {            
         throw new Exception("Un error ocurrio al tratar de obtener las tareas");
        }   
     }
     
     public void RegistrarTarea(TareaModel entity)throws Exception
     {
         try {
             
             ICommand command = new NuevaTareaCommand(tareaRespository, entity);
             command.execute();
             
         } catch (Exception e) {
         }
     }
    public void EditarTarea(TareaModel entity)throws Exception
     {
         try {
             
             ICommand command = new EditarTareaCommand(tareaRespository, entity);
             command.execute();
             
         } catch (Exception e) {
         }
     }
     
    public void CambiarEstado(int tarea, int estado, String comentario)throws Exception
    {
        try {
             ICommand command = new CambiarEstadoTareaCommand(tareaRespository, tarea, estado, comentario);
             command.execute();
        } catch (Exception e) {
        }
    }
     
    public List<BitacoraTareaModel> GetBitacoraTarea(int tarea) throws Exception
    {
         try {
            IQueryResultCommand<List<BitacoraTareaModel>> command = 
                new ObtenerBitacoraTareaCommand(tareaRespository,tarea); 
        
        command.execute();
        return command.getResult();
        } catch (Exception e) {            
         throw new Exception("Un error ocurrio al tratar de obtener la bitacora de la tarea");
        }   
    }
    
    public List<TareaModel> GetTareasActivasXEquipo(int equipo)throws Exception
    {
        try {
            
            IQueryResultCommand<List<TareaModel>> command = 
                    new TareasActivasEquipoCommand(tareaRespository, equipo);
            
            command.execute();
            return command.getResult();
            
        } catch (Exception e) {
            throw new Exception("Un error ocurrio al tratar de obtener las tareas");
        }
    }
    
     public List<TareaModel> GetTareasActivasXColabotadorEquipo(String colaborador,int equipo)throws Exception
    {
        try {
            
            IQueryResultCommand<List<TareaModel>> command = 
                    new TareasActivasTrabajadorEquipoCommand(tareaRespository, colaborador, equipo);
            
            command.execute();
            return command.getResult();
            
        } catch (Exception e) {
            throw new Exception("Un error ocurrio al tratar de obtener las tareas");
        }
    }
    
     public void AsignarResponsableTarea(int equipo, int tareaa, String responsable)throws Exception
    {
        try {
            // AsignarResponsableTareaCommand
            ICommand command = new AsignarResponsableTareaCommand(tareaRespository, equipo, tareaa, responsable);
            command.execute();
            
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
     
     public DashboardResumen ObtenerDatosDashboard()throws Exception
     {
         try {
             IQueryResultCommand<DashboardResumen> command =
                     new ObtenerResumenDashboardCommand(tareaRespository);
             command.execute();
             return command.getResult();
             
         } catch (Exception e) {
             throw new Exception(e.getMessage());
         }
     }
     
    
}
