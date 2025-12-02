package edu.utp.proyectojsg.dao.tarea;

import edu.utp.proyectojsg.dao.IGenericDAO;
import edu.utp.proyectojsg.models.BitacoraTareaModel;
import edu.utp.proyectojsg.models.DashboardResumen;
import edu.utp.proyectojsg.models.TareaModel;
import java.sql.SQLException;
import java.util.List;


public interface ITareaDAO extends  IGenericDAO<TareaModel, Integer>{
    
    List<BitacoraTareaModel> finAllBitacoraTarea(int tarea)throws SQLException;
    
    void CambiarEstadoTarea(int tarea, int nuevoEstado, String comentario)throws SQLException;
    
    List<TareaModel> ListarTareasActivasXEquipo(int equipo)throws SQLException;
    
    List<TareaModel> ListarTareasActivasXColaboradorEquipo(String colaborador,int equipo)throws SQLException;
    
    void AsignarResponsableTarea(int equipo, int tarea, String responsable) throws SQLException;
    
    DashboardResumen obtenerDashboradTareas()throws SQLException;
    
    
}
