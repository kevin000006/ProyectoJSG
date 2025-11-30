package edu.utp.proyectojsg.views.pages.admin.Maestras;

import edu.utp.proyectojsg.controller.MaestrasControlller;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.models.ProfesionModel;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import java.awt.Component;
import java.awt.Window;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class ProfesionRegEdit extends javax.swing.JPanel {

    private ProfesionModel profesion;
    MaestrasControlller controller;
    public ProfesionRegEdit(ProfesionModel profesion) {
        initComponents();
        this.profesion = profesion;
        controller  = DependencyFactory.getInstance().getMaestraController();
        loadInfo();
    }

   
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbTitutlo = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm();
        labelForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtNombre = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm2 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDescripcion = new edu.utp.proyectojsg.views.components.Inputs.CustomTextArea();
        btnGuardar = new edu.utp.proyectojsg.views.components.Buttons.SecondaryButton();
        btnCancelar = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lbTitutlo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbTitutlo.setText("Nueva Profesión");
        lbTitutlo.setFont(new java.awt.Font("Arial Black", 1, 26)); // NOI18N

        labelForm1.setText("Nombre Profesión");

        txtNombre.setPlaceholder("");

        labelForm2.setText("Descripción Profesión");

        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        txtDescripcion.setColumns(20);
        txtDescripcion.setRows(3);
        jScrollPane1.setViewportView(txtDescripcion);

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
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbTitutlo, javax.swing.GroupLayout.PREFERRED_SIZE, 297, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addComponent(jScrollPane1)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbTitutlo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(29, 29, 29)
                .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
       
     DialogHelper.closeDialog(evt);
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
        
        
        try {
            
            String nombre = txtNombre.getText();
            String descripcion = txtDescripcion.getText();
            
            if(profesion == null)
            {
                controller.NuevaProfesion(new ProfesionModel(0,nombre,descripcion,false));
            }else{
                profesion.setNombre(nombre);
                profesion.setDescripcion(descripcion);
                controller.EditarProfesion(profesion);
            }
            
            DialogHelper.closeDialog(evt);
            
        } catch (Exception e) {
             JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
        }
        
        
    }//GEN-LAST:event_btnGuardarActionPerformed

    private void loadInfo()
    {
        if(profesion != null)
        {
            lbTitutlo.setText("Editar Profesión");
            txtNombre.setText(profesion.getNombre());
            txtDescripcion.setText(profesion.getDescripcion());
        }else{
            lbTitutlo.setText("Editar Nueva");
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnCancelar;
    private edu.utp.proyectojsg.views.components.Buttons.SecondaryButton btnGuardar;
    private javax.swing.JScrollPane jScrollPane1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm2;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm lbTitutlo;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextArea txtDescripcion;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
