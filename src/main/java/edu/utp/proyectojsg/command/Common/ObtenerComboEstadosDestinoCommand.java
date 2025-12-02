package edu.utp.proyectojsg.command.Common;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.repository.common.ICommonRepository;
import java.util.List;


public class ObtenerComboEstadosDestinoCommand implements IQueryResultCommand<List<ComboListItem>>{
    
    private final ICommonRepository repository;
    private final int estado;
    private final int perfil;
    private List<ComboListItem> salida;
    
    public ObtenerComboEstadosDestinoCommand(ICommonRepository repository,int estado, int perfil )
    {
         this.repository = repository;
         this.estado = estado;
         this.perfil = perfil;
    }
    @Override
    public List<ComboListItem> getResult() { 
        return salida;
    }

    @Override
    public void execute() throws Exception {
     
       salida =  this.repository.finAllFlujoDestino(estado, perfil);
    }
}
