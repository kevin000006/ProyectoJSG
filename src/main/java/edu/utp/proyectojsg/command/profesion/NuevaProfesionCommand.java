package edu.utp.proyectojsg.command.profesion;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.models.ProfesionModel;
import edu.utp.proyectojsg.repository.profesion.IProfesionRepository;


public class NuevaProfesionCommand implements ICommand{

    private final IProfesionRepository repository;
    private ProfesionModel entity;
    
    public NuevaProfesionCommand(IProfesionRepository repository, ProfesionModel entity){
        this.repository = repository;
        this.entity = entity;
    }
    
    @Override
    public void execute() throws Exception {    
        repository.add(entity);        
    }
    
    
}
