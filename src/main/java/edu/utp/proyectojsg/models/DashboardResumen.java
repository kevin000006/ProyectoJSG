
package edu.utp.proyectojsg.models;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.List;


public class DashboardResumen {
    
    // Result Set 1: Indicadores de Estado (KPIs)
    private int totalCerradas;
    private int totalPendientes;
    private int totalEnProgreso;

    // Result Set 2: Distribución por Prioridad (Lista de objetos anidados)
    private List<PrioridadPorcentaje> prioridades;

    // Result Set 3: Tareas Cerradas por Mes (Lista de objetos anidados)
    private List<CerradasPorMes> tendenciaCierre;

    // Result Set 4: Tareas por Equipo (Lista de objetos anidados para el gráfico comparativo)
    private List<TareasPorEquipo> tareasPorEquipo;

    // --- Clases Internas/Anidadas (o separadas si prefieres) ---

    public DashboardResumen() {
        prioridades= new ArrayList();
    }

    
    
    // Modelo para el Result Set 2
    public static class PrioridadPorcentaje {
        private String prioridadNombre;
        private String prioridadColor;
        private int cantidadTareas;
        private double porcentaje;

        public String getPrioridadNombre() {
            return prioridadNombre;
        }

        public void setPrioridadNombre(String prioridadNombre) {
            this.prioridadNombre = prioridadNombre;
        }

        public String getPrioridadColor() {
            return prioridadColor;
        }

        public void setPrioridadColor(String prioridadColor) {
            this.prioridadColor = prioridadColor;
        }

        public int getCantidadTareas() {
            return cantidadTareas;
        }

        public void setCantidadTareas(int cantidadTareas) {
            this.cantidadTareas = cantidadTareas;
        }

        public double getPorcentaje() {
            return porcentaje;
        }

        public void setPorcentaje(double porcentaje) {
            this.porcentaje = porcentaje;
        }
       
        
        
        
    }

    // Modelo para el Result Set 3
    public static class CerradasPorMes {
        private String mesCierre; // Formato YYYY-MM
        private int tareasCerradasMes;

        public String getMesCierre() {
            return mesCierre;
        }

        public void setMesCierre(String mesCierre) {
            this.mesCierre = mesCierre;
        }

        public int getTareasCerradasMes() {
            return tareasCerradasMes;
        }

        public void setTareasCerradasMes(int tareasCerradasMes) {
            this.tareasCerradasMes = tareasCerradasMes;
        }
        
        
        
        
    }

    // Modelo para el Result Set 4
    public static class TareasPorEquipo {
        private String equipoNombre;
        private int tareasActivas;
        private int tareasCerradasTotales;

        public String getEquipoNombre() {
            return equipoNombre;
        }

        public void setEquipoNombre(String equipoNombre) {
            this.equipoNombre = equipoNombre;
        }

        public int getTareasActivas() {
            return tareasActivas;
        }

        public void setTareasActivas(int tareasActivas) {
            this.tareasActivas = tareasActivas;
        }

        public int getTareasCerradasTotales() {
            return tareasCerradasTotales;
        }

        public void setTareasCerradasTotales(int tareasCerradasTotales) {
            this.tareasCerradasTotales = tareasCerradasTotales;
        }
       
        
        
    }

    public int getTotalCerradas() {
        return totalCerradas;
    }

    public void setTotalCerradas(int totalCerradas) {
        this.totalCerradas = totalCerradas;
    }

    public int getTotalPendientes() {
        return totalPendientes;
    }

    public void setTotalPendientes(int totalPendientes) {
        this.totalPendientes = totalPendientes;
    }

    public int getTotalEnProgreso() {
        return totalEnProgreso;
    }

    public void setTotalEnProgreso(int totalEnProgreso) {
        this.totalEnProgreso = totalEnProgreso;
    }

    public List<PrioridadPorcentaje> getPrioridades() {
        return prioridades;
    }

    public void setPrioridades(List<PrioridadPorcentaje> prioridades) {
        this.prioridades = prioridades;
    }

    public List<CerradasPorMes> getTendenciaCierre() {
        return tendenciaCierre;
    }

    public void setTendenciaCierre(List<CerradasPorMes> tendenciaCierre) {
        this.tendenciaCierre = tendenciaCierre;
    }

    public List<TareasPorEquipo> getTareasPorEquipo() {
        return tareasPorEquipo;
    }

    public void setTareasPorEquipo(List<TareasPorEquipo> tareasPorEquipo) {
        this.tareasPorEquipo = tareasPorEquipo;
    }

    

    
}
