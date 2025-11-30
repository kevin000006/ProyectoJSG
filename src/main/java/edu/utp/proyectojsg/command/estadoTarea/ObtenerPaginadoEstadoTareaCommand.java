package edu.utp.proyectojsg.command.estadoTarea;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.EstadoTareaModel;
import edu.utp.proyectojsg.repository.estadoTarea.IEstadoTareaRepository;


public class ObtenerPaginadoEstadoTareaCommand implements IQueryResultCommand<ResponsePaginador<EstadoTareaModel>>{
    
    private final IEstadoTareaRepository repository;
    private ResponsePaginador<EstadoTareaModel> salida;
    private final String filter;
    private final int page;
    private final int pageItems;
    
    public ObtenerPaginadoEstadoTareaCommand(IEstadoTareaRepository repository, String filter, int page , int pageItems)
    {
        this.repository = repository;
        this.filter = filter;
        this.page = page;
        this.pageItems = pageItems;
    }

    @Override
    public ResponsePaginador<EstadoTareaModel> getResult() {
         return salida;  
    }

    @Override
    public void execute() throws Exception {
        salida = repository.findAllPagination(filter, page, pageItems);
    }
    
    
    
    
}
