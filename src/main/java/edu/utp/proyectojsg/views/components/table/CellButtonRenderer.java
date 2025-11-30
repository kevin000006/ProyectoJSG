package edu.utp.proyectojsg.views.components.table;

import edu.utp.proyectojsg.views.components.Buttons.DefaultButton;
import java.awt.Component;
import java.awt.Image;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.TableCellRenderer;


public class CellButtonRenderer extends DefaultButton implements TableCellRenderer {
    
    public CellButtonRenderer(String iconPath, int iconWidth, int iconHeight) {
            //setText(buttonText);
            setFocusPainted(false);
            setIcon(loadScaledIcon(iconPath, iconWidth, iconHeight));
        }

    @Override
    public Component getTableCellRendererComponent(JTable table, Object value, boolean isSelected, boolean hasFocus, int row, int column) {
        //setPreferredSize(new Dimension(30, 25));
        return this; // Retorna el botón como componente
    }
    
    private ImageIcon loadScaledIcon(String path, int width, int height) {
            ImageIcon icon = new ImageIcon(getClass().getResource(path));
            Image scaledImage = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImage);
    }
    
}
