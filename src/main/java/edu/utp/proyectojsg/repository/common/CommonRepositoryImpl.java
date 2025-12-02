package edu.utp.proyectojsg.repository.common;

import edu.utp.proyectojsg.dao.common.CommonDAOJdbcImpl;
import edu.utp.proyectojsg.dao.common.ICommonDAO;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.ComboListItemString;
import java.util.List;


public class CommonRepositoryImpl implements ICommonRepository{

    private ICommonDAO dao;
    
    public CommonRepositoryImpl()
    {
        this.dao = new CommonDAOJdbcImpl();
    }
    
    @Override
    public List<ComboListItem> finAllComboProfesion() throws Exception {
    
        return dao.finAllComboProfesion();
        
    }

    @Override
    public List<ComboListItem> finAllComboPerfiles() throws Exception {
    
        return dao.finAllComboPerfiles();
        
    }

    @Override
    public List<ComboListItem> finAllComboEstadoTarea() throws Exception {
        return dao.finAllComboEstadoTarea();   
    }

    @Override
    public List<ComboListItem> finAllComboPrioridadTarea() throws Exception {
        return dao.finAllComboPrioridadTarea();
    }

    @Override
    public List<ComboListItemString> finAllComboSupervisoresLibres(String supervisor) throws Exception {
        return dao.finAllComboSupervisoresLibres(supervisor);
    }

    @Override
    public List<ComboListItemString> finAllComboColaboradoresLibres(String filtro) throws Exception {
        return this.dao.finAllComboColaboradoresLibres(filtro);
    }

    @Override
    public List<ComboListItemString> finAllComboColaboradoresXEquipo(int equipo) throws Exception {
        return this.dao.finAllComboColaboradoresXEquipo(equipo);
    }

    @Override
    public List<ComboListItem> finAllTareasCreadas(String filtro) throws Exception {
        return this.dao.finAllTareasCreadas(filtro);
    }

    @Override
    public List<ComboListItem> finAllTareasEquipo(int equipo) throws Exception {
        return this.dao.finAllTareasEquipo(equipo);
    }

    @Override
    public List<ComboListItem> finAllFlujoDestino(int estadoOrigen, int perfil) throws Exception {
       
        return this.dao.finAllFlujoDestino(estadoOrigen, perfil);
    }
    
    
    
    
    
}
