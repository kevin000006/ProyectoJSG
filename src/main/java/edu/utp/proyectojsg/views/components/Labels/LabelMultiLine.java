
package edu.utp.proyectojsg.views.components.Labels;

import java.awt.Color;
import javax.swing.JTextArea;

public class LabelMultiLine extends JTextArea{
    
    public LabelMultiLine()
    {
        setLineWrap(true);
        setWrapStyleWord(true);
        setEditable(false);
        setBorder(null);
        setBackground(Color.WHITE);
        setOpaque(true);
        
                
    }
    
}
