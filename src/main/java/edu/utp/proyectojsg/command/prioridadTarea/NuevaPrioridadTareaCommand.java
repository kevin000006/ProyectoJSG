package edu.utp.proyectojsg.command.prioridadTarea;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.models.PrioridadTareaModel;
import edu.utp.proyectojsg.repository.prioridadTarea.IPrioridadTareaRepository;


public class NuevaPrioridadTareaCommand implements ICommand{
    private final IPrioridadTareaRepository repository;
    private PrioridadTareaModel entity;
    
    public NuevaPrioridadTareaCommand(IPrioridadTareaRepository repository, PrioridadTareaModel entity){
        this.repository = repository;
        this.entity = entity;
    }
    
    @Override
    public void execute() throws Exception {    
        repository.add(entity);
    }
}
