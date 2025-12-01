package edu.utp.proyectojsg.repository.tarea;

import edu.utp.proyectojsg.models.BitacoraTareaModel;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.repository.IObservableRepository;
import edu.utp.proyectojsg.repository.IRepository;
import java.util.List;


public interface ITareaRepository extends IRepository<TareaModel, Integer>,IObservableRepository<TareaModel>{
    
    List<BitacoraTareaModel> finAllBitacoraTarea(int tarea)throws Exception;
    void CambiarEstadoTarea(int tarea, int nuevoEstado, String comentario)throws Exception;
 
    
    List<TareaModel> ListarTareasActivasXEquipo(int equipo)throws Exception;
    
}
