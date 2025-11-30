package edu.utp.proyectojsg.command.trabajador;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.repository.trabajador.ITrabajadorRepository;

public class EliminarTrabajadorCommand implements ICommand{
    
    private final ITrabajadorRepository repository;
    private String entrada;
    
    public EliminarTrabajadorCommand(ITrabajadorRepository repository,String entrada)
    {
        this.repository = repository;
        this.entrada = entrada;
    }
    
    @Override
    public void execute() throws Exception {
    
        this.repository.delete(entrada);
    }
    
    
}
