package edu.utp.proyectojsg.command.tarea;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.repository.tarea.ITareaRepository;


public class EditarTareaCommand implements ICommand{
    
    private final ITareaRepository repository;
    private final TareaModel entrada;
    
    public EditarTareaCommand( ITareaRepository repository,TareaModel tarea)
    {
        this.repository = repository;
        this.entrada = tarea;
    }

    @Override
    public void execute() throws Exception {
    
        this.repository.update(entrada);
        
    }
    
}
