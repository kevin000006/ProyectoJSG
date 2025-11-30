package edu.utp.proyectojsg.views.components.Cards;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import javax.swing.border.EmptyBorder;

public class PanelBorder extends javax.swing.JPanel {

    // --- Parámetros de Diseño ---
    private static final int ARC_SIZE = 15;      // Border-radius: 15px
    private static final int BORDER_THICKNESS = 1; // Grosor de la línea
    private static final int PADDING = 4;        // Padding interno

    // Color de la línea (Bootstrap gris claro: #ced4da)
    private final Color BORDER_COLOR = new Color(206, 212, 218);
    
    public PanelBorder() {
        initComponents();
        setOpaque(false);
        setBorder(new EmptyBorder(PADDING, PADDING, PADDING, PADDING));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 390, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 290, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

     @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        
        // 1. Configuración de Gráficos 2D
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // 2. Cálculo de Dimensiones
        // Restamos el grosor del borde para que el dibujo quepa perfectamente
        int width = getWidth() - BORDER_THICKNESS;
        int height = getHeight() - BORDER_THICKNESS;

        // 3. Definir la Forma Redondeada
        // El dibujo inicia en la mitad del grosor del borde para centrar la línea
        RoundRectangle2D rect = new RoundRectangle2D.Double(
            BORDER_THICKNESS / 2.0, 
            BORDER_THICKNESS / 2.0, 
            width, 
            height, 
            ARC_SIZE, 
            ARC_SIZE
        );

        // 4. Dibujar el **Fondo** (Generalmente blanco o un color sólido)
        // Se usa getBackground() que debe ser configurado en la instancia (ej. panel.setBackground(Color.WHITE))
        g2.setColor(getBackground()); 
        g2.fill(rect);

        // 5. Dibujar la **Línea del Borde** (Gris claro)
        g2.setColor(BORDER_COLOR);
        g2.setStroke(new BasicStroke(BORDER_THICKNESS));
        g2.draw(rect);

        g2.dispose();
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
