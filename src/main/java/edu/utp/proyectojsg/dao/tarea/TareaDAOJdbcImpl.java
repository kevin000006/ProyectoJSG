package edu.utp.proyectojsg.dao.tarea;

import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.core.DatabaseConnectionManager;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.BitacoraTareaModel;
import edu.utp.proyectojsg.models.DashboardResumen;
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
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Tarea_Crear (?,?,?,?,?,?)");
            cs.setString(1, entity.getNombre());
            cs.setString(2, entity.getDescripcion());
            cs.setTimestamp(3, Timestamp.valueOf(entity.getFechaLimite()));
            cs.setInt(4, entity.getPrioridad().getCodigo());
            cs.setInt(5, ApplicationContext.getInstance().getEquipoContext().getId());
            cs.setString(6,ApplicationContext.getInstance().getSesion().getCodigo());
            
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }        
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
        
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Tarea_Actualizar (?,?,?,?,?)");
            cs.setInt(1, entity.getCodigo());
            cs.setString(2, entity.getNombre());
            cs.setString(3, entity.getDescripcion());
            cs.setInt(4, entity.getPrioridad().getCodigo());
            cs.setTimestamp(5, Timestamp.valueOf(entity.getFechaLimite()));
            
              
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }   
        
    }

    @Override
    public void delete(Integer id) throws SQLException {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public void CambiarEstadoTarea(int tarea, int nuevoEstado, String comentario) throws SQLException {
    
        Connection connection = null;
        CallableStatement cs = null;
        try {
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Tarea_CambiarEstadoConBitacora (?,?,?,?)");
            cs.setInt(1, tarea);
            cs.setInt(2, nuevoEstado);
            cs.setString(3, ApplicationContext.getInstance().getSesion().getCodigo());
            cs.setString(4, comentario);
            
              
            cs.executeUpdate();
        } finally {
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        } 
    
    }
    
    

    @Override
    public ResponsePaginador<TareaModel> findAllPagination(String filter, int page, int pageItems) throws SQLException {
        
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        ResponsePaginador<TareaModel> resultado = new ResponsePaginador();
        
        
         try {
             
            int equipo = 0;
            if(ApplicationContext.getInstance().getEquipoContext() != null)
            {
                equipo = ApplicationContext.getInstance().getEquipoContext().getId();
                
                
            }else{
                
                if(ApplicationContext.getInstance().getSesion().getPerfil().getCodigo() != 1)
                {
                    equipo = -1;
                }
                
            }
            
            String[] filtros = filter.split("\\|");
            String filtro = filtros[0];
            int estadoTarea  = Integer.parseInt(filtros[1]);
            int prioridadTarea  = Integer.parseInt(filtros[2]);
             
             
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Tarea_Paginado(?,?,?,?,?,?,?)");
            cs.setString(1, filtro);
            cs.setInt(2, estadoTarea);
            cs.setInt(3, prioridadTarea);
            cs.setInt(4, equipo);
            cs.setInt(5, page);
            cs.setInt(6, pageItems);
            cs.registerOutParameter(7, Types.INTEGER);
            
            rs = cs.executeQuery();            
            while (rs.next()) {                
                resultado.getData().add(mapResultToTarea(rs));                
            }
            
            resultado.setTotal(cs.getInt(7));
            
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
    
    
    
    
    public List<TareaModel> ListarTareasActivasXEquipo(int equipo)throws SQLException
    {
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        List<TareaModel> resultado = new ArrayList();
        
        
         try {
                        
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Equipo_ListarTareasActivas(?)");            
            cs.setInt(1, equipo);
            
            rs = cs.executeQuery();            
            while (rs.next()) {                
                resultado.add(mapResultToTarea(rs));                
            }
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado; 
    }
    
    @Override
    public List<TareaModel> ListarTareasActivasXColaboradorEquipo(String colaborador,int equipo)throws SQLException
    {
        Connection connection = null;
        CallableStatement cs = null;
        ResultSet rs = null;
        List<TareaModel> resultado = new ArrayList();
        
        
         try {
                        
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Trabajador_ListarTareasActivas(?,?)");            
            cs.setString(1, colaborador);
            cs.setInt(2, equipo);
            
            rs = cs.executeQuery();            
            while (rs.next()) {                
                resultado.add(mapResultToTarea(rs));                
            }
            
        } finally {
             if (rs != null) { try { rs.close(); } catch (SQLException e){}}
             if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resultado; 
    }

    @Override
    public DashboardResumen obtenerDashboradTareas() throws SQLException {
        
        Connection connection = null;
        CallableStatement cs = null;
        DashboardResumen resumen = new DashboardResumen();
        
        try {
            
            connection = DatabaseConnectionManager.getInstance().getConnection();
            // Llamada al Stored Procedure
            cs = connection.prepareCall("call SP_Dashboard_ResumenTareas()");  
            
            boolean hasResults = cs.execute();
            
            // ==================================================================
            // 1. PROCESAR RESULT SET 1: Indicadores (KPIs)
            // ==================================================================
            if (hasResults) {
                try (ResultSet rs1 = cs.getResultSet()) {
                    if (rs1.next()) {
                        resumen.setTotalCerradas(rs1.getInt("total_cerradas"));
                        resumen.setTotalPendientes(rs1.getInt("total_pendientes"));
                        resumen.setTotalEnProgreso(rs1.getInt("total_en_progreso"));
                    }
                }
            }
            
            
            // ==================================================================
            // 2. PROCESAR RESULT SET 2: Porcentaje por Prioridad
            // ==================================================================
            if (cs.getMoreResults()) {
                try (ResultSet rs2 = cs.getResultSet()) {
                    List<DashboardResumen.PrioridadPorcentaje> listaPrioridad = new ArrayList<>();
                    while (rs2.next()) {
                        DashboardResumen.PrioridadPorcentaje item = new DashboardResumen.PrioridadPorcentaje();
                        item.setPrioridadNombre(rs2.getString("prioridad_nombre"));
                        item.setPrioridadColor(rs2.getString("prioridad_color"));
                        item.setCantidadTareas(rs2.getInt("cantidad_tareas"));
                        item.setPorcentaje(rs2.getDouble("porcentaje"));
                        listaPrioridad.add(item);
                    }
                    resumen.setPrioridades(listaPrioridad);
                }
            }
            
            // ==================================================================
            // 3. PROCESAR RESULT SET 3: Tareas Cerradas por Mes (Tendencia)
            // ==================================================================
            if (cs.getMoreResults()) {
                try (ResultSet rs3 = cs.getResultSet()) {
                    List<DashboardResumen.CerradasPorMes> listaTendencia = new ArrayList<>();
                    while (rs3.next()) {
                        DashboardResumen.CerradasPorMes item = new DashboardResumen.CerradasPorMes();
                        item.setMesCierre(rs3.getString("mes_cierre"));
                        item.setTareasCerradasMes(rs3.getInt("tareas_cerradas_mes"));
                        listaTendencia.add(item);
                    }
                    resumen.setTendenciaCierre(listaTendencia);
                }
            }
            
            // ==================================================================
            // 4. PROCESAR RESULT SET 4: Tareas por Equipo (Gráfico Comparativo)
            // ==================================================================
            if (cs.getMoreResults()) {
                try (ResultSet rs4 = cs.getResultSet()) {
                    List<DashboardResumen.TareasPorEquipo> listaPorEquipo = new ArrayList<>();
                    while (rs4.next()) {
                        DashboardResumen.TareasPorEquipo item = new DashboardResumen.TareasPorEquipo();
                        item.setEquipoNombre(rs4.getString("equipo_nombre"));
                        item.setTareasActivas(rs4.getInt("tareas_activas"));
                        item.setTareasCerradasTotales(rs4.getInt("tareas_cerradas_totales"));
                        listaPorEquipo.add(item);
                    }
                    resumen.setTareasPorEquipo(listaPorEquipo);
                }
            }
            
        } finally {
              if (cs != null) { try { cs.close(); } catch (SQLException e){}}
        }
        
        return resumen;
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
