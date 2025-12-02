
package edu.utp.proyectojsg.views.pages.shareds.cambioestado;

import edu.utp.proyectojsg.controller.CommonController;
import edu.utp.proyectojsg.controller.TareaController;
import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import java.awt.Color;
import java.util.List;
import javax.swing.JOptionPane;


public class cambioEstadoTareaModal extends javax.swing.JPanel {

    private TareaModel tarea;
    private CommonController commonController;
    private TareaController tareaController;
    public cambioEstadoTareaModal(TareaModel tarea) {
        initComponents();
        this.commonController = DependencyFactory.getInstance().getCommonController();
        this.tareaController = DependencyFactory.getInstance().getTareaController();
        this.tarea = tarea;
        CargarInfo();
        CargarEstadosDisponibles();
        
    }

    private void CargarEstadosDisponibles()
    {
        try {
            int tareaCod = tarea.getEstadoActual().getCodigo();
            int perfil = ApplicationContext.getInstance().getSesion().getPerfil().getCodigo();
            
            List<ComboListItem> estados = commonController.GetEstadosDestinoTarea(perfil, tareaCod);
            
            for (ComboListItem estado : estados) {
                cboEstado.addItem(estado);
            }
            
            
        } catch (Exception e) {
        }
        
    }
    
    private void CargarInfo()
    {
        lbNombre.setText(tarea.getNombre());
        lbDescripcion.setText(tarea.getDescripcion());
        
        lbEstado.setText(tarea.getEstadoActual().getNombre());
        lbEstado.setTagColor(Color.decode(tarea.getEstadoActual().getColorTag()));
        lbEstado.setTextColor(Color.decode(tarea.getEstadoActual().getColorTexto()));
        
        lbPrioridad.setText(tarea.getPrioridad().getNombre());
        lbPrioridad.setTagColor(Color.decode(tarea.getPrioridad().getColorTag()));
        lbPrioridad.setTextColor(Color.decode(tarea.getPrioridad().getColorTexto()));
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        lbNombre = new edu.utp.proyectojsg.views.components.Labels.LabelMultiLine();
        jScrollPane2 = new javax.swing.JScrollPane();
        lbDescripcion = new edu.utp.proyectojsg.views.components.Labels.LabelMultiLine();
        labelForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        lbEstado = new edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors();
        labelForm2 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        lbPrioridad = new edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors();
        labelForm3 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        cboEstado = new javax.swing.JComboBox<>();
        labelForm4 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        jSeparator1 = new javax.swing.JSeparator();
        jScrollPane3 = new javax.swing.JScrollPane();
        txtComentario = new edu.utp.proyectojsg.views.components.Inputs.CustomTextArea();
        btnCambiar = new edu.utp.proyectojsg.views.components.Buttons.SecondaryButton();
        btnCancelar = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        lbNombre.setColumns(20);
        lbNombre.setRows(2);
        lbNombre.setText("Nombre de la tarea en cuestion");
        lbNombre.setFont(new java.awt.Font("Segoe UI Semibold", 1, 14)); // NOI18N
        jScrollPane1.setViewportView(lbNombre);

        jScrollPane2.setBorder(null);
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        lbDescripcion.setColumns(20);
        lbDescripcion.setForeground(new java.awt.Color(102, 102, 102));
        lbDescripcion.setRows(2);
        lbDescripcion.setText("descripcion de la tarea ");
        jScrollPane2.setViewportView(lbDescripcion);

        labelForm1.setText("Estado Actual de la tarea");

        lbEstado.setText("Pendiente");
        lbEstado.setTagColor(new java.awt.Color(204, 153, 0));
        lbEstado.setTextColor(new java.awt.Color(204, 204, 204));

        labelForm2.setText("Prioridad de la tarea");

        lbPrioridad.setText("Bajo");
        lbPrioridad.setTagColor(new java.awt.Color(0, 153, 0));
        lbPrioridad.setTextColor(new java.awt.Color(204, 204, 204));

        labelForm3.setText("Nuevo Estados Tarea ");

        labelForm4.setText("Comentario");

        jScrollPane3.setBorder(null);
        jScrollPane3.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        txtComentario.setColumns(20);
        txtComentario.setRows(3);
        jScrollPane3.setViewportView(txtComentario);

        btnCambiar.setText("Cambiar Estado");
        btnCambiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCambiarActionPerformed(evt);
            }
        });

        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 414, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(lbEstado, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelForm1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 238, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelForm2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 113, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbPrioridad, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addComponent(cboEstado, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelForm4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelForm3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane3)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnCambiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(10, 10, 10)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labelForm3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(labelForm4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 25, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCambiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
       
        DialogHelper.closeDialog(evt);
        
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnCambiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarActionPerformed

        
        try {
            
            if(txtComentario.getText().isBlank())
            {
                throw  new Exception("Debe ingresar un comentario.");
            }
            
            ComboListItem estado = (ComboListItem)cboEstado.getSelectedItem();
            
            tareaController.CambiarEstado(tarea.getCodigo(), estado.getId(), txtComentario.getText());
            
            DialogHelper.closeDialog(evt);
            
                        
        } catch (Exception e) {
             JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
        }
        
        
        
    }//GEN-LAST:event_btnCambiarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.SecondaryButton btnCambiar;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnCancelar;
    private javax.swing.JComboBox<ComboListItem> cboEstado;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JSeparator jSeparator1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm2;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm3;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm4;
    private edu.utp.proyectojsg.views.components.Labels.LabelMultiLine lbDescripcion;
    private edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors lbEstado;
    private edu.utp.proyectojsg.views.components.Labels.LabelMultiLine lbNombre;
    private edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors lbPrioridad;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextArea txtComentario;
    // End of variables declaration//GEN-END:variables
}
