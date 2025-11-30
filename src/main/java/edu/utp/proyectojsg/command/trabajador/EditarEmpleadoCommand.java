package edu.utp.proyectojsg.command.trabajador;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.models.EmpleadoModel;
import edu.utp.proyectojsg.repository.trabajador.ITrabajadorRepository;


public class EditarEmpleadoCommand implements ICommand{
    
    private final ITrabajadorRepository repository;
    private EmpleadoModel entrada;
    
    public EditarEmpleadoCommand(ITrabajadorRepository repository, EmpleadoModel entrada)
    {
        this.repository = repository;
        this.entrada = entrada;
    }
    
    @Override
    public void execute() throws Exception {
    
        this.repository.update(entrada);
    }
    
    
    
}
