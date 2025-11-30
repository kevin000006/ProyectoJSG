package edu.utp.proyectojsg.dao.tarea;

import edu.utp.proyectojsg.core.DatabaseConnectionManager;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.BitacoraTareaModel;
import edu.utp.proyectojsg.models.EmpleadoModel;
import edu.utp.proyectojsg.models.EquipoModel;
import edu.utp.proyectojsg.models.EstadoTareaModel;
import edu.utp.proyectojsg.models.PerfilModel;
import edu.utp.proyectojsg.models.PrioridadTareaModel;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.views.pages.admin.Maestras.EstadosTarea;
import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.sql.Types;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;


public class TareaDAOJdbcImpl implements ITareaDAO{

    @Override
    public void save(TareaModel entity) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public TareaModel findById(Integer id) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public List<TareaModel> findAll(String filter) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void update(TareaModel entity) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void delete(Integer id) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public ResponsePaginador<TareaModel> findAllPagination(String filter, int page, int pageItems) throws SQLException {
        
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        ResponsePaginador<TareaModel> resultado = new ResponsePaginador();
        
        
         try {
            
            String[] filtros = filter.split("\\|");
            String filtro = filtros[0];
            int estadoTarea  = Integer.parseInt(filtros[1]);
            int prioridadTarea  = Integer.parseInt(filtros[2]);
             
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Tarea_Paginado(?,?,?,?,?,?)");
            cs.setString(1, filtro);
            cs.setInt(2, estadoTarea);
            cs.setInt(3, prioridadTarea);
            cs.setInt(4, page);
            cs.setInt(5, pageItems);
            cs.registerOutParameter(6, Types.INTEGER);
            
            rs = cs.executeQuery();            
            while (rs.next()) {                
                resultado.getData().add(mapResultToTarea(rs));                
            }
            
            resultado.setTotal(cs.getInt(6));
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado;
        
    }

    @Override
    public List<BitacoraTareaModel> finAllBitacoraTarea(int tarea)throws SQLException {
        
       Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        List<BitacoraTareaModel> resultado = new ArrayList();
        
        
         try {
                        
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_BitacoraTarea_ListarPorTarea(?)");            
            cs.setInt(1, tarea);
            
            rs = cs.executeQuery();            
            while (rs.next()) {                
                resultado.add(mapResultToBitacoraTarea(rs));                
            }
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado; 
        
    }
    
    private BitacoraTareaModel mapResultToBitacoraTarea(ResultSet rs) throws SQLException
    {
        BitacoraTareaModel entity = new BitacoraTareaModel();
        entity.setCodigo(rs.getInt("codigo"));
        Timestamp ts = rs.getTimestamp("fecha_registro");
        entity.setFechaRegistro(ts.toLocalDateTime());
        entity.setComentario(rs.getString("comentario"));
        
        EmpleadoModel responsable = new EmpleadoModel();
        responsable.setCodigo(rs.getString("responsable_codigo"));
        responsable.setNombre(rs.getString("responsable_nombres"));
        responsable.setApellido(rs.getString("responsable_apellidos"));
        PerfilModel perfil = new PerfilModel();
        perfil.setNombre(rs.getString("responsable_perfil_nombre"));
        responsable.setPerfil(perfil);
        entity.setEmpleadoResponsable(responsable);
        
        rs.getString("estado_origen_nombre");
        if(rs.wasNull())
        {
            entity.setEstadoOrigen(null);
        }else{
            EstadoTareaModel estadoOrigen = new EstadoTareaModel();
            estadoOrigen.setCodigo(rs.getInt("estado_origen_codigo"));
            estadoOrigen.setNombre(rs.getString("estado_origen_nombre"));
            estadoOrigen.setColorTag(rs.getString("estado_origen_colorTag"));
            estadoOrigen.setColorTexto(rs.getString("estado_origen_colortexto"));
            entity.setEstadoOrigen(estadoOrigen);
        }
        
        
        
        EstadoTareaModel estadoDestino = new EstadoTareaModel();
        estadoDestino.setCodigo(rs.getInt("estado_destino_codigo"));
        estadoDestino.setNombre(rs.getString("estado_destino_nombre"));
        estadoDestino.setColorTag(rs.getString("estado_destino_colorTag"));
        estadoDestino.setColorTexto(rs.getString("estado_destino_colortexto"));
        entity.setEstadoDestino(estadoDestino);
        
        
        return entity;
    }
    
    private TareaModel mapResultToTarea(ResultSet rs) throws SQLException
    {
        TareaModel entity = new TareaModel();
            
        entity.setCodigo(rs.getInt("codigo"));
        entity.setNombre(rs.getString("nombre"));
        entity.setDescripcion(rs.getString("descripcion"));
        Timestamp tsCreacion = rs.getTimestamp("fecha_creacion");
        entity.setFechaCreacion(tsCreacion.toLocalDateTime());
        Timestamp tsLimite = rs.getTimestamp("fecha_limite");
        
        if(tsLimite != null)
            entity.setFechaLimite(tsLimite.toLocalDateTime());
        else
            entity.setFechaLimite(null);
        
        Timestamp tsCierre = rs.getTimestamp("fecha_cierre");
        if(tsCierre != null)
            entity.setFechaCierre(tsCierre.toLocalDateTime());
        else
            entity.setFechaCierre(null);
        
        EmpleadoModel creador = new EmpleadoModel();
        creador.setCodigo(rs.getString("creador_codigo"));
        creador.setNombre(rs.getString("creador_nombre_completo"));
        creador.setApellido("");
        entity.setCreador(creador);
        
        rs.getString("responsable_nombre_completo");
        if(!rs.wasNull())
        {
            EmpleadoModel responsable = new EmpleadoModel();
            responsable.setCodigo(rs.getString("responsable_codigo"));
            responsable.setNombre(rs.getString("responsable_nombre_completo"));
            responsable.setApellido("");
            entity.setResponsableActual(responsable);
        }else{
            entity.setResponsableActual(null);
        }
        
        rs.getString("equipo_nombre");
        if(!rs.wasNull()){
            EquipoModel equipo = new EquipoModel();
            equipo.setCodigo(rs.getInt("equipo_codigo"));
            equipo.setNombre(rs.getString("equipo_nombre"));
            
            entity.setEquipoAsignado(equipo);
        }else{
            entity.setEquipoAsignado(null);
        }
        
        EstadoTareaModel estado = new EstadoTareaModel();
        estado.setCodigo(rs.getInt("estado_codigo"));
        estado.setNombre(rs.getString("estado_nombre"));
        estado.setColorTag(rs.getString("estado_color_tag"));
        estado.setColorTexto(rs.getString("estado_color_texto"));
        entity.setEstadoActual(estado);
        
        PrioridadTareaModel prioridad = new PrioridadTareaModel();
        prioridad.setCodigo(rs.getInt("prioridad_codigo"));
        prioridad.setNombre(rs.getString("prioridad_nombre"));
        prioridad.setColorTag(rs.getString("prioridad_color_tag"));
        prioridad.setColorTexto(rs.getString("prioridad_color_texto"));
        entity.setPrioridad(prioridad);
        
        
        return entity;
    }
    
    
    
    
}
