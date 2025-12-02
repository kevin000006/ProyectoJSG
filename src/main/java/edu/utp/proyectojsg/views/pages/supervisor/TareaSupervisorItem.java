package edu.utp.proyectojsg.views.pages.supervisor;

import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import edu.utp.proyectojsg.views.pages.shareds.bitacoraTarea.bitacoraTarea;
import edu.utp.proyectojsg.views.pages.shareds.cambioestado.cambioEstadoTareaModal;
import java.awt.Color;


public class TareaSupervisorItem extends javax.swing.JPanel {

    private TareaModel tarea;
    public TareaSupervisorItem(TareaModel tarea) {
        initComponents();
        
        this.tarea = tarea;
        CargarInformacion();
    }

    private void CargarInformacion()
    {
        lbNombre.setText(tarea.getNombre());
        lbDescripcion.setText(tarea.getDescripcion());
        
        lbEstado.setText(tarea.getEstadoActual().getNombre());
        lbEstado.setTagColor(Color.decode(tarea.getEstadoActual().getColorTag()));
        lbEstado.setTextColor(Color.decode(tarea.getEstadoActual().getColorTexto()));
        
        
        lbPrioridad.setText(tarea.getPrioridad().getNombre());
        lbPrioridad.setTagColor(Color.decode(tarea.getPrioridad().getColorTag()));
        lbPrioridad.setTextColor(Color.decode(tarea.getPrioridad().getColorTexto()));
        
        if(tarea.getResponsableActual() == null){
            lbResponsable.setText("Responsable: Sin Asignar");
        }else{
            lbResponsable.setText("Responsable: " + tarea.getResponsableActual().toString());
        }
        
        
        
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder1 = new edu.utp.proyectojsg.views.components.Cards.PanelBorder();
        jScrollPane1 = new javax.swing.JScrollPane();
        lbNombre = new edu.utp.proyectojsg.views.components.Labels.LabelMultiLine();
        jScrollPane2 = new javax.swing.JScrollPane();
        lbDescripcion = new edu.utp.proyectojsg.views.components.Labels.LabelMultiLine();
        lbEstado = new edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors();
        lbPrioridad = new edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors();
        btnCambiarEstado = new edu.utp.proyectojsg.views.components.Buttons.PrimaryButton();
        btnHistorico = new edu.utp.proyectojsg.views.components.Buttons.InfoButton();
        lbResponsable = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();

        setMaximumSize(new java.awt.Dimension(390, 130));
        setMinimumSize(new java.awt.Dimension(390, 130));
        setOpaque(false);
        setPreferredSize(new java.awt.Dimension(390, 130));
        setLayout(new java.awt.BorderLayout());

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));
        panelBorder1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        jScrollPane1.setBorder(null);

        lbNombre.setColumns(10);
        lbNombre.setRows(2);
        lbNombre.setText("Diseño de Nuevo Protocolo de Mantenimiento");
        lbNombre.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        jScrollPane1.setViewportView(lbNombre);

        jScrollPane2.setBorder(null);
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        lbDescripcion.setColumns(10);
        lbDescripcion.setForeground(new java.awt.Color(102, 102, 102));
        lbDescripcion.setRows(2);
        lbDescripcion.setText("Generar documento base para el proceso de mantenimiento predictivo.");
        lbDescripcion.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        jScrollPane2.setViewportView(lbDescripcion);

        lbEstado.setText("En Proceso");
        lbEstado.setTagColor(new java.awt.Color(255, 0, 255));
        lbEstado.setTextColor(new java.awt.Color(204, 204, 204));

        lbPrioridad.setText("Alto");
        lbPrioridad.setTagColor(new java.awt.Color(255, 0, 0));
        lbPrioridad.setTextColor(new java.awt.Color(204, 204, 204));

        btnCambiarEstado.setText("S");
        btnCambiarEstado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCambiarEstadoActionPerformed(evt);
            }
        });

        btnHistorico.setText("H");
        btnHistorico.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHistoricoActionPerformed(evt);
            }
        });

        lbResponsable.setText("Responsable: Kevin Mariños Laguna");
        lbResponsable.setFont(new java.awt.Font("Segoe UI Semibold", 2, 11)); // NOI18N

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(lbPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbResponsable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCambiarEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnHistorico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane2))
                .addContainerGap())
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(8, 8, 8)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCambiarEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnHistorico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbResponsable, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        add(panelBorder1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnHistoricoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHistoricoActionPerformed
      
        bitacoraTarea form = new bitacoraTarea(tarea);
        
        DialogHelper.OpenDialog(ApplicationContext.getInstance().getDashboard(), form, "Bitacora Tarea");
        
    }//GEN-LAST:event_btnHistoricoActionPerformed

    private void btnCambiarEstadoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarEstadoActionPerformed
       
        cambioEstadoTareaModal form = new cambioEstadoTareaModal(tarea);
        
        DialogHelper.OpenDialog(ApplicationContext.getInstance().getDashboard(), form, "Cambiar Estado Tarea");
        
    }//GEN-LAST:event_btnCambiarEstadoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.PrimaryButton btnCambiarEstado;
    private edu.utp.proyectojsg.views.components.Buttons.InfoButton btnHistorico;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private edu.utp.proyectojsg.views.components.Labels.LabelMultiLine lbDescripcion;
    private edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors lbEstado;
    private edu.utp.proyectojsg.views.components.Labels.LabelMultiLine lbNombre;
    private edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors lbPrioridad;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle lbResponsable;
    private edu.utp.proyectojsg.views.components.Cards.PanelBorder panelBorder1;
    // End of variables declaration//GEN-END:variables
}
