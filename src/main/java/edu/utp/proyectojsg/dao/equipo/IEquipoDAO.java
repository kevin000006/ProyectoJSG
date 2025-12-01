package edu.utp.proyectojsg.dao.equipo;

import edu.utp.proyectojsg.dao.IGenericDAO;
import edu.utp.proyectojsg.models.EmpeladoInEquipoModel;
import edu.utp.proyectojsg.models.EquipoModel;
import java.sql.SQLException;
import java.util.List;

public interface IEquipoDAO extends  IGenericDAO<EquipoModel, Integer>{
    
    void AsignarColaborador(int equipo, String colaborado) throws SQLException;
    void RemoverColaborador(int equipo, String colaborado) throws SQLException;
    
    
    void AsignarTarea(int equipo, int tarea) throws SQLException;
    void RemoverTarea(int equipo, int tarea) throws SQLException;
    
    List<EmpeladoInEquipoModel> EmpleadosXEquipo(int equipo)throws SQLException;
    
    void AsignarResponsableTarea(int equipo, int tarea, String responsable) throws SQLException;
    
    
    
}
