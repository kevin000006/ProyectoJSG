package edu.utp.proyectojsg.repository.tarea;

import edu.utp.proyectojsg.models.BitacoraTareaModel;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.repository.IRepository;
import java.util.List;


public interface ITareaRepository extends IRepository<TareaModel, Integer>{
    
    List<BitacoraTareaModel> finAllBitacoraTarea(int tarea)throws Exception;
    
}
