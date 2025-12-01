package edu.utp.proyectojsg.views.pages.admin.tareas;

import edu.utp.proyectojsg.controller.CommonController;
import edu.utp.proyectojsg.controller.TareaController;
import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.FakeDataDemo;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.repository.IDataObserver;
import edu.utp.proyectojsg.views.dashboard;
import edu.utp.proyectojsg.views.helpers.CommonHelper;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;


public class Bandeja extends javax.swing.JInternalFrame implements IDataObserver{
 
    private dashboard frmPrincipal;
    private int pagina  =1, itemsPage = 6;
    private CommonController commonController;
    private TareaController controller;
    public Bandeja() {
        initComponents();
         
         frmPrincipal = ApplicationContext.getInstance().getDashboard();
         commonController = DependencyFactory.getInstance().getCommonController();
         controller = DependencyFactory.getInstance().getTareaController();
         controller.tareaRespository.addObserver(this);
         
         
         startComponents();  
         CargarEstadoTarea();
         CargarPrioridadTarea();
         
         cargarTareas();
         
    }
    
    private void startComponents()
    {
        CommonHelper.setModernScrroll(spMain);
        
        if(ApplicationContext.getInstance().getSesion().getPerfil().getCodigo() == 1)
        {
            btnNuevo.setVisible(false);
            lbtitulo.setText("Monitoreo de Tareas");
            lbDescripcion.setText("Revisa el estado de las tareas asi como su ciclo de vida.");
            
        }else{
            btnNuevo.setVisible(true);
        }
        
        
    }
    
    private void CargarEstadoTarea()
    {
        cboEstadoTarea.removeAllItems();
        try {
            List<ComboListItem> profesiones = commonController.GetComboEstadoTarea();
            for (ComboListItem profesion : profesiones) {
                cboEstadoTarea.addItem(profesion);
            }
            
        } catch (Exception e) {
            
        }
    }

    private void CargarPrioridadTarea()
    {
        cboPrioridad.removeAllItems();
        try {
            List<ComboListItem> profesiones = commonController.GetComboPrioridadTarea();
            for (ComboListItem profesion : profesiones) {
                cboPrioridad.addItem(profesion);
            }
            
        } catch (Exception e) {
            
        }
    }
    
    private void cargarTareas()
    {
        try {
            String filtros = txtfiltro.getText() + "|" + ((ComboListItem)cboEstadoTarea.getSelectedItem()).getId() + "|" + ((ComboListItem)cboPrioridad.getSelectedItem()).getId();
            ResponsePaginador<TareaModel> response = controller.GetTareaPaginado(filtros, pagina, itemsPage);
            pTareas.removeAll();
            for (TareaModel tarea : response.getData()) {
                TareaItemCard item = new TareaItemCard(tarea);
                pTareas.add(item);
            }
            pTareas.repaint();
            paginador.renderPaginador(pagina, itemsPage, response.getTotal(), getAccionCambioPagina());
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
        }
        
    }
    
