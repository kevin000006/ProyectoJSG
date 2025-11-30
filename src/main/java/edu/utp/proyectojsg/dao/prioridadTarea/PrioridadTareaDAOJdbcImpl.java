package edu.utp.proyectojsg.dao.prioridadTarea;

import edu.utp.proyectojsg.core.DatabaseConnectionManager;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.PrioridadTareaModel;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.List;


public class PrioridadTareaDAOJdbcImpl implements IPrioridadTareaDAO{

    @Override
    public void save(PrioridadTareaModel entity) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            cs = connection.prepareCall("call SP_RegistrarPrioridadTarea (?,?,?,?,?)");
            cs.setString(1, entity.getNombre());
            cs.setString(2, entity.getDescripcion());
            cs.setString(3, entity.getColorTag());
            cs.setString(4, entity.getColorTexto());
            cs.setInt(5, entity.getOrden());
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
    }

    @Override
    public PrioridadTareaModel findById(Integer id) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<PrioridadTareaModel> findAll(String filter) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(PrioridadTareaModel entity) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            cs = connection.prepareCall("call SP_ActualizarPrioridadTarea (?,?,?,?,?,?)");
            cs.setInt(1, entity.getCodigo());
            cs.setString(2, entity.getNombre());
            cs.setString(3, entity.getDescripcion());
            cs.setString(4, entity.getColorTag());
            cs.setString(5, entity.getColorTexto());
            cs.setInt(6, entity.getOrden());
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
            cs = connection.prepareCall("call SP_TogglePrioridadTarea(?)");
            cs.setInt(1, id);
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        } 
        
    }

    @Override
    public ResponsePaginador<PrioridadTareaModel> findAllPagination(String filter, int page, int pageItems) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        ResponsePaginador<PrioridadTareaModel> resultado = new ResponsePaginador();
        
        
         try {
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_PrioridadTarea_Paginado(?,?,?,?)");
            cs.setString(1, filter);
            cs.setInt(2, page);
            cs.setInt(3, pageItems);
            cs.registerOutParameter(4, Types.INTEGER);
            
            rs = cs.executeQuery();            
            while (rs.next()) {                
                resultado.getData().add(mapResultToProridadTarea(rs));                
            }
            
            resultado.setTotal(cs.getInt(4));
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
    
    }
    
    
    private PrioridadTareaModel mapResultToProridadTarea(ResultSet rs) throws SQLException
    {
        PrioridadTareaModel entity = new PrioridadTareaModel();
        
        entity.setCodigo(rs.getInt("codigo"));
        entity.setNombre(rs.getString("nombre"));
        entity.setDescripcion(rs.getString("descripcion"));
        entity.setEstado(rs.getBoolean("estado"));
        entity.setColorTag(rs.getString("colorTag"));
        entity.setColorTexto(rs.getString("colortexto"));
        entity.setOrden(rs.getInt("orden"));
        
        return entity;
    }
    
    
    
}
