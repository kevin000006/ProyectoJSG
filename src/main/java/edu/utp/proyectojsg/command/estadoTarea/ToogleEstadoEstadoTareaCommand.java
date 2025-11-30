package edu.utp.proyectojsg.command.estadoTarea;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.repository.estadoTarea.IEstadoTareaRepository;


public class ToogleEstadoEstadoTareaCommand implements ICommand{
    
    private final IEstadoTareaRepository repository;
    private int entrada;
    
    public ToogleEstadoEstadoTareaCommand(IEstadoTareaRepository repository, int entrada){
        this.repository = repository;
        this.entrada = entrada;
    }
    
    @Override
    public void execute() throws Exception {    
        repository.delete(entrada);        
    }
    
}
