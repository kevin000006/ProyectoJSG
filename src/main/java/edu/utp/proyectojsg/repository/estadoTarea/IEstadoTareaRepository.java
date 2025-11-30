package edu.utp.proyectojsg.repository.estadoTarea;

import edu.utp.proyectojsg.models.EstadoTareaModel;
import edu.utp.proyectojsg.repository.IObservableRepository;
import edu.utp.proyectojsg.repository.IRepository;


public interface IEstadoTareaRepository extends IRepository<EstadoTareaModel, Integer> ,IObservableRepository<EstadoTareaModel>{
    
}
