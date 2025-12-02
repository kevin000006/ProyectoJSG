package edu.utp.proyectojsg.repository.common;

import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.ComboListItemString;
import java.util.List;


public interface ICommonRepository {
    List<ComboListItem> finAllComboProfesion() throws Exception;
    List<ComboListItem> finAllComboPerfiles() throws Exception;
    List<ComboListItem> finAllComboEstadoTarea() throws Exception;
    List<ComboListItem> finAllComboPrioridadTarea() throws Exception;
    
    List<ComboListItemString> finAllComboSupervisoresLibres(String supervisor) throws Exception;
    List<ComboListItemString> finAllComboColaboradoresLibres(String filtro) throws Exception;
    List<ComboListItemString> finAllComboColaboradoresXEquipo(int equipo) throws Exception;
    
    
    List<ComboListItem> finAllTareasCreadas(String filtro)throws Exception;
    List<ComboListItem> finAllTareasEquipo(int equipo)throws Exception;
    
    List<ComboListItem> finAllFlujoDestino(int estadoOrigen, int perfil) throws Exception;
}
