package edu.utp.proyectojsg.models;

import java.util.ArrayList;
import java.util.List;


public class EstadoTareaHelper {
    
    // Código del estado: 1
    public static final int CREADA = 1;
    
    // Código del estado: 2
    public static final int ASIGNADA = 2;
    
    // Código del estado: 3
    public static final int PENDIENTE = 3;
    
    // Código del estado: 4
    public static final int EN_CURSO = 4;
    
    // Código del estado: 5
    public static final int DEVUELTA = 5;
    
    // Código del estado: 6
    public static final int EN_REVISION = 6;
    
    // Código del estado: 7
    public static final int CANCELADA = 7;
    
    // Código del estado: 8
    public static final int CERRADA = 8;
 
    
    public List<ComboListItem> getEstadosPermitidos(int etadoActual)
    {
        List<ComboListItem> resultado = new ArrayList();
        
        
        return resultado;
    }
    
}
