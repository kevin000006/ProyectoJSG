
package edu.utp.proyectojsg.command.trabajador;

import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.repository.trabajador.ITrabajadorRepository;


public class IniciarSesionCommand implements IQueryResultCommand<Boolean>{
    
    private final ITrabajadorRepository repository;
    private final String usuario;
    private final String clave;
    private boolean salida;
    
    public IniciarSesionCommand(ITrabajadorRepository repository,String usuario, String clave)
    {
        this.repository = repository;
        this.usuario = usuario;
        this.clave = clave;
    }

    @Override
    public Boolean getResult() {
        return salida;
    }

    @Override
    public void execute() throws Exception {
        salida = repository.iniciarSesion(usuario, clave);
    }
    
    
    
    
    
}
