package edu.utp.proyectojsg.command.profesion;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.models.ProfesionModel;
import edu.utp.proyectojsg.repository.profesion.IProfesionRepository;


public class ToogleEstadoProfesionCommand implements ICommand{
    
    private final IProfesionRepository repository;
    private int entrada;
    
    public ToogleEstadoProfesionCommand(IProfesionRepository repository, int entrada){
        this.repository = repository;
        this.entrada = entrada;
    }
    
    @Override
    public void execute() throws Exception {    
        repository.delete(entrada);        
    }
    
}
