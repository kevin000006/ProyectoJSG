package edu.utp.proyectojsg.repository.tarea;

import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.dao.tarea.ITareaDAO;
import edu.utp.proyectojsg.dao.tarea.TareaDAOJdbcImpl;
import edu.utp.proyectojsg.models.BitacoraTareaModel;
import edu.utp.proyectojsg.models.DashboardResumen;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.repository.ObservableRepository;
import java.util.List;


public class TareaRepositoryImpl extends ObservableRepository implements ITareaRepository{

    private ITareaDAO dao;
    
    public TareaRepositoryImpl()
    {
        this.dao = new TareaDAOJdbcImpl();
    }
    
    
    @Override
    public void add(TareaModel entity) throws Exception {
        this.dao.save(entity);
        notifyObservers();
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
    
        this.dao.update(entity);
        notifyObservers();
        
    }

    @Override
    public void delete(Integer id) throws Exception {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void CambiarEstadoTarea(int tarea, int nuevoEstado, String comentario) throws Exception {
    
        this.dao.CambiarEstadoTarea(tarea, nuevoEstado, comentario);
        notifyObservers();
        
    }
        
    @Override
    public ResponsePaginador<TareaModel> findAllPagination(String filter, int page, int pageItems) throws Exception {

         return this.dao.findAllPagination(filter, page, pageItems);
    }

    @Override
    public List<BitacoraTareaModel> finAllBitacoraTarea(int tarea) throws Exception {
        return this.dao.finAllBitacoraTarea(tarea);
    }
    
    @Override
    public List<TareaModel> ListarTareasActivasXEquipo(int equipo)throws Exception
    {
        return this.dao.ListarTareasActivasXEquipo(equipo);
    }

    @Override
    public List<TareaModel> ListarTareasActivasXColaboradorEquipo(String colaborador, int equipo) throws Exception {
        return this.dao.ListarTareasActivasXColaboradorEquipo(colaborador, equipo);
    }

    @Override
    public void AsignarResponsableTarea(int equipo, int tarea, String responsable) throws Exception {
         this.dao.AsignarResponsableTarea(equipo, tarea, responsable);
         notifyObservers();
    }

    @Override
    public DashboardResumen obtenerDashboradTareas() throws Exception {
      return  this.dao.obtenerDashboradTareas();
    }

   
    
    
    
    
}
