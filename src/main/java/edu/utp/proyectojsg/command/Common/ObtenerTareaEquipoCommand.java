package edu.utp.proyectojsg.command.Common;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.repository.common.ICommonRepository;
import java.util.List;


public class ObtenerTareaEquipoCommand implements IQueryResultCommand<List<ComboListItem>>{
    
    private final ICommonRepository repository;
    private final int equipo;
    private List<ComboListItem> salida;
    
    public ObtenerTareaEquipoCommand(ICommonRepository repository,int equipo)
    {
        this.repository = repository;
        this.equipo = equipo;
    }
    
    @Override
    public List<ComboListItem> getResult() { 
        return salida;
    }

    @Override
    public void execute() throws Exception {
     
       salida =  this.repository.finAllTareasEquipo(equipo);
        
    }
    
    
}
