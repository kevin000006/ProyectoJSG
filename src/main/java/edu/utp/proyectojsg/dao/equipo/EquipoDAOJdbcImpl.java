package edu.utp.proyectojsg.dao.equipo;

import edu.utp.proyectojsg.core.DatabaseConnectionManager;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.EmpeladoInEquipoModel;
import edu.utp.proyectojsg.models.EmpleadoModel;
import edu.utp.proyectojsg.models.EquipoModel;
import edu.utp.proyectojsg.models.ProfesionModel;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;


public class EquipoDAOJdbcImpl implements IEquipoDAO{

    @Override
    public void save(EquipoModel entity) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_RegistrarEquipo (?,?,?)");
            cs.setString(1, entity.getNombre());
            cs.setString(2, entity.getDescripcion());
            cs.setString(3, entity.getSupervisor().getCodigo());
              
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
    }

    @Override
    public EquipoModel findById(Integer id) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EquipoModel> findAll(String filter) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(EquipoModel entity) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_ActualizarEquipo (?,?,?,?)");
            cs.setInt(1, entity.getCodigo());
            cs.setString(2, entity.getNombre());
            cs.setString(3, entity.getDescripcion());
            cs.setString(4, entity.getSupervisor().getCodigo());
              
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
    }

    @Override
    public void delete(Integer id) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_ToggleEstadoEquipo (?)");
            cs.setInt(1, id);
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
    }

    @Override
    public ResponsePaginador<EquipoModel> findAllPagination(String filter, int page, int pageItems) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        ResponsePaginador<EquipoModel> resultado = new ResponsePaginador();
        
        
         try {
            
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Equipo_Paginado(?,?,?,?)");
            cs.setString(1, filter);
            cs.setInt(2, page);
            cs.setInt(3, pageItems);
            cs.registerOutParameter(4, Types.INTEGER);
            
            rs = cs.executeQuery();            
            while (rs.next()) {                
                resultado.getData().add(mapResultToEquipo(rs));                
            }
            
            resultado.setTotal(cs.getInt(4));
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }

    @Override
    public void AsignarColaborador(int equipo, String colaborado) throws SQLException {
        
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_AsignarColaboradorAEquipo (?,?)");
            cs.setInt(1, equipo);
            cs.setString(2, colaborado);
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
    }

    @Override
    public void RemoverColaborador(int equipo, String colaborado) throws SQLException {
       
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_RemoverColaboradorDeEquipo (?,?)");
            cs.setInt(1, equipo);
            cs.setString(2, colaborado);
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
    }

    @Override
    public void AsignarTarea(int equipo, int tarea) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Tarea_AsignarEquipoSimple (?,?)");
            cs.setInt(1, tarea);
            cs.setInt(2, equipo);
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
    }

    @Override
    public void RemoverTarea(int equipo, int tarea) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Tarea_RemoverDeEquipo (?,?)");
            cs.setInt(1, tarea);
            cs.setInt(2, equipo);
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
    }
    
    @Override
    public List<EmpeladoInEquipoModel> EmpleadosXEquipo(int equipo)throws SQLException
    {
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        List<EmpeladoInEquipoModel> resultado = new ArrayList();
        
        
         try {
            
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Equipo_ListarTrabajadoresConResumen(?)");
            cs.setInt(1, equipo);
            
            rs = cs.executeQuery();            
            while (rs.next()) {                
                resultado.add(mapResultTOEmpleadoEquipo(rs));                
            }
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
    }

    @Override
    public void AsignarResponsableTarea(int equipo, int tarea, String responsable) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Tarea_AsignarResponsable (?,?,?)");
            cs.setInt(1, tarea);
            cs.setString(2, responsable);
            cs.setInt(3, equipo);
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
    }
    
    
    
    
    private EmpeladoInEquipoModel mapResultTOEmpleadoEquipo(ResultSet rs)throws SQLException
    {
        EmpeladoInEquipoModel entity = new EmpeladoInEquipoModel();
        entity.setCodigo(rs.getString("trabajador_codigo"));
        entity.setNombre(rs.getString("trabajador_nombres"));
        entity.setApellido(rs.getString("trabajador_apellidos"));
        
        rs.getString("profesion_nombre");
        if(!rs.wasNull())
        {
            ProfesionModel profesion = new ProfesionModel(
                    rs.getInt("profesion_codigo"), 
                    rs.getString("profesion_nombre"),
                    "",
                    true);
            
            entity.setProfesion(profesion);
       }else{
            entity.setProfesion(null);
       }
        
        entity.setTotal_tareas_no_canceladas(rs.getInt("total_tareas_no_canceladas"));
        entity.setTareas_cerradas(rs.getInt("tareas_cerradas"));
        
       return entity;
    }
    
    
    private EquipoModel mapResultToEquipo(ResultSet rs) throws SQLException
    {
        EquipoModel entity = new EquipoModel();
        entity.setCodigo(rs.getInt("codigo"));
        entity.setNombre(rs.getString("nombre"));
        entity.setDescripcion(rs.getString("descripcion"));
        entity.setEstado(rs.getBoolean("estado"));
        entity.setCntColaboradores(rs.getInt("cntColaboradores"));
        entity.setCntTareasAsignadas(rs.getInt("cntTareasAsignadas"));
        
        EmpleadoModel supervisor = new EmpleadoModel();
        supervisor.setCodigo(rs.getString("supervisor_codigo"));
        supervisor.setNombre(rs.getString("supervisor_nombres"));
        supervisor.setApellido(rs.getString("supervisor_apellidos"));
        
        entity.setSupervisor(supervisor);
        
        
        return entity;
    }
    
}
