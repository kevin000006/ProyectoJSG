package edu.utp.proyectojsg.command.tarea;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.repository.tarea.ITareaRepository;
import java.util.List;


public class TareasActivasTrabajadorEquipoCommand  implements IQueryResultCommand<List<TareaModel>>{
 
    private final ITareaRepository repository;
    private final int equipo;
    private final String colaborador;
    private List<TareaModel> salida;
    
    public TareasActivasTrabajadorEquipoCommand(ITareaRepository repository,String colaborador, int equipo)
    {
        this.repository = repository;
        this.colaborador = colaborador;
        this.equipo = equipo;
    }
    
    @Override
    public List<TareaModel> getResult() {
        return salida;
    }

    @Override
    public void execute() throws Exception {
        salida = this.repository.ListarTareasActivasXColaboradorEquipo(colaborador, equipo);
    }
    
    
}
