package edu.utp.proyectojsg.views.components.Inputs;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JTextArea;
import javax.swing.border.EmptyBorder;


public class CustomTextArea extends JTextArea {
    
     // --- Propiedades de Diseño ---
    private static final int ARC = 10; // Radio de las esquinas (similar a Bootstrap)
    private static final int BORDER_THICKNESS = 1;
    private final Color BORDER_COLOR = new Color(206, 212, 218); // Bootstrap gris claro #ced4da
    private final Color PLACEHOLDER_COLOR = new Color(108, 117, 125); // Bootstrap gris secundario
    public CustomTextArea()
    {
         setOpaque(false); // 
         setBorder(new EmptyBorder(8, 10, 8, 10));
    }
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
    
}
