package edu.utp.proyectojsg.controller;

import edu.utp.proyectojsg.command.Common.ObtenerColaboradoresDisponiblesCommand;
import edu.utp.proyectojsg.command.Common.ObtenerColaboradoresEquipoCommand;
import edu.utp.proyectojsg.command.Common.ObtenerComboEstadoTareaCommand;
import edu.utp.proyectojsg.command.Common.ObtenerComboEstadosDestinoCommand;
import edu.utp.proyectojsg.command.Common.ObtenerComboPerfilCommand;
import edu.utp.proyectojsg.command.Common.ObtenerComboPridadTareaCommand;
import edu.utp.proyectojsg.command.IQueryResultCommand;
import edu.utp.proyectojsg.command.Common.ObtenerComboProfesionCommand;
import edu.utp.proyectojsg.command.Common.ObtenerComboSupervisorDisponibleCommand;
import edu.utp.proyectojsg.command.Common.ObtenerTareaEquipoCommand;
import edu.utp.proyectojsg.command.Common.ObtenerTareasCreadasCommand;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.ComboListItemString;
import edu.utp.proyectojsg.repository.common.CommonRepositoryImpl;
import edu.utp.proyectojsg.repository.common.ICommonRepository;
import edu.utp.proyectojsg.repository.profesion.IProfesionRepository;
import edu.utp.proyectojsg.repository.profesion.ProfesionRepositoryImpl;
import java.util.ArrayList;
import java.util.List;


public class CommonController {
    
     public ICommonRepository commonRepository;
 
     public CommonController()
     {
         commonRepository = new CommonRepositoryImpl();
     }
     
     public List<ComboListItem> GetComboProfesiones()throws Exception
     {
         try {
             
             IQueryResultCommand<List<ComboListItem>> command = new ObtenerComboProfesionCommand(commonRepository);
             command.execute();
             
             List<ComboListItem> result=  command.getResult();

             
             return result;
             
         } catch (Exception e) {
             throw new Exception("Un error ocurrio al tratar de obtener las profesiones");
         }
     }
     
     public List<ComboListItem> GetComboPerfiles()throws Exception
     {
         try {
             
             IQueryResultCommand<List<ComboListItem>> command = new ObtenerComboPerfilCommand(commonRepository);
             command.execute();
             
             List<ComboListItem> result=  command.getResult();

             
             return result;
             
         } catch (Exception e) {
             throw new Exception("Un error ocurrio al tratar de obtener los perfiles");
         }
     }
     
     public List<ComboListItem> GetComboEstadoTarea()throws Exception
     {
         try {
             
             IQueryResultCommand<List<ComboListItem>> command = new ObtenerComboEstadoTareaCommand(commonRepository);
             command.execute();
             
             List<ComboListItem> result=  command.getResult();

             
             return result;
             
         } catch (Exception e) {
             throw new Exception("Un error ocurrio al tratar de obtener los estados de las tareas");
         }
     }
     
     public List<ComboListItem> GetComboPrioridadTarea()throws Exception
     {
         try {
             
             IQueryResultCommand<List<ComboListItem>> command = new ObtenerComboPridadTareaCommand(commonRepository);
             command.execute();
             
             List<ComboListItem> result=  command.getResult();

             
             return result;
             
         } catch (Exception e) {
             throw new Exception("Un error ocurrio al tratar de obtener las prioridades dela tarea");
         }
     }
     
     public List<ComboListItemString> GetComboSupervisoresDisponibles(String supervisor)throws Exception
     {
         try {
             
             IQueryResultCommand<List<ComboListItemString>> command = new ObtenerComboSupervisorDisponibleCommand(commonRepository,supervisor);
             command.execute();
             
             List<ComboListItemString> result=  command.getResult();

             
             return result;
             
         } catch (Exception e) {
             throw new Exception("Un error ocurrio al tratar de obtener los supervisores disponibles");
         }
     }
     
    public List<ComboListItemString> GetColaboradoresDisponibles(String filtro)throws Exception
    {
        try {

            IQueryResultCommand<List<ComboListItemString>> command = new ObtenerColaboradoresDisponiblesCommand(commonRepository,filtro);
            command.execute();

            List<ComboListItemString> result=  command.getResult();


            return result;

        } catch (Exception e) {
            throw new Exception("Un error ocurrio al tratar de obtener los colaboradores disponibles");
        }
    }
    
    public List<ComboListItemString> GetColaboradoresXEquipo(int equipo)throws Exception
    {
        try {

            IQueryResultCommand<List<ComboListItemString>> command = new ObtenerColaboradoresEquipoCommand(commonRepository,equipo);
            command.execute();

            List<ComboListItemString> result=  command.getResult();


            return result;

        } catch (Exception e) {
            throw new Exception("Un error ocurrio al tratar de obtener los colaboradores del equipo");
        }
    }
    
    
    public List<ComboListItem> GetTareasCreadasLibres(String filtro)throws Exception
    {
        try {

            IQueryResultCommand<List<ComboListItem>> command = new ObtenerTareasCreadasCommand(commonRepository,filtro);
            command.execute();

            List<ComboListItem> result=  command.getResult();


            return result;

        } catch (Exception e) {
            throw new Exception("Un error ocurrio al tratar de obtener las tareas");
        }
    }
    
    public List<ComboListItem> GetTareasXEquipo(int equipo)throws Exception
    {
        try {

            IQueryResultCommand<List<ComboListItem>> command = new ObtenerTareaEquipoCommand(commonRepository,equipo);
            command.execute();

            List<ComboListItem> result=  command.getResult();


            return result;

        } catch (Exception e) {
            throw new Exception("Un error ocurrio al tratar de obtener las tareas del equipo");
        }
    }
    
    public List<ComboListItem> GetEstadosDestinoTarea(int prefil, int estado) throws Exception
    {
        try {
            IQueryResultCommand<List<ComboListItem>> command = new ObtenerComboEstadosDestinoCommand(commonRepository, estado, prefil);
           command.execute();
           return command.getResult();
        } catch (Exception e) {
             throw new Exception(e.getMessage());
        }
    }
     
     
}
