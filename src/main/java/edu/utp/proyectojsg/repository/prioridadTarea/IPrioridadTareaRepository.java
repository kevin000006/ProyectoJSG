package edu.utp.proyectojsg.repository.prioridadTarea;

import edu.utp.proyectojsg.models.PrioridadTareaModel;
import edu.utp.proyectojsg.repository.IObservableRepository;
import edu.utp.proyectojsg.repository.IRepository;


public interface IPrioridadTareaRepository extends IRepository<PrioridadTareaModel, Integer> ,IObservableRepository<PrioridadTareaModel>{
    
}
