package edu.utp.proyectojsg.views.pages.supervisor;

import edu.utp.proyectojsg.controller.CommonController;
import edu.utp.proyectojsg.controller.EquipoController;
import edu.utp.proyectojsg.controller.TareaController;
import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.ComboListItemString;
import edu.utp.proyectojsg.models.EmpeladoInEquipoModel;
import edu.utp.proyectojsg.models.EstadoTareaHelper;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.repository.IDataObserver;
import edu.utp.proyectojsg.views.helpers.CommonHelper;
import java.util.List;
import javax.swing.Box;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;


public class principalSupervisor extends javax.swing.JInternalFrame implements IDataObserver{

    private CommonController commonController;
    private TareaController tareaController;
    private EquipoController equipoController;
    
    public principalSupervisor() {
        initComponents();
        CommonHelper.setModernScrroll(spTareas);
        CommonHelper.setModernScrroll(spEquipo);
        CommonHelper.setModernScrroll(spMain);
        commonController = DependencyFactory.getInstance().getCommonController();
        tareaController = DependencyFactory.getInstance().getTareaController();
        tareaController.tareaRespository.addObserver(this);
        equipoController = DependencyFactory.getInstance().getEquipoController();
              
       CargarMisTrabajadores();
       CargarTareasEquipo();
       CargarTareasPrincipal();
       CargarColaboradoresTareas();
    }
    
    private void CargarColaboradoresTareas()
    {
        try {
            
            int equipo = ApplicationContext.getInstance().getEquipoContext().getId();
            
            List<EmpeladoInEquipoModel> empleados = equipoController.GetEmpleadoXEquipo(equipo);
            pEquipo.removeAll();
            for (EmpeladoInEquipoModel empleado : empleados) {
                pEquipo.add(Box.createVerticalStrut(5));
                ColaboradorSupervisorItem item = new ColaboradorSupervisorItem(empleado);

                pEquipo.add(item);
                pEquipo.add(Box.createVerticalStrut(5));
            }
            pEquipo.revalidate();
            pEquipo.repaint();
        } catch (Exception e) {
        }
    }

    public void CargarTareasPrincipal()
    {
        try {
            
            List<TareaModel> tareas =tareaController.GetTareasActivasXEquipo(ApplicationContext.getInstance().getEquipoContext().getId());
            pTareas.removeAll();
            for (TareaModel tarea : tareas) {
                pTareas.add(Box.createVerticalStrut(5));
                TareaSupervisorItem item = new TareaSupervisorItem(tarea);

                pTareas.add(item);
                pTareas.add(Box.createVerticalStrut(5));
            }
            pTareas.revalidate();
            pTareas.repaint();
            
        } catch (Exception e) {
        }
    }
   
    private void CargarMisTrabajadores()
    {
        try {

        for (ComboListItemString item : commonController.GetColaboradoresXEquipo(ApplicationContext.getInstance().getEquipoContext().getId())) {
            cboColaboradores.addItem(new ComboListItemString(item.getId(), item.getText()));
        }
      
        
        } catch (Exception e) {
           
        }
        
       
    }
    
