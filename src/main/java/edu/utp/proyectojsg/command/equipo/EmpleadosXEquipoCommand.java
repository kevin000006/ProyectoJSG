
package edu.utp.proyectojsg.command.equipo;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.models.EmpeladoInEquipoModel;
import edu.utp.proyectojsg.repository.equipo.IEquipoRepository;
import java.util.List;


public class EmpleadosXEquipoCommand implements IQueryResultCommand<List<EmpeladoInEquipoModel>>{
    
    private final IEquipoRepository repository;
    private final int entrada;
    private List<EmpeladoInEquipoModel> salida;
    
    public EmpleadosXEquipoCommand(IEquipoRepository repository, int equipo)
    {
        this.repository = repository;
        this.entrada = equipo;
    }

    @Override
    public List<EmpeladoInEquipoModel> getResult() {
        return salida;
    }

    @Override
    public void execute() throws Exception {
       salida =  this.repository.EmpleadosXEquipo(entrada);
    }

    
     
    
    
    


}
