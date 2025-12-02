
package edu.utp.proyectojsg.command.tarea;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.repository.equipo.IEquipoRepository;
import edu.utp.proyectojsg.repository.tarea.ITareaRepository;


public class AsignarResponsableTareaCommand implements ICommand{
    
    private final ITareaRepository repository;
    private final int equipo;
    private final int tarea;
    private final String responsable;
    
    public AsignarResponsableTareaCommand(ITareaRepository repository,int equipo,int tarea,String responsable)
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
