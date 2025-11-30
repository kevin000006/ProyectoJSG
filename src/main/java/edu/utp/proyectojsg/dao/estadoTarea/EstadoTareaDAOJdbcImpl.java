package edu.utp.proyectojsg.dao.estadoTarea;

import edu.utp.proyectojsg.core.DatabaseConnectionManager;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.EstadoTareaModel;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.List;


public class EstadoTareaDAOJdbcImpl implements IEstadoTareaDAO{

    @Override
    public void save(EstadoTareaModel entity) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public EstadoTareaModel findById(Integer id) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EstadoTareaModel> findAll(String filter) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(EstadoTareaModel entity) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            cs = connection.prepareCall("call SP_ActualizarEstadoTarea (?,?,?,?,?)");
            cs.setInt(1,entity.getCodigo());
            cs.setString(2, entity.getNombre());
            cs.setString(3, entity.getDescripcion());
            cs.setString(4, entity.getColorTag());
            cs.setString(5, entity.getColorTexto());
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
            cs = connection.prepareCall("call SP_ToggleEstadoTarea (?)");
            cs.setInt(1, id);
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
    }

    @Override
    public ResponsePaginador<EstadoTareaModel> findAllPagination(String filter, int page, int pageItems) throws SQLException {
        
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        ResponsePaginador<EstadoTareaModel> resultado = new ResponsePaginador();
        
        
         try {
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_EstadoTarea_Paginado(?,?,?,?)");
            cs.setString(1, filter);
            cs.setInt(2, page);
            cs.setInt(3, pageItems);
            cs.registerOutParameter(4, Types.INTEGER);
            
            rs = cs.executeQuery();            
            while (rs.next()) {                
                resultado.getData().add(mapResultToEstadoTarea(rs));                
            }
            
            resultado.setTotal(cs.getInt(4));
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }
    
    private EstadoTareaModel mapResultToEstadoTarea(ResultSet rs) throws SQLException
    {
        EstadoTareaModel entity = new EstadoTareaModel();
        
        entity.setCodigo(rs.getInt("codigo"));
        entity.setNombre(rs.getString("nombre"));
        entity.setDescripcion(rs.getString("descripcion"));
        entity.setEstado(rs.getBoolean("estado"));
        entity.setColorTag(rs.getString("colorTag"));
        entity.setColorTexto(rs.getString("colortexto"));
        
        return entity;
    }
    
}
