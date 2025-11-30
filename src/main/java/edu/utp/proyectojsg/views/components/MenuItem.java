
package edu.utp.proyectojsg.views.components;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;



public class MenuItem extends JPanel{
    
    private Color colorDefault = new Color(34, 46, 60);;
    private Color colorHover = new Color(50, 65, 82); 
    private ActionListener actionListener;
    private Dimension butonZise = new Dimension(270,35);
    
    public MenuItem(String iconoPath, String texto, ActionListener listener)
    {
        this.actionListener = listener;
        setBackground(colorDefault);
        setLayout(new BorderLayout());
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setPreferredSize(butonZise);
        setMaximumSize(butonZise);
        setAlignmentX(Component.LEFT_ALIGNMENT);
        setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 10, 1, 1));
        
        
        
        
        JLabel lblTexto = new JLabel(texto);
        if(!iconoPath.isBlank()){
            lblTexto.setIcon(new javax.swing.ImageIcon(getClass().getResource(iconoPath)));
        }        
        lblTexto.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        lblTexto.setForeground(new Color(255, 255, 255));
        // Aplicar un margen a la izquierda del texto
        lblTexto.setBorder(BorderFactory.createEmptyBorder(0, 5, 0, 0));
        
        add(lblTexto, BorderLayout.CENTER);
        
        
        this.addMouseListeners();
    }
    
    private void addMouseListeners() {
       addMouseListener(new MouseAdapter(){
           @Override
            public void mouseEntered(MouseEvent e) {
                // Evento HOVER (Mouse sobre el componente)
                setBackground(colorHover);
            }
            
            @Override
            public void mouseExited(MouseEvent e) {
                // Evento HOVER (Mouse sale del componente)
                setBackground(colorDefault);
            }
            
            @Override
            public void mouseClicked(MouseEvent e) {
                if (actionListener != null) {
                    // Crea un evento y lo ejecuta.
                    actionListener.actionPerformed(new ActionEvent(
                        MenuItem.this, 
                        ActionEvent.ACTION_PERFORMED, 
                        null)
                    );
                }
            }
            
            
       });    
    }
    
}
