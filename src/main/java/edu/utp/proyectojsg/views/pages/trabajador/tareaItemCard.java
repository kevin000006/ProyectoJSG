package edu.utp.proyectojsg.views.pages.trabajador;

import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import edu.utp.proyectojsg.views.pages.shareds.bitacoraTarea.bitacoraTarea;
import edu.utp.proyectojsg.views.pages.shareds.cambioestado.cambioEstadoTareaModal;
import java.awt.Color;


public class tareaItemCard extends javax.swing.JPanel {

   private TareaModel tarea;
    public tareaItemCard(TareaModel tarea) {
        initComponents();
        
        this.tarea = tarea;
        
        CargarInfo();
    }

    
    private void CargarInfo()
    {
        lbNombre.setText(tarea.getNombre());
        lbDescripcion.setText(tarea.getDescripcion());
        
        lbEstado.setText(tarea.getEstadoActual().getNombre());
        lbEstado.setTagColor(Color.decode(tarea.getEstadoActual().getColorTag()));
        lbEstado.setTextColor(Color.decode(tarea.getEstadoActual().getColorTexto()));
        
        lbFechaLimite.setText(tarea.getFechaLimiteFormateada());
        
        lbPrioridad.setText(tarea.getPrioridad().getNombre());
        lbPrioridad.setTagColor(Color.decode(tarea.getPrioridad().getColorTag()));
        lbPrioridad.setTextColor(Color.decode(tarea.getPrioridad().getColorTexto()));
        
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder1 = new edu.utp.proyectojsg.views.components.Cards.PanelBorder();
        lbNombre = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5();
        lbPrioridad = new edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors();
        jScrollPane1 = new javax.swing.JScrollPane();
        lbDescripcion = new edu.utp.proyectojsg.views.components.Labels.LabelMultiLine();
        labelForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        lbEstado = new edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors();
        labelForm2 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        lbFechaLimite = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        btnBitacora = new edu.utp.proyectojsg.views.components.Buttons.InfoButton();
        btnCambiarEstado = new edu.utp.proyectojsg.views.components.Buttons.PrimaryButton();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 10, 1, 10));
        setMaximumSize(new java.awt.Dimension(820, 130));
        setMinimumSize(new java.awt.Dimension(820, 130));
        setOpaque(false);
        setPreferredSize(new java.awt.Dimension(820, 130));
        setLayout(new java.awt.BorderLayout());

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));
        panelBorder1.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 1, 5, 1));

        lbNombre.setText("labelTitleForm51");

        lbPrioridad.setText("labelStye2Colors1");

        jScrollPane1.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        jScrollPane1.setFocusable(false);

        lbDescripcion.setColumns(20);
        lbDescripcion.setRows(2);
        jScrollPane1.setViewportView(lbDescripcion);

        labelForm1.setText("Estado Actual");

        lbEstado.setText("labelStye2Colors2");

        labelForm2.setText("Fecha Limite");

        lbFechaLimite.setText("2025-12-15");

        btnBitacora.setText("H");
        btnBitacora.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBitacoraActionPerformed(evt);
            }
        });

        btnCambiarEstado.setText("S");
        btnCambiarEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCambiarEstadoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder1Layout.createSequentialGroup()
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(jScrollPane1)
                            .addGroup(panelBorder1Layout.createSequentialGroup()
                                .addComponent(lbNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 547, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 118, Short.MAX_VALUE)
                                .addComponent(lbPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(14, 14, 14))
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lbFechaLimite, javax.swing.GroupLayout.PREFERRED_SIZE, 116, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCambiarEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnBitacora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBitacora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbFechaLimite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCambiarEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        add(panelBorder1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBitacoraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBitacoraActionPerformed
      
          bitacoraTarea form = new bitacoraTarea(tarea);
        
        DialogHelper.OpenDialog(ApplicationContext.getInstance().getDashboard(), form, "Bitacora Tarea");
        
        
    }//GEN-LAST:event_btnBitacoraActionPerformed

    private void btnCambiarEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarEstadoActionPerformed
        
        cambioEstadoTareaModal form = new cambioEstadoTareaModal(tarea);
        
        DialogHelper.OpenDialog(ApplicationContext.getInstance().getDashboard(), form, "Cambiar Estado Tarea");
        
        
    }//GEN-LAST:event_btnCambiarEstadoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.InfoButton btnBitacora;
    private edu.utp.proyectojsg.views.components.Buttons.PrimaryButton btnCambiarEstado;
    private javax.swing.JScrollPane jScrollPane1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm2;
    private edu.utp.proyectojsg.views.components.Labels.LabelMultiLine lbDescripcion;
    private edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors lbEstado;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle lbFechaLimite;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5 lbNombre;
    private edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors lbPrioridad;
    private edu.utp.proyectojsg.views.components.Cards.PanelBorder panelBorder1;
    // End of variables declaration//GEN-END:variables
}