    private void CargarTareasEquipo()
    {
        try {
            for (ComboListItem item : commonController.GetTareasXEquipo(ApplicationContext.getInstance().getEquipoContext().getId())){
                cboTareas.addItem(new ComboListItem(item.getId(), item.getText()));
            }
           
        } catch (Exception e) {
        }
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        spMain = new javax.swing.JScrollPane();
        main = new javax.swing.JPanel();
        page = new javax.swing.JPanel();
        labelTitleForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm();
        labelSubTitle1 = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        panelBorder1 = new edu.utp.proyectojsg.views.components.Cards.PanelBorder();
        labelTitleForm51 = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5();
        labelForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        cboTareas = new javax.swing.JComboBox<>();
        labelForm2 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        cboColaboradores = new javax.swing.JComboBox<>();
        btnAsignar = new edu.utp.proyectojsg.views.components.Buttons.PrimaryButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtComentario = new edu.utp.proyectojsg.views.components.Inputs.CustomTextArea();
        labelForm3 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        spTareas = new javax.swing.JScrollPane();
        pTareas = new javax.swing.JPanel();
        labelTitleForm52 = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5();
        labelTitleForm53 = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5();
        spEquipo = new javax.swing.JScrollPane();
        pEquipo = new javax.swing.JPanel();

        spMain.setBorder(null);
        spMain.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        spMain.setPreferredSize(new java.awt.Dimension(900, 800));

        main.setBackground(new java.awt.Color(246, 247, 248));
        main.setPreferredSize(new java.awt.Dimension(900, 800));
        main.setLayout(new java.awt.GridBagLayout());

        page.setBackground(new java.awt.Color(248, 249, 252));
        page.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        page.setPreferredSize(new java.awt.Dimension(900, 800));

        labelTitleForm1.setText("Tareas Asigandas");

        labelSubTitle1.setText("Asignar tareas a los miembros de su equipo");

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));

        labelTitleForm51.setText("Nueva Asiganación");

        labelForm1.setText("Seleccionar Tarea");

        cboTareas.setFocusable(false);

        labelForm2.setText("Seleccionar Colaborador");

        cboColaboradores.setFocusable(false);

        btnAsignar.setText("Asignar Tarea");
        btnAsignar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAsignarActionPerformed(evt);
            }
        });

        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        jScrollPane1.setVerticalScrollBarPolicy(javax.swing.ScrollPaneConstants.VERTICAL_SCROLLBAR_NEVER);

        txtComentario.setColumns(20);
        txtComentario.setRows(2);
        jScrollPane1.setViewportView(txtComentario);

        labelForm3.setText("Dejar Comentario al Colaborador");

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelTitleForm51, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(jScrollPane1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, panelBorder1Layout.createSequentialGroup()
                                .addComponent(cboTareas, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(cboColaboradores, javax.swing.GroupLayout.PREFERRED_SIZE, 290, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(18, 18, 18)
                        .addComponent(btnAsignar, javax.swing.GroupLayout.PREFERRED_SIZE, 213, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(labelForm3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(14, Short.MAX_VALUE))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelTitleForm51, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelForm2, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboColaboradores, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboTareas, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAsignar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(5, 5, 5)
                .addComponent(labelForm3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        spTareas.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        spTareas.setForeground(new java.awt.Color(204, 204, 204));
        spTareas.setMaximumSize(new java.awt.Dimension(32767, 450));
        spTareas.setPreferredSize(new java.awt.Dimension(100, 450));

        pTareas.setBackground(new java.awt.Color(248, 249, 252));
        pTareas.setLayout(new javax.swing.BoxLayout(pTareas, javax.swing.BoxLayout.Y_AXIS));
        spTareas.setViewportView(pTareas);

        labelTitleForm52.setText("Mis Tareas");

        labelTitleForm53.setText("Mi Equipo");

        spEquipo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(204, 204, 204)));
        spEquipo.setMaximumSize(new java.awt.Dimension(32767, 450));
        spEquipo.setPreferredSize(new java.awt.Dimension(100, 450));

        pEquipo.setBackground(new java.awt.Color(248, 249, 252));
        pEquipo.setLayout(new javax.swing.BoxLayout(pEquipo, javax.swing.BoxLayout.Y_AXIS));
        spEquipo.setViewportView(pEquipo);

        javax.swing.GroupLayout pageLayout = new javax.swing.GroupLayout(page);
        page.setLayout(pageLayout);
        pageLayout.setHorizontalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(labelTitleForm1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(labelSubTitle1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(pageLayout.createSequentialGroup()
                        .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(spTareas, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
                            .addComponent(labelTitleForm52, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(labelTitleForm53, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
                            .addComponent(spEquipo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(0, 23, Short.MAX_VALUE))
        );
        pageLayout.setVerticalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addComponent(labelTitleForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelSubTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelBorder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelTitleForm52, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelTitleForm53, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(spTareas, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(spEquipo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        main.add(page, gridBagConstraints);

        spMain.setViewportView(main);

        getContentPane().add(spMain, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAsignarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAsignarActionPerformed
       
        try {
            
            ComboListItem tareaSelected = (ComboListItem)cboTareas.getSelectedItem();
            ComboListItemString trabajadorSelected =(ComboListItemString)cboColaboradores.getSelectedItem();
            
            int tarea = tareaSelected.getId();
            int equipo = ApplicationContext.getInstance().getEquipoContext().getId();
            String responsable = trabajadorSelected.getId();
            
            tareaController.AsignarResponsableTarea(equipo, tarea, responsable);
            
            tareaController.CambiarEstado(tarea, EstadoTareaHelper.ASIGNADA, "Tarea Asignada a : " + trabajadorSelected.getText());
            
            tareaController.CambiarEstado(tarea, EstadoTareaHelper.PENDIENTE, txtComentario.getText());
            
           
            txtComentario.setText("");
             JOptionPane.showMessageDialog(null,
                    "Tarea fue asignada con exito",
                    "Error!!",
                    JOptionPane.INFORMATION_MESSAGE);
             
            /*CargarTareasPrincipal();
            CargarColaboradoresTareas();*/
            
        } catch (Exception e) {
             JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
        }
        
        
    }//GEN-LAST:event_btnAsignarActionPerformed

    @Override
    public void update() {
      
        CargarTareasPrincipal();
        CargarColaboradoresTareas();
    }

    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.PrimaryButton btnAsignar;
    private javax.swing.JComboBox<ComboListItemString> cboColaboradores;
    private javax.swing.JComboBox<ComboListItem> cboTareas;
    private javax.swing.JScrollPane jScrollPane1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm2;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm3;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle labelSubTitle1;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm labelTitleForm1;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5 labelTitleForm51;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5 labelTitleForm52;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm5 labelTitleForm53;
    private javax.swing.JPanel main;
    private javax.swing.JPanel pEquipo;
    private javax.swing.JPanel pTareas;
    private javax.swing.JPanel page;
    private edu.utp.proyectojsg.views.components.Cards.PanelBorder panelBorder1;
    private javax.swing.JScrollPane spEquipo;
    private javax.swing.JScrollPane spMain;
    private javax.swing.JScrollPane spTareas;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextArea txtComentario;
    // End of variables declaration//GEN-END:variables
}
