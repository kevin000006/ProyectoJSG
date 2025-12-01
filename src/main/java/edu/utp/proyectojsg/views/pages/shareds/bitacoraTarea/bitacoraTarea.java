package edu.utp.proyectojsg.views.pages.shareds.bitacoraTarea;

import edu.utp.proyectojsg.controller.TareaController;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.models.BitacoraTareaModel;
import edu.utp.proyectojsg.models.FakeDataDemo;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.views.helpers.CommonHelper;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import java.awt.Color;
import java.awt.Dimension;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class bitacoraTarea extends javax.swing.JPanel {

    private TareaModel tarea;
    private TareaController controller;
    public bitacoraTarea(TareaModel tarea) {
        initComponents();
        this.tarea = tarea;
        controller = DependencyFactory.getInstance().getTareaController();
        startComponents();
        CargarInformacion();
        CargarBitacora();
       
        
        
        
        
        
    }

    private void CargarInformacion()
    {
        lbTitutlo.setText(tarea.getNombre());
        lbDescripcion.setText(tarea.getDescripcion());
        // estado tarea
        lbEstadoTarea.setText(tarea.getEstadoActual().getNombre());
        lbEstadoTarea.setTagColor(Color.decode(tarea.getEstadoActual().getColorTag()));
        lbEstadoTarea.setTextColor(Color.decode(tarea.getEstadoActual().getColorTexto()));
        
        if(tarea.getEquipoAsignado() != null){
        lbSupervisor.setText(tarea.getEquipoAsignado().getNombre());        
        }else{
            lbSupervisor.setText("Sin Equipo");
        }
        
        if(tarea.getResponsableActual() != null){
            lbResponsable.setText(tarea.getResponsableActual().toString());
        }else{
            lbResponsable.setText("Sin Responsable");
        }
        
        lbPrioridadTarea.setText(tarea.getPrioridad().getNombre());
        lbPrioridadTarea.setTagColor(Color.decode(tarea.getPrioridad().getColorTag()));
        lbPrioridadTarea.setTextColor(Color.decode(tarea.getPrioridad().getColorTexto()));
        
        lbCreado.setText(tarea.getFechaCreacionFormateada());
        lbFLimite.setText(tarea.getFechaLimiteFormateada());
        
        
    }
    
    private void CargarBitacora()
    {
        try {
            
        List<BitacoraTareaModel> bitacora = controller.GetBitacoraTarea(tarea.getCodigo());
        
        pRegistros.removeAll();
        for (BitacoraTareaModel bit : bitacora) 
        {
            
            bitacoraItem item = new bitacoraItem(bit);            
            pRegistros.add(item);
            
        }
        
        
        //pRegistros.setPreferredSize(new Dimension(pRegistros.getWidth(),110*bitacora.size() + 15));
        
        pRegistros.repaint();
            
            
        } catch (Exception e) {
            
        }
    }
    
    private void startComponents()
    {
         CommonHelper.setModernScrroll(spRegistros);
    }
    
  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        lbTitutlo = new edu.utp.proyectojsg.views.components.Labels.LabelMultiLine();
        jScrollPane2 = new javax.swing.JScrollPane();
        lbDescripcion = new edu.utp.proyectojsg.views.components.Labels.LabelMultiLine();
        jSeparator1 = new javax.swing.JSeparator();
        spRegistros = new javax.swing.JScrollPane();
        pRegistros = new javax.swing.JPanel();
        panelBorder1 = new edu.utp.proyectojsg.views.components.Cards.PanelBorder();
        labelTitleForm51 = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5();
        labelSubTitle1 = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        labelSubTitle2 = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        labelSubTitle3 = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        labelSubTitle4 = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        lbEstadoTarea = new edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors();
        lbPrioridadTarea = new edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors();
        lbSupervisor = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        lbResponsable = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        jSeparator2 = new javax.swing.JSeparator();
        labelSubTitle5 = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        labelSubTitle6 = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        lbCreado = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        lbFLimite = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        btnCerrar = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setBorder(null);

        lbTitutlo.setColumns(20);
        lbTitutlo.setRows(2);
        lbTitutlo.setText("Tarea - 0012 : Definición de Nuevos KPIs de Usabilidad ");
        lbTitutlo.setFocusable(false);
        lbTitutlo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jScrollPane1.setViewportView(lbTitutlo);

        jScrollPane2.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane2.setBorder(null);

        lbDescripcion.setColumns(20);
        lbDescripcion.setForeground(new java.awt.Color(102, 102, 102));
        lbDescripcion.setRows(3);
        lbDescripcion.setText("El administrador necesita definir la métrica antes de asignar.");
        jScrollPane2.setViewportView(lbDescripcion);

        spRegistros.setBackground(new java.awt.Color(255, 255, 255));
        spRegistros.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 204, 204), 1, true));
        spRegistros.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        pRegistros.setBackground(new java.awt.Color(255, 255, 255));
        pRegistros.setPreferredSize(new java.awt.Dimension(534, 600));
        pRegistros.setLayout(new javax.swing.BoxLayout(pRegistros, javax.swing.BoxLayout.Y_AXIS));
        spRegistros.setViewportView(pRegistros);

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));

        labelTitleForm51.setText("Detalle de la Tarea");

        labelSubTitle1.setText("Estado");
        labelSubTitle1.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        labelSubTitle2.setText("Equipo");
        labelSubTitle2.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        labelSubTitle3.setText("Responsable");
        labelSubTitle3.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        labelSubTitle4.setText("Prioridad");
        labelSubTitle4.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        lbEstadoTarea.setText("En Revision");
        lbEstadoTarea.setTagColor(new java.awt.Color(255, 204, 255));
        lbEstadoTarea.setTextColor(new java.awt.Color(102, 0, 102));

        lbPrioridadTarea.setText("Alto");
        lbPrioridadTarea.setTagColor(new java.awt.Color(255, 153, 153));
        lbPrioridadTarea.setTextColor(new java.awt.Color(153, 51, 0));

        lbSupervisor.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbSupervisor.setText("Equipo 1");

        lbResponsable.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbResponsable.setText("Junior Mariños");

        labelSubTitle5.setText("Creado");
        labelSubTitle5.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        labelSubTitle6.setText("Fecha Limite");
        labelSubTitle6.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        lbCreado.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbCreado.setText("12/11/2025 08:00");

        lbFLimite.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbFLimite.setText("20/11/2025 21:00");
        lbFLimite.setToolTipText("");

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jSeparator2)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelTitleForm51, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addGroup(panelBorder1Layout.createSequentialGroup()
                                .addComponent(labelSubTitle4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(lbPrioridadTarea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder1Layout.createSequentialGroup()
                                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(labelSubTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(labelSubTitle2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(labelSubTitle3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lbEstadoTarea, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(lbSupervisor, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE)
                                    .addComponent(lbResponsable, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder1Layout.createSequentialGroup()
                                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(labelSubTitle5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(labelSubTitle6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 60, Short.MAX_VALUE)
                                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(lbFLimite, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                    .addComponent(lbCreado, javax.swing.GroupLayout.DEFAULT_SIZE, 120, Short.MAX_VALUE))))))
                .addContainerGap())
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelTitleForm51, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelSubTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbEstadoTarea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelSubTitle2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbSupervisor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelSubTitle3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbResponsable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelSubTitle4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbPrioridadTarea, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelSubTitle5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbCreado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelSubTitle6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbFLimite, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(19, Short.MAX_VALUE))
        );

        btnCerrar.setText("Cerrar Historial");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addComponent(jScrollPane2)
                    .addComponent(jSeparator1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(spRegistros, javax.swing.GroupLayout.PREFERRED_SIZE, 542, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelBorder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(spRegistros, javax.swing.GroupLayout.PREFERRED_SIZE, 470, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 11, Short.MAX_VALUE)
                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        
        DialogHelper.closeDialog(evt);
        
    }//GEN-LAST:event_btnCerrarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnCerrar;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle labelSubTitle1;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle labelSubTitle2;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle labelSubTitle3;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle labelSubTitle4;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle labelSubTitle5;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle labelSubTitle6;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5 labelTitleForm51;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm lbCreado;
    private edu.utp.proyectojsg.views.components.Labels.LabelMultiLine lbDescripcion;
    private edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors lbEstadoTarea;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm lbFLimite;
    private edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors lbPrioridadTarea;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm lbResponsable;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm lbSupervisor;
    private edu.utp.proyectojsg.views.components.Labels.LabelMultiLine lbTitutlo;
    private javax.swing.JPanel pRegistros;
    private edu.utp.proyectojsg.views.components.Cards.PanelBorder panelBorder1;
    private javax.swing.JScrollPane spRegistros;
    // End of variables declaration//GEN-END:variables
}
