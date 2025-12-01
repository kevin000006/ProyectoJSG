package edu.utp.proyectojsg.views.helpers;

import edu.utp.proyectojsg.views.components.Buttons.DefaultButton;
import edu.utp.proyectojsg.views.components.Buttons.PrimaryButton;
import edu.utp.proyectojsg.views.components.Buttons.SecondaryButton;
import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.Dialog;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.Window;
import javax.swing.BorderFactory;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class DialogHelper {
 
    public static final int RESPUESTA_OK = 1;
    public static final int RESPUESTA_NO_OK = 0;
    
    public static int mostrarDialogoEliminar(Component parent, String title, String message)
    {
       final int[] resultado = {RESPUESTA_NO_OK}; 
        
        // --- Configuración del JDialog ---
        Window owner = SwingUtilities.getWindowAncestor(parent);
        JDialog dialog;
        
        if (owner instanceof Frame) {
            dialog = new JDialog((Frame) owner, title, true); // Modal
        } else if (owner instanceof Dialog) {
            dialog = new JDialog((Dialog) owner, title, true); // Modal
        } else {
            // Caso de JInternalFrame sin JFrame principal visible (usar un JDialog sin owner)
            dialog = new JDialog((Frame)null, title, true);
        }
        
        // 1. Contenedor principal del diálogo (para el body y los botones)
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        // 💡 CREACIÓN DEL BODY INTERNAMENTE 💡
        // 2. Crear el JPanel que contendrá el mensaje (para aplicar padding si es necesario)
        JPanel bodyPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        
        // 3. Crear el JLabel con el mensaje. Usamos HTML para manejo de multilínea/ajuste.
        // Si quieres que el texto se adapte, puedes usar un JTextArea configurado como JLabel aquí.
        JLabel lblMensaje = new JLabel("<html>" + message + "</html>");
        bodyPanel.add(lblMensaje);
        // ----------------------------------------------------
        
        // 4. Panel para los botones
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        
        // 5. Crear los botones
        SecondaryButton btnOk = new SecondaryButton();
        btnOk.setText("Confirmar");
        DefaultButton btnNoOk = new DefaultButton();
        btnNoOk.setText("Cancelar");
        
        // 6. ActionListener para OK
        btnOk.addActionListener(e -> {
            resultado[0] = RESPUESTA_OK;
            dialog.dispose();
        });

        // 7. ActionListener para NO OK
        btnNoOk.addActionListener(e -> {
            resultado[0] = RESPUESTA_NO_OK;
            dialog.dispose();
        });
        
        // 8. Ensamblar el diálogo
        buttonPanel.add(btnOk);
        buttonPanel.add(btnNoOk);
        
        mainPanel.add(bodyPanel, BorderLayout.CENTER); // Añadir el body creado
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        dialog.setContentPane(mainPanel);
        dialog.pack();
        dialog.setLocationRelativeTo(parent);
        
        dialog.setVisible(true); 
        
        // 9. Devolver el resultado después de que el diálogo se cierre
        return resultado[0];
        
    }
    
    public static JDialog OpenDialog(Frame parent,JPanel form, String titulo)
    {
        JDialog modal = new JDialog(parent, titulo, true);   
        modal.setContentPane(form);        
        modal.pack();
        modal.setLocationRelativeTo(parent);
        modal.setVisible(true);
        
        return modal;
    }
    
    public static void closeDialog(java.awt.event.ActionEvent evt)
    {
         Component comp = (Component) evt.getSource();
        Window window = SwingUtilities.getWindowAncestor(comp);
        if (window instanceof JDialog) {
            JDialog dialog = (JDialog) window;
            dialog.dispose();
        }
        
    }
    
}
