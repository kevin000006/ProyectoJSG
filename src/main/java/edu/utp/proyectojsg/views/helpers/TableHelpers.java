package edu.utp.proyectojsg.views.helpers;

import java.awt.Color;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.TableColumn;


public class TableHelpers {
    
    public static void initTableSettings(JTable mitabla)
    {
        mitabla.setSelectionBackground(new Color(21, 58, 87));
        mitabla.setSelectionForeground(Color.WHITE);
    }
    
    public static void setAnchoColumna(JTable miTabla, int indexColumn, int tamanhio)
    {
        TableColumn columna = miTabla.getColumnModel().getColumn(indexColumn);  
        // 2. Establecer el ancho preferido (el ancho que quieres por defecto)
        columna.setPreferredWidth(tamanhio); // Por ejemplo, 150 píxeles

        // 3. Establecer límites (opcional, pero recomendado para control total)
        columna.setMinWidth(tamanhio);  // No puede ser menor de 80 píxeles
        columna.setMaxWidth(tamanhio); // No puede ser mayor de 300 píxeles
    }
    
    public static void centrarColuma(JTable miTabla,int indexColumn)
    {
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(SwingConstants.CENTER);
        
        TableColumn columna = miTabla.getColumnModel().getColumn(indexColumn);  
        columna.setCellRenderer(centerRenderer);
    }
    
}
