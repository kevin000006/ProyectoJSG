package edu.utp.proyectojsg.dao.equipo;

import edu.utp.proyectojsg.dao.IGenericDAO;
import edu.utp.proyectojsg.models.EquipoModel;
import java.sql.SQLException;

public interface IEquipoDAO extends  IGenericDAO<EquipoModel, Integer>{
    
    void AsignarColaborador(int equipo, String colaborado) throws SQLException;
    void RemoverColaborador(int equipo, String colaborado) throws SQLException;
    
}
