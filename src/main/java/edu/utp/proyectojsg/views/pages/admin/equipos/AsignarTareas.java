package edu.utp.proyectojsg.views.pages.admin.equipos;

import edu.utp.proyectojsg.controller.CommonController;
import edu.utp.proyectojsg.controller.EquipoController;
import edu.utp.proyectojsg.controller.TareaController;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.ComboListItemString;
import edu.utp.proyectojsg.models.EquipoModel;
import edu.utp.proyectojsg.models.EstadoTareaHelper;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;


public class AsignarTareas extends javax.swing.JPanel {

   
    private EquipoModel equipo;
    private CommonController commonController;
    private EquipoController controller;
    private TareaController tareaController;
    
    public AsignarTareas(EquipoModel _equipo) {
        initComponents();
        this.equipo = _equipo;
        this.commonController = DependencyFactory.getInstance().getCommonController();
        this.tareaController = DependencyFactory.getInstance().getTareaController();
        this.controller = DependencyFactory.getInstance().getEquipoController();
        CargarInfoEquipo();
        Cargarlistas();
    }

    private void Cargarlistas()
    {
         CargarTareasCreadas();
        CargarTareasEquipo();
    }
    
    private void CargarTareasCreadas()
    {
        try {
             DefaultListModel<ComboListItem> libres = new DefaultListModel<>();
            for (ComboListItem item : commonController.GetTareasCreadasLibres(txtFiltro.getText())) {
                libres.addElement(new ComboListItem(item.getId(), item.getText()));
            }
            ltLibres.setModel(libres);
        } catch (Exception e) {
        }
    }
    
    private void CargarTareasEquipo()
    {
        try {
             DefaultListModel<ComboListItem> lista = new DefaultListModel<>();
            for (ComboListItem item : commonController.GetTareasXEquipo(equipo.getCodigo())) {
                lista.addElement(new ComboListItem(item.getId(), item.getText()));
            }
            ltAsignadas.setModel(lista);
        } catch (Exception e) {
        }
    }
    
    private void CargarInfoEquipo()
    {
        lbTitulo.setText(equipo.getNombre());
        lbInfo.setText("SUPERVISOR: "+equipo.getSupervisor().toString()+" | "+ equipo.getCntColaboradores() +" Colaboradores");
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbTitulo = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm();
        lbInfo = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        jScrollPane1 = new javax.swing.JScrollPane();
        ltLibres = new javax.swing.JList<>();
        labelTitleForm51 = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5();
        btnAgregar = new edu.utp.proyectojsg.views.components.Buttons.SecondaryButton();
        btnRemover = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        ltAsignadas = new javax.swing.JList<>();
        labelTitleForm52 = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5();
        btnCerrar = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        txtFiltro = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        btnBuscar = new edu.utp.proyectojsg.views.components.Buttons.PrimaryButton();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        lbTitulo.setText("Equipo de Desarrollo");

        lbInfo.setText("SUPERVISOR: Junior Mariños | 6 Tareas");

        ltLibres.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane1.setViewportView(ltLibres);

        labelTitleForm51.setText("Tareas del Equipo");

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

        ltAsignadas.setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);
        jScrollPane2.setViewportView(ltAsignadas);

        labelTitleForm52.setText("Buscar Tareas Disponibles");

        btnCerrar.setText("Cerrar");
        btnCerrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCerrarActionPerformed(evt);
            }
        });

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane2)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(labelTitleForm51, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 113, Short.MAX_VALUE)
                        .addComponent(btnRemover, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(32, 32, 32)
                        .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(198, 198, 198))
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(labelTitleForm52, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGap(177, 177, 177))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbInfo, javax.swing.GroupLayout.PREFERRED_SIZE, 371, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(lbTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 416, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 258, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(labelTitleForm52, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 158, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 26, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnRemover, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnAgregar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(labelTitleForm51, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)))
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(9, 9, 9)
                .addComponent(btnCerrar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
       
        CargarTareasCreadas();
        
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnCerrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCerrarActionPerformed
        DialogHelper.closeDialog(evt);
    }//GEN-LAST:event_btnCerrarActionPerformed

    private void btnAgregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAgregarActionPerformed
        
        try {
            
            ComboListItem tareaSeleted = ltLibres.getSelectedValue();
            controller.AsignarTarea(equipo.getCodigo(), tareaSeleted.getId());
            
            String comentario = "Tarea asignada al " + equipo.getNombre();
            tareaController.CambiarEstado(tareaSeleted.getId(), EstadoTareaHelper.ASIGNADA, comentario);
            Cargarlistas();
            
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
        }
                
    }//GEN-LAST:event_btnAgregarActionPerformed

    private void btnRemoverActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoverActionPerformed
        
        
         try {
            
            ComboListItem tareaSeleted = ltAsignadas.getSelectedValue();
            controller.RemoverTarea(equipo.getCodigo(), tareaSeleted.getId());
            
            String comentario = "Tarea se remueve del " + equipo.getNombre() + " y pasa a estar pendiente de asiganacion de equipo";
            tareaController.CambiarEstado(tareaSeleted.getId(), EstadoTareaHelper.CREADA, comentario);
            Cargarlistas();
            
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
        }
        
        
        
    }//GEN-LAST:event_btnRemoverActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.SecondaryButton btnAgregar;
    private edu.utp.proyectojsg.views.components.Buttons.PrimaryButton btnBuscar;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnCerrar;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnRemover;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5 labelTitleForm51;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5 labelTitleForm52;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle lbInfo;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm lbTitulo;
    private javax.swing.JList<ComboListItem> ltAsignadas;
    private javax.swing.JList<ComboListItem> ltLibres;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtFiltro;
    // End of variables declaration//GEN-END:variables
}
