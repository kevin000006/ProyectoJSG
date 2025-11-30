package edu.utp.proyectojsg.views.components.table;

import edu.utp.proyectojsg.views.components.Buttons.DefaultButton;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.function.BiConsumer;
import javax.swing.AbstractCellEditor;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JTable;
import javax.swing.table.TableCellEditor;


public class ReusableButton extends AbstractCellEditor implements TableCellEditor, ActionListener  {
    private JButton button;
    private int row, column;
    private JTable table;
    private BiConsumer<Integer, Integer> clickListener; // Callback para manejar el clic
    
    public ReusableButton(String iconPath, int iconWidth, int iconHeight, BiConsumer<Integer, Integer> clickListener) {
        this.clickListener = clickListener; // Guardar el callback
        button = new DefaultButton();
            button.setFocusPainted(false);
            button.setIcon(loadScaledIcon(iconPath, iconWidth, iconHeight)); // Establecer el ícono
            button.addActionListener(this);
    }
    
    @Override
    public Component getTableCellEditorComponent(JTable table, Object value, boolean isSelected, int row, int column) {
        this.table = table;
        this.row = row; // Guardar el índice de la fila
        this.column = column; // Guardar el índice de la columna
        return button;
    }

    @Override
    public Object getCellEditorValue() {
        return null; // No se requiere valor de retorno
    }
    
     @Override
    public void actionPerformed(ActionEvent e) {
        if (clickListener != null) {
            clickListener.accept(row, column); // Notificar que se hizo clic en el botón
        }
        fireEditingStopped(); // Detener la edición
    }
    
    
    private ImageIcon loadScaledIcon(String path, int width, int height) {
            ImageIcon icon = new ImageIcon(getClass().getResource(path));
            Image scaledImage = icon.getImage().getScaledInstance(width, height, Image.SCALE_SMOOTH);
            return new ImageIcon(scaledImage);
    }
}
