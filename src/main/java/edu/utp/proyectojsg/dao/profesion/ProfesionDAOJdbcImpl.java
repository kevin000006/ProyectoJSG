package edu.utp.proyectojsg.dao.profesion;

import edu.utp.proyectojsg.core.DatabaseConnectionManager;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.ProfesionModel;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;


public class ProfesionDAOJdbcImpl implements IProfesionDAO{

    @Override
    public void save(ProfesionModel entity) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_InsertarProfesion (?,?)");
            cs.setString(1, entity.getNombre());
            cs.setString(2, entity.getDescripcion());
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
    }

    @Override
    public ProfesionModel findById(Integer id) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<ProfesionModel> findAll(String filter) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(ProfesionModel entity) throws SQLException {
        
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_ActualizarProfesion (?,?,?)");
            cs.setInt(1,entity.getCodigo());
            cs.setString(2, entity.getNombre());
            cs.setString(3, entity.getDescripcion());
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
            cs = connection.prepareCall("call SP_ToggleEstadoProfesion (?)");
            cs.setInt(1, id);
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
    }

    @Override
    public ResponsePaginador<ProfesionModel> findAllPagination(String filter, int page, int pageItems) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        ResponsePaginador<ProfesionModel> resultado = new ResponsePaginador();
        
        
         try {
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Profesion_Paginado(?,?,?,?)");
            cs.setString(1, filter);
            cs.setInt(2, page);
            cs.setInt(3, pageItems);
            cs.registerOutParameter(4, Types.INTEGER);
            
            rs = cs.executeQuery();            
            while (rs.next()) {                
                resultado.getData().add(mapResultToProfesion(rs));                
            }
            
            resultado.setTotal(cs.getInt(4));
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }
    
    
    
    private ProfesionModel mapResultToProfesion(ResultSet rs) throws SQLException
    {
        ProfesionModel entity = new ProfesionModel();
        
        entity.setCodigo(rs.getInt("codigo"));
        entity.setNombre(rs.getString("nombre"));
        entity.setDescripcion(rs.getString("descripcion"));
        entity.setEstado(rs.getBoolean("estado"));
        
        return entity;
    }

    
    
}
