package edu.utp.proyectojsg.command.tarea;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.repository.tarea.ITareaRepository;
import java.util.List;

public class TareasActivasEquipoCommand implements IQueryResultCommand<List<TareaModel>>{
    
    private final ITareaRepository repository;
    private final int equipo;
    private List<TareaModel> salida;
    
    public TareasActivasEquipoCommand(ITareaRepository repository, int equipo)
    {
        this.repository = repository;
        this.equipo = equipo;
    }
    
    @Override
    public List<TareaModel> getResult() {
        return salida;
    }

    @Override
    public void execute() throws Exception {
        salida = this.repository.ListarTareasActivasXEquipo(equipo);
    }
    
}
