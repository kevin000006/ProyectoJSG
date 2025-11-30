package edu.utp.proyectojsg.views.components.Inputs;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.FocusEvent;
import java.awt.event.FocusListener;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;


public class CustomTextField extends JTextField {

    public String getPlaceholder() {
        return placeholder;
    }

    public void setPlaceholder(String placeholder) {
        this.placeholder = placeholder;
    }
    
    
    private String placeholder;
    
    
    // --- Propiedades de Diseño ---
    private static final int ARC = 10; // Radio de las esquinas (similar a Bootstrap)
    private static final int BORDER_THICKNESS = 1;
    private final Color BORDER_COLOR = new Color(206, 212, 218); // Bootstrap gris claro #ced4da
    private final Color PLACEHOLDER_COLOR = new Color(108, 117, 125); // Bootstrap gris secundario
    
    public CustomTextField()
    {        
        super();

        //setText("");
        //setText(placeholder);
        //setForeground(PLACEHOLDER_COLOR);
        
        // Configuración de Swing
        setOpaque(false); // Necesario para que paintComponent funcione
        //addFocusListener(this);
        
        // Padding interno (Bootstrap suele tener un padding de 8-12px)
        setBorder(new EmptyBorder(8, 10, 8, 10));
        
    }
    
    // ----------------------------------------------------------------------
    // 1. DIBUJO DE BORDES REDONDEADOS Y COLOR GRIS
    // ----------------------------------------------------------------------
    
    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth() - BORDER_THICKNESS;
        int height = getHeight() - BORDER_THICKNESS;

        // Área a dibujar
        RoundRectangle2D rect = new RoundRectangle2D.Double(
            BORDER_THICKNESS / 2.0, 
            BORDER_THICKNESS / 2.0, 
            width, 
            height, 
            ARC, 
            ARC
        );

        // Dibujar el Fondo (Blanco)
        g2.setColor(getBackground()); 
        g2.fill(rect);

        // Dibujar el Borde (Gris claro)
        g2.setColor(BORDER_COLOR);
        g2.setStroke(new BasicStroke(BORDER_THICKNESS));
        g2.draw(rect);

        g2.dispose();
        
        // Permitir que el JTextField pinte su texto
        super.paintComponent(g); 
    }
    
    // ----------------------------------------------------------------------
    // 3. LÓGICA DEL PLACEHOLDER (FocusListener)
    // ----------------------------------------------------------------------

    
   
    
   /* @Override
    public void focusGained(FocusEvent e) {
        // Cuando el campo obtiene el foco (el usuario hace clic)
        if (getText().equals(placeholder)) {
             setText(""); 
            setForeground(Color.black);
            repaint();
        }
        
    }

    @Override
    public void focusLost(FocusEvent e) {
        // Cuando el campo pierde el foco (el usuario hace clic fuera)
        if (getText().isEmpty()) {
            // Si el campo está vacío, el placeholder reaparece
            setText(placeholder);
            setForeground(PLACEHOLDER_COLOR);
            repaint();
        }
    }*/
    
    
    
    
    
}
