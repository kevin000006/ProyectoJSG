package edu.utp.proyectojsg.command.prioridadTarea;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.PrioridadTareaModel;
import edu.utp.proyectojsg.repository.prioridadTarea.IPrioridadTareaRepository;


public class ObtenerPaginadoPrioridadTareaCommand implements IQueryResultCommand<ResponsePaginador<PrioridadTareaModel>>{

    private final IPrioridadTareaRepository repository;
    private ResponsePaginador<PrioridadTareaModel> salida;
    private final String filter;
    private final int page;
    private final int pageItems;
    
    public ObtenerPaginadoPrioridadTareaCommand(IPrioridadTareaRepository repository, String filter, int page , int pageItems){
        this.repository = repository;
        this.filter = filter;
        this.page = page;
        this.pageItems = pageItems;
    }
    
    @Override
    public ResponsePaginador<PrioridadTareaModel> getResult() {
        return salida;  
    }

    @Override
    public void execute() throws Exception {
         salida = repository.findAllPagination(filter, page, pageItems);
    }
    
}
