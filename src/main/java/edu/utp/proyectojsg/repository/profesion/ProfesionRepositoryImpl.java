package edu.utp.proyectojsg.repository.profesion;

import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.dao.profesion.IProfesionDAO;
import edu.utp.proyectojsg.dao.profesion.ProfesionDAOJdbcImpl;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.ProfesionModel;
import edu.utp.proyectojsg.repository.ObservableRepository;
import java.sql.SQLException;
import java.util.List;


public class ProfesionRepositoryImpl extends ObservableRepository implements IProfesionRepository{

    private IProfesionDAO dao;
    
    public ProfesionRepositoryImpl()
    {
        this.dao = new ProfesionDAOJdbcImpl();
    }
    
    @Override
    public void add(ProfesionModel entity) throws Exception {
    
        dao.save(entity);
        notifyObservers();
    }

    @Override
    public ProfesionModel getById(Integer id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<ProfesionModel> getAll(String filters) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(ProfesionModel entity) throws Exception {
        dao.update(entity);
        notifyObservers();
    }

    @Override
    public void delete(Integer id) throws Exception {
    
        dao.delete(id);
        notifyObservers();
    }

    @Override
    public ResponsePaginador<ProfesionModel> findAllPagination(String filter, int page, int pageItems) throws Exception {
        return dao.findAllPagination(filter, page, pageItems);
    }

    
    
    
    
    
}
