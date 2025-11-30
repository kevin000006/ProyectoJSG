package edu.utp.proyectojsg.command.prioridadTarea;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.repository.prioridadTarea.IPrioridadTareaRepository;


public class ToogleEstadoPrioridadTareaCommand implements ICommand{
     private final IPrioridadTareaRepository repository;
    private int entrada;
    
    public ToogleEstadoPrioridadTareaCommand(IPrioridadTareaRepository repository, int entrada){
        this.repository = repository;
        this.entrada = entrada;
    }
    
    @Override
    public void execute() throws Exception {    
        repository.delete(entrada);        
    }
}
