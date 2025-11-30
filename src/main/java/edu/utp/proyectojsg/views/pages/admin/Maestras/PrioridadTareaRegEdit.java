package edu.utp.proyectojsg.views.pages.admin.Maestras;

import edu.utp.proyectojsg.controller.MaestrasControlller;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.models.PrioridadTareaModel;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import java.awt.Color;
import javax.swing.JOptionPane;


public class PrioridadTareaRegEdit extends javax.swing.JPanel {

    private PrioridadTareaModel entity;
    private MaestrasControlller controller;
    public PrioridadTareaRegEdit(PrioridadTareaModel entity) {
        initComponents();
        
        this.entity = entity;
        controller  = DependencyFactory.getInstance().getMaestraController();
        loadInfo();
    }


    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbTitulo = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm();
        labelForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtNombre = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm2 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtOrden = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm3 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        spDescripcion = new javax.swing.JScrollPane();
        txtDescripcion = new edu.utp.proyectojsg.views.components.Inputs.CustomTextArea();
        jSeparator1 = new javax.swing.JSeparator();
        labelForm4 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtColorTag = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm5 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtColorTexto = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm6 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        lbTag = new edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors();
        btnRenderTag = new edu.utp.proyectojsg.views.components.Buttons.InfoButton();
        jSeparator2 = new javax.swing.JSeparator();
        btnGuardar = new edu.utp.proyectojsg.views.components.Buttons.SecondaryButton();
        btnCancelar = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lbTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbTitulo.setText("Editar Prioridad");

        labelForm1.setText("Nombre Prioridad");

        labelForm2.setText("Orden Prioridad");

        labelForm3.setText("Descripción Prioridad");

        spDescripcion.setBorder(null);
        spDescripcion.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        spDescripcion.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        txtDescripcion.setColumns(20);
        txtDescripcion.setRows(3);
        spDescripcion.setViewportView(txtDescripcion);

        labelForm4.setText("Color Fondo Tag");

        labelForm5.setText("Color Texto Tag");

        labelForm6.setText("Previsualizar Tag Final:");

        lbTag.setText("-----------");
        lbTag.setTagColor(new java.awt.Color(153, 153, 153));
        lbTag.setTextColor(new java.awt.Color(204, 204, 204));

        btnRenderTag.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-carga.png"))); // NOI18N
        btnRenderTag.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRenderTagActionPerformed(evt);
            }
        });

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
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
            .addComponent(jSeparator1)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lbTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 406, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 17, Short.MAX_VALUE))
            .addComponent(jSeparator2)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(txtOrden, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(spDescripcion)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(labelForm4, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(labelForm1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelForm2, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelForm3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtColorTag, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(labelForm5, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE)
                            .addComponent(txtColorTexto, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(labelForm6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnRenderTag, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbTag, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lbTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtOrden, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labelForm3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(spDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelForm4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelForm5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtColorTag, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtColorTexto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(labelForm6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnRenderTag, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(lbTag, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 35, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnRenderTagActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRenderTagActionPerformed
        lbTag.setText(txtNombre.getText());
        String tagColor = txtColorTag.getText();
        lbTag.setTagColor(Color.decode(tagColor));
        lbTag.setTextColor(Color.decode(txtColorTexto.getText()));
        lbTag.repaint();
    }//GEN-LAST:event_btnRenderTagActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        
        try {
            
            String nombre = txtNombre.getText();
            String descripcion = txtDescripcion.getText();
            String colorTag = txtColorTag.getText();
            String colotTexto = txtColorTexto.getText();
            int orden = Integer.parseInt(txtOrden.getText());
            
            if(entity == null)
            {
                entity = new PrioridadTareaModel(0, nombre, descripcion, colorTag, colotTexto, true, orden);
                controller.NuevaPrioridadTarea(entity);
            }else{
                entity.setNombre(nombre);
                entity.setDescripcion(descripcion);
                entity.setColorTag(colorTag);
                entity.setColorTexto(colotTexto);
                entity.setOrden(orden);
                controller.EditarPrioridadTarea(entity);
            }
             DialogHelper.closeDialog(evt);
            
        } catch (Exception e) {
               JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
        }
        
        
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
         DialogHelper.closeDialog(evt);
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void loadInfo()
    {
        
        if(entity != null)
        {
            lbTitulo.setText("Editar Prioridad");
            txtNombre.setText(entity.getNombre());
            lbTag.setText(entity.getNombre());
            txtDescripcion.setText(entity.getDescripcion());
            txtColorTag.setText(entity.getColorTag());
            txtColorTexto.setText(entity.getColorTexto());
            txtOrden.setText(String.valueOf(entity.getOrden()));
            
            if(entity.getColorTag() != null && !entity.getColorTag().trim().isBlank())
            {
                lbTag.setTagColor(Color.decode(entity.getColorTag()));
            }

             if(entity.getColorTexto()!= null && !entity.getColorTexto().trim().isBlank())
            {
                lbTag.setTextColor(Color.decode(entity.getColorTexto()));
            }
            
        }else{
            lbTitulo.setText("Nueva Prioridad");
        }
        
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnCancelar;
    private edu.utp.proyectojsg.views.components.Buttons.SecondaryButton btnGuardar;
    private edu.utp.proyectojsg.views.components.Buttons.InfoButton btnRenderTag;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm2;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm3;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm4;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm5;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm6;
    private edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors lbTag;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm lbTitulo;
    private javax.swing.JScrollPane spDescripcion;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtColorTag;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtColorTexto;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextArea txtDescripcion;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtNombre;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtOrden;
    // End of variables declaration//GEN-END:variables
}
