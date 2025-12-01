package edu.utp.proyectojsg.repository.equipo;

import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.dao.equipo.EquipoDAOJdbcImpl;
import edu.utp.proyectojsg.dao.equipo.IEquipoDAO;
import edu.utp.proyectojsg.models.EmpeladoInEquipoModel;
import edu.utp.proyectojsg.models.EquipoModel;
import edu.utp.proyectojsg.repository.ObservableRepository;
import java.util.List;


public class EquipoRepositoryImpl  extends ObservableRepository  implements IEquipoRepository{

    private IEquipoDAO dao;
    
    public EquipoRepositoryImpl()
    {
        this.dao = new EquipoDAOJdbcImpl();
    }
    
    @Override
    public void add(EquipoModel entity) throws Exception {
        this.dao.save(entity);
        notifyObservers();
    }

    @Override
    public EquipoModel getById(Integer id) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EquipoModel> getAll(String filters) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(EquipoModel entity) throws Exception {
        this.dao.update(entity);
        notifyObservers();
    }

    @Override
    public void delete(Integer id) throws Exception {
        this.dao.delete(id);
        notifyObservers();
    }

    @Override
    public ResponsePaginador<EquipoModel> findAllPagination(String filter, int page, int pageItems) throws Exception {
        return this.dao.findAllPagination(filter, page, pageItems);
    }

    @Override
    public void AsignarColaborador(int equipo, String colaborado) throws Exception {
        this.dao.AsignarColaborador(equipo, colaborado);
    }

    @Override
    public void RemoverColaborador(int equipo, String colaborado) throws Exception {
        this.dao.RemoverColaborador(equipo, colaborado);
    }

    @Override
    public void AsignarTarea(int equipo, int tarea) throws Exception {
        this.dao.AsignarTarea(equipo, tarea);
    }

    @Override
    public void RemoverTarea(int equipo, int tarea) throws Exception {
        this.dao.RemoverTarea(equipo, tarea);
    }

    @Override
    public List<EmpeladoInEquipoModel> EmpleadosXEquipo(int equipo) throws Exception {
        return this.dao.EmpleadosXEquipo(equipo);
    }

    @Override
    public void AsignarResponsableTarea(int equipo, int tarea, String responsable) throws Exception {
         this.dao.AsignarResponsableTarea(equipo, tarea, responsable);
    }
    
    
    
    
    
    
}
