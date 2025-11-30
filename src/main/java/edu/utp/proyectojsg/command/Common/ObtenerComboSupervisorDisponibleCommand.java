
package edu.utp.proyectojsg.command.Common;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.ComboListItemString;
import edu.utp.proyectojsg.repository.common.ICommonRepository;
import java.util.List;

public class ObtenerComboSupervisorDisponibleCommand implements IQueryResultCommand<List<ComboListItemString>>{
    
    private final ICommonRepository repository;
    private String entrada;
    private List<ComboListItemString> salida;
    
    public ObtenerComboSupervisorDisponibleCommand(ICommonRepository repository,String entrada )
    {
        this.repository = repository;
        this.entrada = entrada;
    }
    
     @Override
    public List<ComboListItemString> getResult() { 
        return salida;
    }

    @Override
    public void execute() throws Exception {
     
       salida =  this.repository.finAllComboSupervisoresLibres(entrada);
    }
    
}
