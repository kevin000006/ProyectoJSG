package edu.utp.proyectojsg.views.pages.admin.tareas;

import edu.utp.proyectojsg.controller.TareaController;
import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.models.EstadoTareaHelper;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.views.helpers.CommonHelper;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import edu.utp.proyectojsg.views.pages.shareds.bitacoraTarea.bitacoraTarea;
import java.awt.Color;

public class TareaItemCard extends javax.swing.JPanel {


    private TareaModel tarea;
    private TareaController controller;
    
    public TareaItemCard(TareaModel _tarea) {
        initComponents();
        controller = DependencyFactory.getInstance().getTareaController();
        tarea = _tarea;
        startComponents();
        cargarInfoTarea();
    }

   
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder1 = new edu.utp.proyectojsg.views.components.Cards.PanelBorder();
        jScrollPane1 = new javax.swing.JScrollPane();
        lbNombre = new edu.utp.proyectojsg.views.components.Labels.LabelMultiLine();
        lbPrioridad = new edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        lbEquipoPersona = new edu.utp.proyectojsg.views.components.Labels.LabelMultiLine();
        jSeparator1 = new javax.swing.JSeparator();
        lbEstado = new edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors();
        lbLimite = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        jSeparator2 = new javax.swing.JSeparator();
        btnEditar = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        btnEliminar = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        defaultButton3 = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        btnBitacora = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 5, 5, 5));
        setMaximumSize(new java.awt.Dimension(285, 220));
        setMinimumSize(new java.awt.Dimension(285, 220));
        setOpaque(false);
        setPreferredSize(new java.awt.Dimension(285, 220));
        setLayout(new java.awt.BorderLayout());

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));

        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);
        jScrollPane1.setEnabled(false);
        jScrollPane1.setFocusable(false);
        jScrollPane1.setOpaque(false);

        lbNombre.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 1, 1, 1));
        lbNombre.setColumns(20);
        lbNombre.setRows(2);
        lbNombre.setText("Actualizar Documentacion del Proyecto UTP Ciclo 7");
        lbNombre.setDisabledTextColor(new java.awt.Color(255, 255, 255));
        lbNombre.setFocusable(false);
        lbNombre.setFont(new java.awt.Font("Segoe UI", 1, 13)); // NOI18N
        jScrollPane1.setViewportView(lbNombre);

        lbPrioridad.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbPrioridad.setText("Baja");
        lbPrioridad.setTagColor(new java.awt.Color(38, 234, 142));
        lbPrioridad.setTextColor(new java.awt.Color(0, 102, 0));

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("ic");
        jLabel1.setPreferredSize(new java.awt.Dimension(20, 20));

        jScrollPane2.setBorder(null);
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane2.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        lbEquipoPersona.setColumns(20);
        lbEquipoPersona.setForeground(new java.awt.Color(102, 102, 102));
        lbEquipoPersona.setRows(2);
        lbEquipoPersona.setText("Junior Mariños ( Equipo Agil Diseño)");
        jScrollPane2.setViewportView(lbEquipoPersona);

        lbEstado.setText("En Progreso");
        lbEstado.setTagColor(new java.awt.Color(255, 255, 204));
        lbEstado.setTextColor(new java.awt.Color(153, 153, 0));

        lbLimite.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbLimite.setText("F. Limite: 15 Enero, 2025");

        btnEditar.setText("E");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnEliminar.setText("C");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        defaultButton3.setText("V");

        btnBitacora.setText("H");
        btnBitacora.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBitacoraActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator1)
                    .addComponent(jSeparator2)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelBorder1Layout.createSequentialGroup()
                                .addComponent(lbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(lbLimite, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(panelBorder1Layout.createSequentialGroup()
                                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 135, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(lbPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, 74, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 257, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnBitacora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(defaultButton3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lbPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(7, 7, 7)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(2, 2, 2)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbLimite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(defaultButton3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBitacora, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        add(panelBorder1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnBitacoraActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBitacoraActionPerformed
      
        bitacoraTarea form = new bitacoraTarea(tarea);
        
        DialogHelper.OpenDialog(ApplicationContext.getInstance().getDashboard(), form, "Bitacora Tarea");
        
    }//GEN-LAST:event_btnBitacoraActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
      
        TareaRegEdit form = new TareaRegEdit(tarea);
        
        DialogHelper.OpenDialog(ApplicationContext.getInstance().getDashboard(), form, "Editar Tarea");
        
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
       
        int respuesta = DialogHelper.mostrarDialogoEliminar(ApplicationContext.getInstance().getDashboard(), "Cancelar Tarea", 
               "¿Esta seguro de querer cancelar esta tarea?, una vez cancelada la tarea no podra ser retomada.");
        
        if(respuesta == DialogHelper.RESPUESTA_OK)
        {
            try {
                
                controller.CambiarEstado(tarea.getCodigo(), EstadoTareaHelper.CANCELADA, "Se cancela la tarea desde el admimistrador.");
                
                
            } catch (Exception e) {
            }
        }
        
        
        
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void startComponents()
    {
        if(ApplicationContext.getInstance().getSesion().getPerfil().getCodigo() == 1)
        {
            btnEditar.setVisible(false);
            btnEliminar.setVisible(false);
        }
        
    }
    
    private void cargarInfoTarea()
    {
        lbNombre.setText(tarea.getNombre());
        
        String eq_per="";
        if(tarea.getResponsableActual() != null)
        {
            eq_per = tarea.getResponsableActual().toString();
        }else{
            eq_per = "";
        }
        
        if(tarea.getEquipoAsignado() != null)
        {
            eq_per = eq_per + " ("+ tarea.getEquipoAsignado().getNombre() +")";
        }else{
            eq_per = eq_per + " (sin equipo)";
        }
        
        lbEquipoPersona.setText(eq_per);
        
        lbPrioridad.setText(tarea.getPrioridad().getNombre());
        lbPrioridad.setTagColor(Color.decode(tarea.getPrioridad().getColorTag()));
        lbPrioridad.setTextColor(Color.decode(tarea.getPrioridad().getColorTexto()));
        
        
        lbEstado.setText(tarea.getEstadoActual().getNombre());
        lbEstado.setTagColor(Color.decode(tarea.getEstadoActual().getColorTag()));
        lbEstado.setTextColor(Color.decode(tarea.getEstadoActual().getColorTexto()));
        
        lbLimite.setText("F.Limite: " + tarea.getFechaLimiteFormateada());
              
        if(tarea.getEstadoActual().getCodigo() == EstadoTareaHelper.CANCELADA)
        {
            btnEliminar.setVisible(false);
            btnEditar.setVisible(false);
        }
        
        
    }
    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnBitacora;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnEditar;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnEliminar;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton defaultButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private edu.utp.proyectojsg.views.components.Labels.LabelMultiLine lbEquipoPersona;
    private edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors lbEstado;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle lbLimite;
    private edu.utp.proyectojsg.views.components.Labels.LabelMultiLine lbNombre;
    private edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors lbPrioridad;
    private edu.utp.proyectojsg.views.components.Cards.PanelBorder panelBorder1;
    // End of variables declaration//GEN-END:variables
}
