package edu.utp.proyectojsg.repository.trabajador;

import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.dao.trabajador.ITrabajadorDAO;
import edu.utp.proyectojsg.dao.trabajador.TrabajadorDAOJdbcImpl;
import edu.utp.proyectojsg.models.EmpleadoModel;
import edu.utp.proyectojsg.repository.ObservableRepository;
import java.util.List;


public class TrabajadorRepositoryImpl extends ObservableRepository implements ITrabajadorRepository{

    private ITrabajadorDAO dao;
    public TrabajadorRepositoryImpl()
    {
        this.dao = new TrabajadorDAOJdbcImpl();
    }
    
    
    @Override
    public void add(EmpleadoModel entity) throws Exception {
    
        this.dao.save(entity);
        notifyObservers();
        
    }

    @Override
    public EmpleadoModel getById(String id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmpleadoModel> getAll(String filters) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(EmpleadoModel entity) throws Exception {
    
        this.dao.update(entity);
        notifyObservers();
        
    }

    @Override
    public void delete(String id) throws Exception{
    
        this.dao.delete(id);
        notifyObservers();
        
    }
    
    @Override
    public void toogleBloqueado(String id) throws Exception
    {
        this.dao.toogleBloqueado(id);
        notifyObservers();
    }

    @Override
    public ResponsePaginador<EmpleadoModel> findAllPagination(String filter, int page, int pageItems) throws Exception {
     
        return this.dao.findAllPagination(filter, page, pageItems);
        
    }

    @Override
    public boolean iniciarSesion(String usuario, String clave) throws Exception {
        return this.dao.iniciarSesion(usuario, clave);
    }

    @Override
    public void cambiarClave(String claveActual, String claveNueva, String claveNueva2) throws Exception {
        this.dao.cambiarClave(claveActual, claveNueva, claveNueva2);
    }
    
    
    
    
    
}
