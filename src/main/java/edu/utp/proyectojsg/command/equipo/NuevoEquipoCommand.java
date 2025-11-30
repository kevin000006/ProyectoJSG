package edu.utp.proyectojsg.command.equipo;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.models.EquipoModel;
import edu.utp.proyectojsg.repository.equipo.IEquipoRepository;


public class NuevoEquipoCommand implements ICommand{
    
    private final IEquipoRepository repository;
    private final EquipoModel entrada;
        
    public NuevoEquipoCommand(IEquipoRepository repository, EquipoModel entrada)
    {
        this.repository = repository;
        this.entrada = entrada;
    }
        
     @Override
    public void execute() throws Exception {
    
        this.repository.add(entrada);
    }
    
}
