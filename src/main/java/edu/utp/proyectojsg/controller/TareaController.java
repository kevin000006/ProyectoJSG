package edu.utp.proyectojsg.controller;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.command.tarea.ObtenerBitacoraTareaCommand;
import edu.utp.proyectojsg.command.tarea.ObtenerTareaPaginadoCommand;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.BitacoraTareaModel;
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
    
    
}
