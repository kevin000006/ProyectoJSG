package edu.utp.proyectojsg.views.pages.admin.equipos;

import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.models.EquipoModel;
import edu.utp.proyectojsg.views.helpers.CommonHelper;
import edu.utp.proyectojsg.views.helpers.DialogHelper;


public class EquipoItemCard extends javax.swing.JPanel {

    EquipoModel equipo;
    public EquipoItemCard(EquipoModel _equipo) {
        initComponents();
        
        this.equipo = _equipo;
        btnAsignarTareas.setVisible(false);
        cargarInfoCard();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder1 = new edu.utp.proyectojsg.views.components.Cards.PanelBorder();
        jScrollPane1 = new javax.swing.JScrollPane();
        lbNombre = new edu.utp.proyectojsg.views.components.Labels.LabelMultiLine();
        lbSupervisor = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel1 = new javax.swing.JLabel();
        lbCntColaboradore = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5();
        labelSubTitle2 = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        jLabel2 = new javax.swing.JLabel();
        lbCntTareas = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5();
        labelSubTitle3 = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        jSeparator2 = new javax.swing.JSeparator();
        btnEliminar = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        btnEditar = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        btnAsignarColaborador = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        btnAsignarTareas = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();

        setBorder(javax.swing.BorderFactory.createEmptyBorder(3, 3, 3, 3));
        setMaximumSize(new java.awt.Dimension(280, 200));
        setMinimumSize(new java.awt.Dimension(280, 200));
        setOpaque(false);
        setPreferredSize(new java.awt.Dimension(280, 200));
        setLayout(new java.awt.BorderLayout());

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));

        jScrollPane1.setBackground(new java.awt.Color(255, 255, 255));
        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        lbNombre.setColumns(20);
        lbNombre.setRows(2);
        lbNombre.setText("Equipo Fontend");
        lbNombre.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jScrollPane1.setViewportView(lbNombre);

        lbSupervisor.setText("SUPERVISOR: Junior Mariños");
        lbSupervisor.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("ic");
        jLabel1.setPreferredSize(new java.awt.Dimension(20, 20));

        lbCntColaboradore.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbCntColaboradore.setText("10");

        labelSubTitle2.setText("Trabajadores");
        labelSubTitle2.setFont(new java.awt.Font("Segoe UI Semibold", 1, 12)); // NOI18N

        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("ic");
        jLabel2.setPreferredSize(new java.awt.Dimension(20, 20));

        lbCntTareas.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbCntTareas.setText("5");

        labelSubTitle3.setText("Tareas");
        labelSubTitle3.setFont(new java.awt.Font("Segoe UI Semibold", 1, 12)); // NOI18N

        btnEliminar.setText("D");
        btnEliminar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEliminarActionPerformed(evt);
            }
        });

        btnEditar.setText("E");
        btnEditar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnEditarActionPerformed(evt);
            }
        });

        btnAsignarColaborador.setText("T");
        btnAsignarColaborador.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsignarColaboradorActionPerformed(evt);
            }
        });

        btnAsignarTareas.setText("W");
        btnAsignarTareas.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsignarTareasActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jSeparator1)
            .addComponent(jSeparator2)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder1Layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnAsignarTareas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnAsignarColaborador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addComponent(lbSupervisor, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 251, Short.MAX_VALUE)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE))
                            .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelBorder1Layout.createSequentialGroup()
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(lbCntTareas, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(labelSubTitle3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelBorder1Layout.createSequentialGroup()
                                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(lbCntColaboradore, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                    .addComponent(labelSubTitle2, javax.swing.GroupLayout.PREFERRED_SIZE, 166, javax.swing.GroupLayout.PREFERRED_SIZE))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addContainerGap())
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbSupervisor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbCntColaboradore, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelSubTitle2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lbCntTareas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(labelSubTitle3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jSeparator2, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAsignarColaborador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAsignarTareas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        add(panelBorder1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        
         DialogHelper.mostrarDialogoEliminar(ApplicationContext.getInstance().getDashboard(), "Eliminar Trabajador", 
               "¿Quieres eliminar al equipo "+equipo.getNombre()+"?");
        
        
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        
        
         EquipoRegEdit form = new EquipoRegEdit(equipo);
        
        DialogHelper.OpenDialog(ApplicationContext.getInstance().getDashboard(), form, "Editar Equipo");
        
        
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnAsignarColaboradorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsignarColaboradorActionPerformed
       
        
        AsignarColaboradores form = new AsignarColaboradores(equipo);
        
        DialogHelper.OpenDialog(ApplicationContext.getInstance().getDashboard(), form, "Colaboradores del Equipo");
        
    }//GEN-LAST:event_btnAsignarColaboradorActionPerformed

    private void btnAsignarTareasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsignarTareasActionPerformed
      
        AsignarTareas form = new AsignarTareas(equipo);
        
        DialogHelper.OpenDialog(ApplicationContext.getInstance().getDashboard(), form, "Tareas del Equipo");
        
        
        
    }//GEN-LAST:event_btnAsignarTareasActionPerformed

    private void cargarInfoCard()
    {
        lbNombre.setText(equipo.getNombre());
        lbCntTareas.setText(String.valueOf(equipo.getCntTareasAsignadas()));
        lbCntColaboradore.setText(String.valueOf(equipo.getCntColaboradores()));
        lbSupervisor.setText("SUPERVISOR: " + equipo.getSupervisor().getNombre() + " " + equipo.getSupervisor().getApellido());
    }
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnAsignarColaborador;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnAsignarTareas;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnEditar;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnEliminar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSeparator jSeparator2;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle labelSubTitle2;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle labelSubTitle3;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5 lbCntColaboradore;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5 lbCntTareas;
    private edu.utp.proyectojsg.views.components.Labels.LabelMultiLine lbNombre;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle lbSupervisor;
    private edu.utp.proyectojsg.views.components.Cards.PanelBorder panelBorder1;
    // End of variables declaration//GEN-END:variables
}
