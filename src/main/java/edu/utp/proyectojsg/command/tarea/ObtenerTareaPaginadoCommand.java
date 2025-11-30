
package edu.utp.proyectojsg.command.tarea;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.repository.tarea.ITareaRepository;


public class ObtenerTareaPaginadoCommand implements IQueryResultCommand<ResponsePaginador<TareaModel>>{
        
    private final ITareaRepository repository;
    private ResponsePaginador<TareaModel> salida;
    private final String filter;
    private final int page;
    private final int pageItems;
    
    public ObtenerTareaPaginadoCommand(ITareaRepository repository, String filter, int page, int pageItems)
    {
        this.repository = repository;
        this.filter = filter;
        this.page = page;
        this.pageItems = pageItems;
    }

    @Override
    public ResponsePaginador<TareaModel> getResult() {
        return salida;
    }

    @Override
    public void execute() throws Exception {
        salida = this.repository.findAllPagination(filter, page, pageItems);
    }
    
    
    
    
}
