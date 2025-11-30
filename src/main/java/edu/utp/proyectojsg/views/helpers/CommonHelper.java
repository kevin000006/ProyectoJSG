package edu.utp.proyectojsg.views.helpers;

import edu.utp.proyectojsg.views.components.ScrollBar;
import edu.utp.proyectojsg.views.pages.admin.trabajadores.trabajadorRegEdit;
import java.awt.Color;
import java.awt.Frame;
import javax.swing.JDialog;
import javax.swing.JPanel;
import javax.swing.JScrollPane;


public class CommonHelper {
    
    public static void setModernScrroll(JScrollPane scroll)
    {
        scroll.setVerticalScrollBar(new ScrollBar());
        scroll.getVerticalScrollBar().setBackground(Color.WHITE);
        scroll.getViewport().setBackground(Color.WHITE);
        JPanel p = new JPanel();
        p.setBackground(Color.WHITE);
        scroll.setCorner(JScrollPane.UPPER_RIGHT_CORNER, p);
    }
    
    
    
    
}
