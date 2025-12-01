package edu.utp.proyectojsg.command.equipo;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.repository.equipo.IEquipoRepository;


public class AsignarTareaCommand implements ICommand{
    
    private final IEquipoRepository repository;
    private final int equipo;
    private final int tarea;
    
    public AsignarTareaCommand(IEquipoRepository repository,int equipo,int tarea )
    {
        this.repository = repository;
        this.equipo = equipo;
        this.tarea = tarea;
    }

    @Override
    public void execute() throws Exception {
        this.repository.AsignarTarea(equipo, tarea);
    }
    
    
}
