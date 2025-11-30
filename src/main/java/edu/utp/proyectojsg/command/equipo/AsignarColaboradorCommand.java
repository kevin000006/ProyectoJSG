package edu.utp.proyectojsg.command.equipo;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.repository.equipo.IEquipoRepository;


public class AsignarColaboradorCommand implements ICommand{
    
    private final IEquipoRepository repository;
    private final int equipo;
    private final String colaborador;
    
    public AsignarColaboradorCommand(IEquipoRepository repository,int equipo,String colaborador)
    {
        this.repository = repository;
        this.equipo = equipo;
        this.colaborador = colaborador;
        
    }

    @Override
    public void execute() throws Exception {
      this.repository.AsignarColaborador(equipo, colaborador);
    } 
    
    
}
