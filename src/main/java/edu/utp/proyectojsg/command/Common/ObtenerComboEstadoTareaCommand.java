package edu.utp.proyectojsg.command.Common;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.repository.common.ICommonRepository;
import java.util.List;

public class ObtenerComboEstadoTareaCommand implements IQueryResultCommand<List<ComboListItem>>{
    
    private final ICommonRepository repository;
    private List<ComboListItem> salida;
    
     public ObtenerComboEstadoTareaCommand(ICommonRepository repository)
    {
        this.repository = repository;
    }
    
    @Override
    public List<ComboListItem> getResult() { 
        return salida;
    }

    @Override
    public void execute() throws Exception {
     
       salida =  this.repository.finAllComboEstadoTarea();
    }
        
}
