package edu.utp.proyectojsg.dao.common;

import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.ComboListItemString;
import java.sql.SQLException;
import java.util.List;


public interface ICommonDAO {
    List<ComboListItem> finAllComboProfesion() throws SQLException;
    List<ComboListItem> finAllComboPerfiles() throws SQLException;
    List<ComboListItem> finAllComboEstadoTarea() throws SQLException;
    List<ComboListItem> finAllComboPrioridadTarea() throws SQLException;
    
    List<ComboListItemString> finAllComboSupervisoresLibres(String supervisor) throws SQLException;
    List<ComboListItemString> finAllComboColaboradoresLibres(String filtro) throws SQLException;
    List<ComboListItemString> finAllComboColaboradoresXEquipo(int equipo) throws SQLException;
    
    
    List<ComboListItem> finAllTareasCreadas(String filtro)throws SQLException;
    List<ComboListItem> finAllTareasEquipo(int equipo)throws SQLException;
    
    
    List<ComboListItem> finAllFlujoDestino(int estadoOrigen,int perfil)throws SQLException;
    
    
}
