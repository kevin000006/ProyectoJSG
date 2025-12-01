
package edu.utp.proyectojsg.command.equipo;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.repository.equipo.IEquipoRepository;


public class AsignarResponsableTareaCommand implements ICommand{
    
    private final IEquipoRepository repository;
    private final int equipo;
    private final int tarea;
    private final String responsable;
    
    public AsignarResponsableTareaCommand(IEquipoRepository repository,int equipo,int tarea,String responsable)
    {
        this.repository = repository;
        this.equipo = equipo;
        this.tarea = tarea;
        this.responsable = responsable;
    }

    @Override
    public void execute() throws Exception {
        this.repository.AsignarResponsableTarea(equipo, tarea,responsable);
    }
    
    
}
