package edu.utp.proyectojsg.command.equipo;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.EquipoModel;
import edu.utp.proyectojsg.repository.equipo.IEquipoRepository;


public class ObtenerEquipoPaginadoCommand implements IQueryResultCommand<ResponsePaginador<EquipoModel>>{
    
    private IEquipoRepository repository;
    private ResponsePaginador<EquipoModel> salida;
    private final String filter;
    private final int page;
    private final int pageItems;
    
    public ObtenerEquipoPaginadoCommand(IEquipoRepository repository, String filter, int page , int pageItems)
    {
        this.repository = repository;
        this.filter = filter;
        this.page = page;
        this.pageItems = pageItems;
    }
    
     @Override
    public ResponsePaginador<EquipoModel> getResult() {
       return salida;        
    }

    @Override
    public void execute() throws Exception {
        salida = repository.findAllPagination(filter, page, pageItems);
    }
    
    
}
