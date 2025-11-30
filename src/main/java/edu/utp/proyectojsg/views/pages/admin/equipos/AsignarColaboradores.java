package edu.utp.proyectojsg.views.pages.admin.equipos;

import edu.utp.proyectojsg.controller.CommonController;
import edu.utp.proyectojsg.controller.EquipoController;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.ComboListItemString;
import edu.utp.proyectojsg.models.EquipoModel;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import java.awt.Component;
import java.awt.Window;
import javax.swing.DefaultListModel;
import javax.swing.JDialog;
import javax.swing.SwingUtilities;

public class AsignarColaboradores extends javax.swing.JPanel {

   
    private EquipoModel equipo;
    private CommonController commonController;
    private EquipoController controller;
    public AsignarColaboradores(EquipoModel _equipo) {
        initComponents();
        commonController = DependencyFactory.getInstance().getCommonController();
        controller = DependencyFactory.getInstance().getEquipoController();
        equipo = _equipo;
        cargarInfo();
        CargarListas();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbTitutlo = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm();
        lbInfo = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        jScrollPane1 = new javax.swing.JScrollPane();
        ltLibres = new javax.swing.JList<>();
        btnCerrar = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        btnAgregar = new edu.utp.proyectojsg.views.components.Buttons.SecondaryButton();
        btnRemover = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        txtBuscar = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        btnBuscar = new edu.utp.proyectojsg.views.components.Buttons.PrimaryButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        ltAsignados = new javax.swing.JList<>();
        labelTitleForm51 = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lbTitutlo.setText("Equipo Desarrollo");

        lbInfo.setText("SUPERVISOR: Junior Mariños | 2 Colaboradores");

        ltLibres.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(ltLibres);

        btnCerrar.setText("Cerrar");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        btnAgregar.setText("Agregar");
        btnAgregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAgregarActionPerformed(evt);
            }
        });

        btnRemover.setText("Remover");
        btnRemover.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRemoverActionPerformed(evt);
            }
        });

        labelForm1.setText("Buscar Colaborador Disponible");

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        ltAsignados.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(ltAsignados);

        labelTitleForm51.setText("Colaboradores del Equipo");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbTitutlo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbInfo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(txtBuscar, javax.swing.GroupLayout.DEFAULT_SIZE, 164, Short.MAX_VALUE)
                                        .addGap(8, 8, 8)
                                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addGap(18, 18, 18)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                            .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 78, javax.swing.GroupLayout.PREFERRED_SIZE)
                                            .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                                    .addComponent(btnRemover, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                    .addComponent(btnAgregar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                                .addGap(18, 18, 18)
                                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addGap(106, 106, 106)
                                        .addComponent(labelTitleForm51, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE))))
                            .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(lbTitutlo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(172, 172, 172)
                        .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnRemover, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addContainerGap())
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 20, Short.MAX_VALUE)
                        .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(txtBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(labelTitleForm51, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(10, 10, 10)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 250, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(24, 24, 24)
                        .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
       
        DialogHelper.closeDialog(evt);
        
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
       
        cargarColaboradorlibres();
        
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        
        try {
            
            ComboListItemString colaboradorSelected = ltLibres.getSelectedValue();
            
            controller.AsignarColaborador(equipo.getCodigo(), colaboradorSelected.getId());
            
            CargarListas();
            
        } catch (Exception e) {
            
        }
        
        
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnRemoverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoverActionPerformed
        
        try {
            
            ComboListItemString colaboradorSelected = ltAsignados.getSelectedValue();
            
            controller.RemoverColaborador(equipo.getCodigo(), colaboradorSelected.getId());
            
            CargarListas();
            
        } catch (Exception e) {
            
        }
        
        
    }//GEN-LAST:event_btnRemoverActionPerformed

    private void cargarColaboradorlibres()
    {
        try {
             DefaultListModel<ComboListItemString> libres = new DefaultListModel<>();
            for (ComboListItemString item : commonController.GetColaboradoresDisponibles(txtBuscar.getText())) {
                libres.addElement(new ComboListItemString(item.getId(), item.getText()));
            }
            ltLibres.setModel(libres);
        } catch (Exception e) {
        }
    }
    
    private void CargarListas()
    {
        try {
            
        cargarColaboradorlibres();

         DefaultListModel<ComboListItemString> asignados = new DefaultListModel<>();
        for (ComboListItemString item : commonController.GetColaboradoresXEquipo(equipo.getCodigo())) {
            asignados.addElement(new ComboListItemString(item.getId(), item.getText()));
        }

        ltAsignados.setModel(asignados);
        
        } catch (Exception e) {
            
            
        }
        
       
    }
    
    private void cargarInfo()
    {
        lbTitutlo.setText(equipo.getNombre());
        lbInfo.setText("SUPERVISOR: "+equipo.getSupervisor().toString()+" | "+ equipo.getCntColaboradores() +" Colaboradores");
    
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.SecondaryButton btnAgregar;
    private edu.utp.proyectojsg.views.components.Buttons.PrimaryButton btnBuscar;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnCerrar;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnRemover;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm1;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5 labelTitleForm51;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle lbInfo;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm lbTitutlo;
    private javax.swing.JList<ComboListItemString> ltAsignados;
    private javax.swing.JList<ComboListItemString> ltLibres;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtBuscar;
    // End of variables declaration//GEN-END:variables
}
