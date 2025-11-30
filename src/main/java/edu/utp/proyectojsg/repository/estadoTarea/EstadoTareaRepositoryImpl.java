package edu.utp.proyectojsg.repository.estadoTarea;

import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.dao.estadoTarea.EstadoTareaDAOJdbcImpl;
import edu.utp.proyectojsg.dao.estadoTarea.IEstadoTareaDAO;
import edu.utp.proyectojsg.models.EstadoTareaModel;
import edu.utp.proyectojsg.repository.ObservableRepository;
import java.util.List;


public class EstadoTareaRepositoryImpl extends ObservableRepository implements IEstadoTareaRepository{

    private IEstadoTareaDAO dao;
    
    public EstadoTareaRepositoryImpl()
    {
        this.dao = new EstadoTareaDAOJdbcImpl();
    }
    
    @Override
    public void add(EstadoTareaModel entity) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public EstadoTareaModel getById(Integer id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EstadoTareaModel> getAll(String filters) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(EstadoTareaModel entity) throws Exception {
    
        this.dao.update(entity);
        notifyObservers();
        
    }

    @Override
    public void delete(Integer id) throws Exception {
    
        this.dao.delete(id);
        notifyObservers();
        
    }

    @Override
    public ResponsePaginador<EstadoTareaModel> findAllPagination(String filter, int page, int pageItems) throws Exception {

       return this.dao.findAllPagination(filter, page, pageItems);
        
    }
    
    
    
}
