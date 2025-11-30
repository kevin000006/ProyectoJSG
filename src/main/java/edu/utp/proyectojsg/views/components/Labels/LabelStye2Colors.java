package edu.utp.proyectojsg.views.components.Labels;

import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JLabel;
import javax.swing.border.EmptyBorder;

public class LabelStye2Colors extends JLabel{

    public Color getTagColor() {
        return tagColor;
    }

    public void setTagColor(Color tagColor) {
        this.tagColor = tagColor;
    }

    public Color getTextColor() {
        return textColor;
    }

    public void setTextColor(Color textColor) {
        this.textColor = textColor;
    }
    
    
    
    
    
    private static final int ARC_SIZE = 12; // Radio de las esquinas
    private static final int PADDING_VERTICAL = 4; // Padding superior/inferior
    private static final int PADDING_HORIZONTAL = 8; // Padding izquierda/derecha

    private Color tagColor;      // Color de fondo del tag
    private Color textColor;     // Color del texto
    
    public LabelStye2Colors()
    {
        setOpaque(false);
        setFont(getFont().deriveFont(Font.BOLD)); 
        setForeground(textColor);
        
        setBorder(new EmptyBorder(PADDING_VERTICAL, PADDING_HORIZONTAL, PADDING_VERTICAL, PADDING_HORIZONTAL));
    }
    

    @Override
    protected void paintComponent(Graphics g) {
         setForeground(textColor);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // Definir la forma redondeada que cubrirá toda el área del JLabel (incluyendo padding)
        RoundRectangle2D rect = new RoundRectangle2D.Double(
            0, 
            0, 
            width - 1,  // Se resta 1 para asegurar que se dibuje dentro de los límites
            height - 1, 
            ARC_SIZE, 
            ARC_SIZE
        );

        // 1. Dibujar el Fondo del Tag
        g2.setColor(tagColor);
        g2.fill(rect);

        g2.dispose();
        
        // 2. Permitir que el JLabel pinte su texto encima del fondo redondeado
        super.paintComponent(g); 
    }
    
}
