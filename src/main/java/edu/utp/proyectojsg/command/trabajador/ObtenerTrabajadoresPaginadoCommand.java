package edu.utp.proyectojsg.command.trabajador;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.EmpleadoModel;
import edu.utp.proyectojsg.repository.trabajador.ITrabajadorRepository;
import java.util.List;


public class ObtenerTrabajadoresPaginadoCommand implements IQueryResultCommand<ResponsePaginador<EmpleadoModel>> {

    private final ITrabajadorRepository repository;
    private ResponsePaginador<EmpleadoModel> salida;
    private final String filter;
    private final int page;
    private final int pageItems;
    
    public ObtenerTrabajadoresPaginadoCommand(ITrabajadorRepository repository, String filter, int page , int pageItems){
        this.repository = repository;
        this.filter = filter;
        this.page = page;
        this.pageItems = pageItems;
    }
    
    @Override
    public ResponsePaginador<EmpleadoModel> getResult() {
       return salida;        
    }

    @Override
    public void execute() throws Exception {
        salida = repository.findAllPagination(filter, page, pageItems);
    }
    
    
    
}
