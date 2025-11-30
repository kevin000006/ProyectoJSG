
package edu.utp.proyectojsg.views.components.Inputs;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import javax.swing.border.EmptyBorder;

public class InputSearch extends javax.swing.JPanel {

    private int ARC_WIDTH = 15;    // Radio de las esquinas (border-radius: 15px)
    private int ARC_HEIGHT = 15;   
    private int BORDER_THICKNESS = 1; // Grosor de la línea del borde

    // Color del borde (Similar a un input de Bootstrap gris claro)
    private final Color BORDER_COLOR = new Color(206, 212, 218); // #ced4da
    private static final int PADDING = 4;
    
    
    
    public InputSearch() {
        initComponents();
        setOpaque(false);
        setBorder(new EmptyBorder(PADDING, PADDING, PADDING, PADDING));
    }

    
    
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        setLayout(new javax.swing.BoxLayout(this, javax.swing.BoxLayout.LINE_AXIS));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon_lupa.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        jLabel1.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 0, 1, new java.awt.Color(204, 204, 204)));
        jLabel1.setPreferredSize(new java.awt.Dimension(40, 40));
        add(jLabel1);

        jTextField1.setBorder(null);
        jTextField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jTextField1ActionPerformed(evt);
            }
        });
        add(jTextField1);
    }// </editor-fold>//GEN-END:initComponents

      @Override
    protected void paintComponent(Graphics grphcs) {
       // 1. Crear un objeto Graphics2D para dibujar formas avanzadas
        Graphics2D g2 = (Graphics2D) grphcs.create();
        
        // Habilitar el antialiasing para que las curvas se vean suaves
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth() - BORDER_THICKNESS;
        int height = getHeight() - BORDER_THICKNESS;

        // 2. Definir la forma redondeada para el fondo y el borde
        // Usamos un pequeño margen para el grosor del borde
        RoundRectangle2D rect = new RoundRectangle2D.Double(
            BORDER_THICKNESS / 2.0, 
            BORDER_THICKNESS / 2.0, 
            width, 
            height, 
            ARC_WIDTH, 
            ARC_HEIGHT
        );

        // 3. Dibujar el Fondo
        // Establecer el color del fondo interno
        g2.setColor(getBackground()); 
        g2.fill(rect);

        // 4. Dibujar el Borde
        // Establecer el color y grosor de la línea
        g2.setColor(BORDER_COLOR);
        g2.setStroke(new BasicStroke(BORDER_THICKNESS));
        g2.draw(rect);

        g2.dispose();
    }
    
    private void jTextField1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jTextField1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jTextField1ActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JTextField jTextField1;
    // End of variables declaration//GEN-END:variables
}
