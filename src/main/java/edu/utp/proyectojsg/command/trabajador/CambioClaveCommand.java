package edu.utp.proyectojsg.command.trabajador;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.repository.trabajador.ITrabajadorRepository;


public class CambioClaveCommand implements ICommand{
    
    private final ITrabajadorRepository repository;
    private final String claveActual, nuevaClave, nuevaClave2;
    
    public CambioClaveCommand(ITrabajadorRepository repository, String claveActual, String nuevaClave, String nuevaClave2)
    {
        this.repository = repository;
        this.claveActual = claveActual;
        this.nuevaClave = nuevaClave;
        this.nuevaClave2 = nuevaClave2;
    }

    @Override
    public void execute() throws Exception {
        this.repository.cambiarClave(claveActual, nuevaClave, nuevaClave2);
    }
    
    
    
    
    
}
