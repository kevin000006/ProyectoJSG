
package edu.utp.proyectojsg.command.tarea;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.models.BitacoraTareaModel;
import edu.utp.proyectojsg.repository.tarea.ITareaRepository;
import java.util.List;

public class ObtenerBitacoraTareaCommand implements IQueryResultCommand<List<BitacoraTareaModel>>{
    
    private final ITareaRepository repository; 
    private  List<BitacoraTareaModel> salida;
    private final int entrada;
    
    public ObtenerBitacoraTareaCommand(ITareaRepository repository,int tarea)
    {
        this.repository = repository;
        this.entrada = tarea;
    }

    @Override
    public List<BitacoraTareaModel> getResult() {
        return salida;
    }

    @Override
    public void execute() throws Exception {
        salida = this.repository.finAllBitacoraTarea(entrada);
    }
    
    
    
    
    
    
}
