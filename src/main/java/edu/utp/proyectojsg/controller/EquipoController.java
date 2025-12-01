package edu.utp.proyectojsg.controller;

import edu.utp.proyectojsg.command.ICommand;
import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.command.equipo.AsignarColaboradorCommand;
import edu.utp.proyectojsg.command.equipo.AsignarResponsableTareaCommand;
import edu.utp.proyectojsg.command.equipo.AsignarTareaCommand;
import edu.utp.proyectojsg.command.equipo.EditarEquipoCommand;
import edu.utp.proyectojsg.command.equipo.EmpleadosXEquipoCommand;
import edu.utp.proyectojsg.command.equipo.NuevoEquipoCommand;
import edu.utp.proyectojsg.command.equipo.ObtenerEquipoPaginadoCommand;
import edu.utp.proyectojsg.command.equipo.RemoverColaboradorCommand;
import edu.utp.proyectojsg.command.equipo.RemoverTareaCommand;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.EmpeladoInEquipoModel;
import edu.utp.proyectojsg.models.EquipoModel;
import edu.utp.proyectojsg.repository.equipo.EquipoRepositoryImpl;
import edu.utp.proyectojsg.repository.equipo.IEquipoRepository;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;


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
    
    public void AsignarTarea(int equipo, int tarea)throws Exception
    {
        try {
             ICommand command = new AsignarTareaCommand(equipoRepository, equipo, tarea);
             command.execute();
             
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
    
    public void RemoverTarea(int equipo, int tarea)throws Exception
    {
        try {
             ICommand command = new RemoverTareaCommand(equipoRepository, equipo, tarea);
             command.execute();
             
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
    
    
    public void AsignarResponsableTarea(int equipo, int tareaa, String responsable)throws Exception
    {
        try {
            // AsignarResponsableTareaCommand
            ICommand command = new AsignarResponsableTareaCommand(equipoRepository, equipo, tareaa, responsable);
            command.execute();
            
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
    
    public List<EmpeladoInEquipoModel> GetEmpleadoXEquipo(int equipo)throws Exception
    {
        try {
            
            IQueryResultCommand<List<EmpeladoInEquipoModel>> command =
                    new EmpleadosXEquipoCommand(equipoRepository, equipo);
            
            command.execute();
            return command.getResult();
            
        } catch (Exception e) {
            throw new Exception(e.getMessage());
        }
    }
    
    
}
