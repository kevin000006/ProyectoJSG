package edu.utp.proyectojsg.core;

import java.util.ArrayList;
import java.util.List;


public class ResponsePaginador<T> {
    
    private boolean success;
    private String mensaje;
    private List<T> data;
    private int total;

    public ResponsePaginador() {
        this.data = new ArrayList();
    }

    public ResponsePaginador(boolean success, String mensaje, List<T> data, int total) {
        this();
        this.success = success;
        this.mensaje = mensaje;
        this.data = data;
        this.total = total;
        
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public List<T> getData() {
        return data;
    }

    public void setData(List<T> data) {
        this.data = data;
    }

    public int getTotal() {
        return total;
    }

    public void setTotal(int total) {
        this.total = total;
    }
    
    
    
    
}
