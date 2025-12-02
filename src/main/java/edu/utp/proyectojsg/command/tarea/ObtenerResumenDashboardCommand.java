
package edu.utp.proyectojsg.command.tarea;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.models.DashboardResumen;
import edu.utp.proyectojsg.repository.tarea.ITareaRepository;


public class ObtenerResumenDashboardCommand  implements IQueryResultCommand<DashboardResumen>{
    
    private final ITareaRepository repository;
    private DashboardResumen salida;
    
    public ObtenerResumenDashboardCommand(ITareaRepository repository)
    {
        this.repository = repository;
    }

    @Override
    public DashboardResumen getResult() {
        return salida;
    }

    @Override
    public void execute() throws Exception {
        salida = this.repository.obtenerDashboradTareas();
    }
    
    
    
    
}
