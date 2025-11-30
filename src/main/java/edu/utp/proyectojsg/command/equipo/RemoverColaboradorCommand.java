package edu.utp.proyectojsg.command.equipo;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.repository.equipo.IEquipoRepository;


public class RemoverColaboradorCommand implements ICommand{
    
    private final IEquipoRepository repository;
    private final int equipo;
    private final String colaborador;
    
    public RemoverColaboradorCommand(IEquipoRepository repository,int equipo,String colaborador)
    {
        this.repository = repository;
        this.equipo = equipo;
        this.colaborador = colaborador;
        
    }

    @Override
    public void execute() throws Exception {
      this.repository.RemoverColaborador(equipo, colaborador);
    } 
    
    
}
