package edu.utp.proyectojsg.repository.prioridadTarea;

import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.dao.prioridadTarea.IPrioridadTareaDAO;
import edu.utp.proyectojsg.dao.prioridadTarea.PrioridadTareaDAOJdbcImpl;
import edu.utp.proyectojsg.models.PrioridadTareaModel;
import edu.utp.proyectojsg.repository.ObservableRepository;
import java.util.List;


public class PrioridadTareaRepositoryImpl extends ObservableRepository implements IPrioridadTareaRepository{

    private IPrioridadTareaDAO dao;
    
    public PrioridadTareaRepositoryImpl(){
        this.dao = new PrioridadTareaDAOJdbcImpl();
    }
    
    @Override
    public void add(PrioridadTareaModel entity) throws Exception {
        this.dao.save(entity);
        notifyObservers();
         }

    @Override
    public PrioridadTareaModel getById(Integer id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<PrioridadTareaModel> getAll(String filters) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(PrioridadTareaModel entity) throws Exception {
    
        this.dao.update(entity);
        notifyObservers();
        
    }

    @Override
    public void delete(Integer id) throws Exception {
    
        this.dao.delete(id);
        notifyObservers();
    }

    @Override
    public ResponsePaginador<PrioridadTareaModel> findAllPagination(String filter, int page, int pageItems) throws Exception {
        return this.dao.findAllPagination(filter, page, pageItems);
    }
    
}