    public ActionListener getAccionCambioPagina()
    {
        return e ->{
            String command = e.getActionCommand();
            pagina = Integer.parseInt(command);
            cargarTareas();
        };
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        spMain = new javax.swing.JScrollPane();
        main = new javax.swing.JPanel();
        page = new javax.swing.JPanel();
        lbtitulo = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm();
        lbDescripcion = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        panelBorder1 = new edu.utp.proyectojsg.views.components.Cards.PanelBorder();
        labelForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtfiltro = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm2 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        cboEstadoTarea = new javax.swing.JComboBox<>();
        labelForm3 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        cboPrioridad = new javax.swing.JComboBox<>();
        btnBuscar = new edu.utp.proyectojsg.views.components.Buttons.PrimaryButton();
        btnLimpiar = new edu.utp.proyectojsg.views.components.Buttons.InfoButton();
        btnNuevo = new edu.utp.proyectojsg.views.components.Buttons.SecondaryButton();
        pTareas = new javax.swing.JPanel();
        paginador = new edu.utp.proyectojsg.views.components.Paginador();

        setBackground(new java.awt.Color(246, 247, 248));

        spMain.setBorder(null);
        spMain.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        spMain.setPreferredSize(new java.awt.Dimension(900, 700));

        main.setBackground(new java.awt.Color(246, 247, 248));
        main.setPreferredSize(new java.awt.Dimension(900, 800));
        main.setLayout(new java.awt.GridBagLayout());

        page.setBackground(new java.awt.Color(248, 249, 252));
        page.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));
        page.setPreferredSize(new java.awt.Dimension(900, 800));

        lbtitulo.setText("Gestión de Tareas");

        lbDescripcion.setText("Monitorea, Crea y administra tareas para los equipos.");

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));
        panelBorder1.setOpaque(true);

        labelForm1.setText("Buscar tarea por nombre, descrip....");

        txtfiltro.setPlaceholder("");

        labelForm2.setText("Estado Tarea");

        cboEstadoTarea.setFocusable(false);

        labelForm3.setText("Prioridad Tarea");

        cboPrioridad.setFocusable(false);

        btnBuscar.setText("Buscar");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        btnLimpiar.setText("Limpiar");
        btnLimpiar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLimpiarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(216, 216, 216)
                        .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(149, 149, 149)
                        .addComponent(labelForm3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(txtfiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 391, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cboEstadoTarea, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cboPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelForm3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtfiltro, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cboPrioridad)
                    .addComponent(cboEstadoTarea))
                .addGap(18, 18, 18)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(9, Short.MAX_VALUE))
        );

        btnNuevo.setText("Nueva Tarea");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        pTareas.setFocusable(false);
        pTareas.setOpaque(false);
        pTareas.setLayout(new java.awt.GridLayout(2, 3));

        javax.swing.GroupLayout pageLayout = new javax.swing.GroupLayout(page);
        page.setLayout(pageLayout);
        pageLayout.setHorizontalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(paginador, javax.swing.GroupLayout.PREFERRED_SIZE, 849, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                        .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(pTareas, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, 855, Short.MAX_VALUE)
                        .addComponent(panelBorder1, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbtitulo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 525, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(0, 15, Short.MAX_VALUE))
            .addGroup(pageLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 519, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pageLayout.setVerticalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbtitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelBorder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pTareas, javax.swing.GroupLayout.PREFERRED_SIZE, 440, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(paginador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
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

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed

        TareaRegEdit form = new TareaRegEdit(null);
        
        DialogHelper.OpenDialog(frmPrincipal, form, "Nueva Tarea");
        
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        
        txtfiltro.setText("");
        cboEstadoTarea.setSelectedIndex(0);
        cboPrioridad.setSelectedIndex(0);
        pagina =1;
        cargarTareas();
        
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
       
        pagina =1;
        cargarTareas();
    }//GEN-LAST:event_btnBuscarActionPerformed

    @Override
    public void update() {
    
        pagina = 1;
        cargarTareas();
        
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.PrimaryButton btnBuscar;
    private edu.utp.proyectojsg.views.components.Buttons.InfoButton btnLimpiar;
    private edu.utp.proyectojsg.views.components.Buttons.SecondaryButton btnNuevo;
    private javax.swing.JComboBox<ComboListItem> cboEstadoTarea;
    private javax.swing.JComboBox<ComboListItem> cboPrioridad;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm2;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm3;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle lbDescripcion;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm lbtitulo;
    private javax.swing.JPanel main;
    private javax.swing.JPanel pTareas;
    private javax.swing.JPanel page;
    private edu.utp.proyectojsg.views.components.Paginador paginador;
    private edu.utp.proyectojsg.views.components.Cards.PanelBorder panelBorder1;
    private javax.swing.JScrollPane spMain;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtfiltro;
    // End of variables declaration//GEN-END:variables
}
