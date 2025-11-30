
package edu.utp.proyectojsg.views.components.Buttons;

import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.geom.RoundRectangle2D;
import javax.swing.JButton;
import javax.swing.border.EmptyBorder;


public class InfoButton extends JButton {
    
    // --- Colores ---
    private final Color PRIMARY_COLOR = new Color(226, 232, 240); // #e2e8f0
    private final Color TEXT_COLOT = new Color(21, 58, 87); // #153A57
    private final Color PRESSED_COLOR = new Color(163, 182, 204);  // #0d2537 (Más oscuro que el primario)
    
    // --- Diseño ---
    private static final int ARC = 8; // Radio de las esquinas
    private static final int BORDER_THICKNESS = 1; // Borde de 1px (generalmente solo color)
    private static final int PADDING_TOP_BOTTOM = 8;
    private static final int PADDING_LEFT_RIGHT = 10;
    
    private Color currentColor;
    
    public InfoButton() {
        super();
        this.currentColor = PRIMARY_COLOR; // Color inicial
        setCursor(new Cursor(Cursor.HAND_CURSOR));
        // Configuración de Swing
        setOpaque(false); // Necesario para que paintComponent funcione
        setForeground(TEXT_COLOT); // Texto siempre blanco
        setFont(new Font("Segoe UI", Font.BOLD, 12)); // Fuente negrita
        
        // Padding (margen interno)
        setBorder(new EmptyBorder(PADDING_TOP_BOTTOM, PADDING_LEFT_RIGHT, PADDING_TOP_BOTTOM, PADDING_LEFT_RIGHT));
        
        // Quitar el borde de foco feo
        setFocusPainted(false);
        setBorderPainted(false); 
        setContentAreaFilled(false); // Quitar el relleno estándar
        
        // 💡 CLAVE: Añadir el listener para el efecto de click
        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                currentColor = PRESSED_COLOR;
                repaint(); // Redibuja con el color oscuro
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                currentColor = PRIMARY_COLOR;
                repaint(); // Vuelve al color primario
            }
            
            @Override
            public void mouseEntered(MouseEvent e) {
                // Opcional: Oscurecer un poco al pasar el ratón (hover)
                // currentColor = PRIMARY_COLOR.darker(); 
                // repaint();
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                // currentColor = PRIMARY_COLOR; 
                // repaint();
            }
        });
        
        
    }
    
    
    // ----------------------------------------------------------------------
    // DIBUJO DE BORDES REDONDEADOS Y COLOR DE FONDO
    // ----------------------------------------------------------------------

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();

        // Área a dibujar
        RoundRectangle2D rect = new RoundRectangle2D.Double(
            0, 
            0, 
            width - BORDER_THICKNESS, 
            height - BORDER_THICKNESS, 
            ARC, 
            ARC
        );

        // 1. Dibujar el Fondo (Color Primario o Presionado)
        g2.setColor(currentColor); 
        g2.fill(rect);

        g2.dispose();
        
        // 2. Permitir que el JButton pinte su texto encima
        super.paintComponent(g); 
    }
}
