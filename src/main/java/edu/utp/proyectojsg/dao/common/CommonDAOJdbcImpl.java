package edu.utp.proyectojsg.dao.common;

import edu.utp.proyectojsg.core.DatabaseConnectionManager;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.ComboListItemString;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


public class CommonDAOJdbcImpl implements ICommonDAO{

   @Override
    public List<ComboListItem> finAllComboProfesion() throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        List<ComboListItem> resultado = new ArrayList();
        
         try {
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Profesion_Combo()");
            
            rs = cs.executeQuery();     
            
            resultado.add(new ComboListItem(0,"--Seleccionar Profesión--"));
            
            while (rs.next()) {                
                resultado.add(mapResultToCombo(rs));                
            }
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }
    
   
    @Override
    public List<ComboListItem> finAllComboPerfiles() throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        List<ComboListItem> resultado = new ArrayList();
        
         try {
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Perfil_Combo()");
            
            rs = cs.executeQuery();     
            
            resultado.add(new ComboListItem(0,"--Seleccionar Perfil--"));
            
            while (rs.next()) {                
                resultado.add(mapResultToCombo(rs));                
            }
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }
    
     @Override
    public List<ComboListItem> finAllComboEstadoTarea() throws SQLException {
        
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        List<ComboListItem> resultado = new ArrayList();
        
         try {
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_EstadoTarea_Combo()");
            
            rs = cs.executeQuery();     
            
            resultado.add(new ComboListItem(0,"--Seleccionar Estado--"));
            
            while (rs.next()) {                
                resultado.add(mapResultToCombo(rs));                
            }
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }

    @Override
    public List<ComboListItem> finAllComboPrioridadTarea() throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        List<ComboListItem> resultado = new ArrayList();
        
         try {
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_PrioridadTarea_Combo()");
            
            rs = cs.executeQuery();     
            
            resultado.add(new ComboListItem(0,"--Seleccionar Prioridad--"));
            
            while (rs.next()) {                
                resultado.add(mapResultToCombo(rs));                
            }
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }
    
    @Override
    public List<ComboListItemString> finAllComboSupervisoresLibres(String supervisor) throws SQLException {
       
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        List<ComboListItemString> resultado = new ArrayList();
        
         try {
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Supervisor_Libre_Combo(?)");
            cs.setString(1, supervisor);
            rs = cs.executeQuery();     
            
            resultado.add(new ComboListItemString("","--Seleccionar Supervisor--"));
            
            while (rs.next()) {                
                resultado.add(mapResultToComboString(rs));                
            }
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }
    
     @Override
    public List<ComboListItemString> finAllComboColaboradoresLibres(String filtro) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        List<ComboListItemString> resultado = new ArrayList();
        
         try {
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Colaborador_Libre_Combo(?)");
            cs.setString(1, filtro);
            rs = cs.executeQuery();     
           
            
            while (rs.next()) {                
                resultado.add(mapResultToComboString(rs));                
            }
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }

    @Override
    public List<ComboListItemString> finAllComboColaboradoresXEquipo(int equipo) throws SQLException {
        
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        List<ComboListItemString> resultado = new ArrayList();
        
         try {
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Colaborador_Asignado_Combo(?)");
            cs.setInt(1, equipo);
            rs = cs.executeQuery();     
           
            
            while (rs.next()) {                
                resultado.add(mapResultToComboString(rs));                
            }
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }

    @Override
    public List<ComboListItem> finAllTareasCreadas(String filtro) throws SQLException {
        
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        List<ComboListItem> resultado = new ArrayList();
        
         try {
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Tarea_ListarCreadasParaCombo(?)");
            cs.setString(1, filtro);
            rs = cs.executeQuery();     
           
            
            while (rs.next()) {                
                resultado.add(mapResultToCombo(rs));                
            }
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }

    @Override
    public List<ComboListItem> finAllTareasEquipo(int equipo) throws SQLException {
       
        
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        List<ComboListItem> resultado = new ArrayList();
        
         try {
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Tarea_ListarPorEquipoParaCombo(?)");
            cs.setInt(1, equipo);
            rs = cs.executeQuery();     
           
            
            while (rs.next()) {                
                resultado.add(mapResultToCombo(rs));                
            }
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }

    @Override
    public List<ComboListItem> finAllFlujoDestino(int estadoOrigen, int perfil) throws SQLException {
        
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        List<ComboListItem> resultado = new ArrayList();
        
         try {
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_FlujoEstado_ObtenerDestinos(?,?)");
            cs.setInt(1, perfil);
            cs.setInt(2, estadoOrigen);
            rs = cs.executeQuery();     
           
            
            while (rs.next()) {                
                resultado.add(mapResultToCombo(rs));                
            }
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }
    
    
    private ComboListItem mapResultToCombo(ResultSet rs) throws SQLException
    {
        ComboListItem item = new ComboListItem(
        rs.getInt("codigo"),
      rs.getString("nombre")
        );
        
        return item;
    }

    private ComboListItemString mapResultToComboString(ResultSet rs) throws SQLException
    {
        ComboListItemString item = new ComboListItemString(
        rs.getString("codigo"),
        rs.getString("nombre")
        );
        
        return item;
    }

   


}
