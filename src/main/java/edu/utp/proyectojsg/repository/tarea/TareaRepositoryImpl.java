package edu.utp.proyectojsg.repository.tarea;

import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.dao.tarea.ITareaDAO;
import edu.utp.proyectojsg.dao.tarea.TareaDAOJdbcImpl;
import edu.utp.proyectojsg.models.BitacoraTareaModel;
import edu.utp.proyectojsg.models.TareaModel;
import java.util.List;


public class TareaRepositoryImpl implements ITareaRepository{

    private ITareaDAO dao;
    
    public TareaRepositoryImpl()
    {
        this.dao = new TareaDAOJdbcImpl();
    }
    
    
    @Override
    public void add(TareaModel entity) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public TareaModel getById(Integer id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<TareaModel> getAll(String filters) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(TareaModel entity) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void delete(Integer id) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public ResponsePaginador<TareaModel> findAllPagination(String filter, int page, int pageItems) throws Exception {

         return this.dao.findAllPagination(filter, page, pageItems);
    }

    @Override
    public List<BitacoraTareaModel> finAllBitacoraTarea(int tarea) throws Exception {
        return this.dao.finAllBitacoraTarea(tarea);
    }
    
    
    
}
