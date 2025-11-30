package edu.utp.proyectojsg.command.profesion;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.ProfesionModel;
import edu.utp.proyectojsg.repository.profesion.IProfesionRepository;
import java.util.List;


public class ObtenerProfesionPaginadoCommand implements IQueryResultCommand<ResponsePaginador<ProfesionModel>>{

    private final IProfesionRepository repository;
    private ResponsePaginador<ProfesionModel> salida;
    private final String filter;
    private final int page;
    private final int pageItems;
    
    public ObtenerProfesionPaginadoCommand(IProfesionRepository repository, String filter, int page , int pageItems)
    {
         this.repository = repository;
        this.filter = filter;
        this.page = page;
        this.pageItems = pageItems;
    }
    
    @Override
    public ResponsePaginador<ProfesionModel> getResult() {
        return salida;      
    }

    @Override
    public void execute() throws Exception {
        salida = repository.findAllPagination(filter, page, pageItems);
    }
    
    
    
}
