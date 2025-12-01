package edu.utp.proyectojsg.models;


public class EmpeladoInEquipoModel extends EmpleadoModel{
    
    private int total_tareas_no_canceladas;
    private int tareas_cerradas;

    public int getTotal_tareas_no_canceladas() {
        return total_tareas_no_canceladas;
    }

    public void setTotal_tareas_no_canceladas(int total_tareas_no_canceladas) {
        this.total_tareas_no_canceladas = total_tareas_no_canceladas;
    }

    public int getTareas_cerradas() {
        return tareas_cerradas;
    }

    public void setTareas_cerradas(int tareas_cerradas) {
        this.tareas_cerradas = tareas_cerradas;
    }
    
    
    
  
    
}
