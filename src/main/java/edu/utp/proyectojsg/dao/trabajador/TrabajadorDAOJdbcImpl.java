package edu.utp.proyectojsg.dao.trabajador;

import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.core.DatabaseConnectionManager;
import edu.utp.proyectojsg.core.EncryptHelper;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.EmpleadoModel;
import edu.utp.proyectojsg.models.EquipoModel;
import edu.utp.proyectojsg.models.PerfilModel;
import edu.utp.proyectojsg.models.ProfesionModel;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;
import org.mindrot.jbcrypt.BCrypt;


public class TrabajadorDAOJdbcImpl implements ITrabajadorDAO{

    @Override
    public void save(EmpleadoModel entity) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            String clave= BCrypt.hashpw(entity.getCodigo(), EncryptHelper.KEY);
            
            
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_RegistrarTrabajador (?,?,?,?,?,?,?,?,?,?)");
            cs.setString(1, entity.getCodigo());
            cs.setString(2, entity.getNombre());
            cs.setString(3, entity.getApellido());
            cs.setString(4, entity.getCorreo());
            cs.setInt(5, entity.getEdad());
            cs.setString(6, entity.getGenero());
            cs.setString(7, entity.getUsuario());
            cs.setString(8, clave);
            cs.setInt(9, entity.getProfesion().getCodigo());
            cs.setInt(10, entity.getPerfil().getCodigo());
              
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        
    }

    @Override
    public EmpleadoModel findById(String id) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<EmpleadoModel> findAll(String filter) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(EmpleadoModel entity) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_ActualizarTrabajador (?,?,?,?,?,?,?,?,?)");
            cs.setString(1, entity.getCodigo());
            cs.setString(2, entity.getNombre());
            cs.setString(3, entity.getApellido());
            cs.setString(4, entity.getCorreo());
            cs.setInt(5, entity.getEdad());
            cs.setString(6, entity.getGenero());
            cs.setString(7, entity.getUsuario());
            cs.setInt(8, entity.getProfesion().getCodigo());
            cs.setInt(9, entity.getPerfil().getCodigo());
              
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
    }

    @Override
    public void delete(String id) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_ToggleEstadoTrabajador (?)");
            cs.setString(1, id);
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
    }

    @Override
    public ResponsePaginador<EmpleadoModel> findAllPagination(String filter, int page, int pageItems) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        ResponsePaginador<EmpleadoModel> resultado = new ResponsePaginador();
        
        
         try {
            
            String[] filtros = filter.split("\\|");
            String nroDocumento = filtros[0];
            filter = filtros[1];
            int profesion  = Integer.parseInt(filtros[2]);
            
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Trabajador_Paginado(?,?,?,?,?,?)");
            cs.setString(1, nroDocumento);
            cs.setString(2, filter);
            cs.setInt(3, profesion);
            cs.setInt(4, page);
            cs.setInt(5, pageItems);
            cs.registerOutParameter(6, Types.INTEGER);
            
            rs = cs.executeQuery();            
            while (rs.next()) {                
                resultado.getData().add(mapResultToEmpleado(rs));                
            }
            
            resultado.setTotal(cs.getInt(6));
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }
    
    @Override
    public void toogleBloqueado(String id) throws SQLException
    {
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_ToggleBloqueoTrabajador (?)");
            cs.setString(1, id);
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
    }

    @Override
    public void cambiarClave(String claveActual, String claveNueva, String claveNueva2) throws SQLException {
        
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Trabajador_CambiarClave (?,?,?,?)");
            cs.setString(1, ApplicationContext.getInstance().getSesion().getCodigo());
            cs.setString(2, claveActual);
            cs.setString(3, claveNueva);
            cs.setString(4, claveNueva2);
              
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
    }
    

    @Override
    public boolean iniciarSesion(String usuario, String clave)throws SQLException {
        
        
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rsTrabajador = null;
        ResultSet rsEquipos = null;
        
        //ResultSet rs = null;
        boolean resultado = false;
        
        
         try {
            
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Trabajador_IniciarSesion(?,?)");
            cs.setString(1, usuario);
            cs.setString(2, clave);
            
            boolean hasResults = cs.execute();
            
            if (hasResults){
                rsTrabajador = cs.getResultSet();
                if (rsTrabajador.next())
                {
                    EmpleadoModel entity = new EmpleadoModel();        
                    entity.setCodigo(rsTrabajador.getString("codigo"));
                    entity.setNombre(rsTrabajador.getString("nombres"));
                    entity.setApellido(rsTrabajador.getString("apellidos"));
                    Timestamp ts = rsTrabajador.getTimestamp("ultima_fecha_ingreso");
                    entity.setUltimaFechaIngreso(ts.toLocalDateTime());
                    
                    PerfilModel perfil = new PerfilModel();
                    perfil.setCodigo(rsTrabajador.getInt("perfil_codigo"));
                    perfil.setNombre(rsTrabajador.getString("perfil_nombre"));
                    
                    entity.setPerfil(perfil);
                    
                    ApplicationContext.getInstance().setUsuarioSesion(entity);
                    
                    if(cs.getMoreResults())
                    {
                        rsEquipos = cs.getResultSet();
                        List<ComboListItem> misEquipos = new ArrayList();
                        while (rsEquipos.next()){
                            
                            ComboListItem equipo = new ComboListItem();
                            equipo.setId(rsEquipos.getInt("equipo_codigo"));
                            equipo.setText(rsEquipos.getString("equipo_nombre"));
                            misEquipos.add(equipo);
                        }
                        ApplicationContext.getInstance().setMisEquipos(misEquipos);
                        if(!misEquipos.isEmpty())
                        {
                            ApplicationContext.getInstance().setEquipoContext(misEquipos.get(0));
                        }else{
                           
                            ApplicationContext.getInstance().setEquipoContext(null);
                        }
                        
                    }
                }else{
                   throw new SQLException("Error de datos: El login fue exitoso, pero no se encontraron datos del usuario."); 
                }
            }
            
        } finally {
             if (rsTrabajador != null) { try { rsTrabajador.close(); } catch (SQLException e){}}
             if (rsEquipos != null) { try { rsEquipos.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }
    
 
    
    
    private EmpleadoModel mapResultToEmpleado(ResultSet rs) throws SQLException
    {
        EmpleadoModel entity = new EmpleadoModel();
        
        entity.setCodigo(rs.getString("codigo"));
        entity.setNombre(rs.getString("nombres"));
        entity.setApellido(rs.getString("apellidos"));
        entity.setCorreo(rs.getString("email"));
        entity.setEdad(rs.getInt("edad"));
        entity.setGenero(rs.getString("genero"));
        entity.setUsuario(rs.getString("usuario"));
        entity.setCantidadIntentosFallidos(rs.getInt("cantidad_intentos_fallidos"));
        entity.setBloqueado(rs.getBoolean("bloqueado"));
        entity.setEstado(rs.getBoolean("estado"));
        Timestamp ts = rs.getTimestamp("ultima_fecha_ingreso");
        if(ts != null)
        {entity.setUltimaFechaIngreso(ts.toLocalDateTime());}
        else
        {entity.setUltimaFechaIngreso(null);}
        
        PerfilModel perfil = new PerfilModel(
                rs.getInt("perfil_codigo"),
                rs.getString("perfil_nombre"),
                true,
                "");
        entity.setPerfil(perfil);
        
        int idProfesion = rs.getInt("profesion_codigo");
        if(!rs.wasNull())
        {
            ProfesionModel profesion = new ProfesionModel(idProfesion, 
                    rs.getString("profesion_nombre"),
                    "",
                    true);
            
            entity.setProfesion(profesion);
       }else{
            entity.setProfesion(null);
        }
        
        
        
        return entity;
    }
    
}
