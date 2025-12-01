package edu.utp.proyectojsg.command.Common;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.repository.common.ICommonRepository;
import java.util.List;

public class ObtenerTareasCreadasCommand implements IQueryResultCommand<List<ComboListItem>>{
    
    private final ICommonRepository repository;
    private final String filtro;
    private List<ComboListItem> salida;
        
    public ObtenerTareasCreadasCommand(ICommonRepository repository,String filtro)
    {
        this.repository = repository;
        this.filtro = filtro;
    }
    
    @Override
    public List<ComboListItem> getResult() { 
        return salida;
    }

    @Override
    public void execute() throws Exception {
     
       salida =  this.repository.finAllTareasCreadas(filtro);
        
    }
}
