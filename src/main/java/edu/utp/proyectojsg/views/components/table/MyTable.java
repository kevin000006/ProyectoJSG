package edu.utp.proyectojsg.views.components.table;

import java.awt.Color;
import java.awt.Component;
import java.awt.Font;
import javax.swing.JLabel;
import javax.swing.JTable;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class MyTable extends JTable{
    
    public MyTable()
    {
       
        super(new DefaultTableModel() {
            @Override
            public boolean isCellEditable(int row, int column) {
                
                return false; 
            }
        });
        
        
        setFocusable(false);
        setShowHorizontalLines(true);
        getSelectionModel().setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        setGridColor(new Color(230, 230, 230));
        setRowHeight(35);
        getTableHeader().setReorderingAllowed(false);
        getTableHeader().setDefaultRenderer(new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable jtable, Object o, boolean bln, boolean bln1, int i, int i1) {
                TableHeader header = new TableHeader(o + "");
               
                return header;
            }
        });
        
     /*   setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
          
         
            
        @Override
            public Component getTableCellRendererComponent(JTable jtable, Object o, boolean selected, boolean bln1, int i, int i1) {
           
                Component com = super.getTableCellRendererComponent(jtable, o, selected, bln1, i, i1);
                    com.setBackground(Color.WHITE);
                    setBorder(noFocusBorder);
                    if (selected) {
                        com.setForeground(new Color(15, 89, 140));
                        com.setFont(new Font("sansserif", 1, 12));
                        
                    } else {
                        com.setForeground(new Color(102, 102, 102));
                        com.setFont(new Font("sansserif", 0, 12));
                    }
                    return com;
                
            }
           
           
           
        });*/
        
    }
    
    
    
}
