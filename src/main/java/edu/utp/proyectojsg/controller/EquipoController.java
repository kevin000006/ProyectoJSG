package edu.utp.proyectojsg.controller;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.command.equipo.AsignarColaboradorCommand;
import edu.utp.proyectojsg.command.equipo.EditarEquipoCommand;
import edu.utp.proyectojsg.command.equipo.NuevoEquipoCommand;
import edu.utp.proyectojsg.command.equipo.ObtenerEquipoPaginadoCommand;
import edu.utp.proyectojsg.command.equipo.RemoverColaboradorCommand;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.EquipoModel;
import edu.utp.proyectojsg.repository.equipo.EquipoRepositoryImpl;
import edu.utp.proyectojsg.repository.equipo.IEquipoRepository;


public class EquipoController {
    
    public IEquipoRepository equipoRepository;
    
    public EquipoController()
    {
        this.equipoRepository = new EquipoRepositoryImpl();
    }
    
    public ResponsePaginador<EquipoModel> GetEquiposPaginado(String filtro, int page, int pageItems) throws Exception
    {
        try {
            IQueryResultCommand<ResponsePaginador<EquipoModel>> command = 
                new ObtenerEquipoPaginadoCommand(equipoRepository,filtro,page,pageItems); 
        
        command.execute();
        return command.getResult();
        } catch (Exception e) {            
         throw new Exception("Un error ocurrio al tratar de obtener los equipos");
        }        
        
    }
    
    public void Registrar(EquipoModel entity) throws Exception
    {
        try {
            ICommand command = new NuevoEquipoCommand(equipoRepository, entity);            
            command.execute();                    
                    
        } catch (Exception e) {
           throw new Exception(e.getMessage());
        }
    }
    
    public void Editar(EquipoModel entity) throws Exception
    {
        try {
            ICommand command = new EditarEquipoCommand(equipoRepository, entity);            
            command.execute();                    
                    
        } catch (Exception e) {
           throw new Exception(e.getMessage());
        }
    }
    
    public void AsignarColaborador(int equipo, String colaborador)throws Exception
    {
        try {
            
            ICommand command = new AsignarColaboradorCommand(equipoRepository, equipo, colaborador);
            command.execute();
            
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
    
    public void RemoverColaborador(int equipo, String colaborador)throws Exception
    {
        try {
            
            ICommand command = new RemoverColaboradorCommand(equipoRepository, equipo, colaborador);
            command.execute();
            
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
    
    
    
}
