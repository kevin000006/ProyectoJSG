package edu.utp.proyectojsg.command.estadoTarea;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.models.EstadoTareaModel;
import edu.utp.proyectojsg.repository.estadoTarea.IEstadoTareaRepository;


public class EditarEstadoTareaCommand implements ICommand{
    
    private final IEstadoTareaRepository repository;
    private EstadoTareaModel entity;
    
    public EditarEstadoTareaCommand(IEstadoTareaRepository repository, EstadoTareaModel entity){
        this.repository = repository;
        this.entity = entity;
    }
    
    @Override
    public void execute() throws Exception {    
        repository.update(entity);        
    }
    
}
