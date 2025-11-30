
package edu.utp.proyectojsg.views.pages.admin.Maestras;

import edu.utp.proyectojsg.controller.MaestrasControlller;
import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.FakeDataDemo;
import edu.utp.proyectojsg.models.ProfesionModel;
import edu.utp.proyectojsg.repository.IDataObserver;
import edu.utp.proyectojsg.views.components.table.CellButtonRenderer;
import edu.utp.proyectojsg.views.components.table.ReusableButton;
import edu.utp.proyectojsg.views.dashboard;
import edu.utp.proyectojsg.views.helpers.CommonHelper;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import edu.utp.proyectojsg.views.helpers.TableHelpers;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.event.ListSelectionEvent;
import javax.swing.event.ListSelectionListener;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;


public class Profesiones extends javax.swing.JInternalFrame implements IDataObserver {

    private dashboard frmPrincipal;
    private int pagina  =1, itemsPage = 8;
    private MaestrasControlller controller;
    
    public Profesiones() {
        initComponents();
        controller = DependencyFactory.getInstance().getMaestraController();
        controller.profesionRepository.addObserver(this);
        startComponents();      
        CargarProfesiones();
    }

    private void startComponents()
    {
        frmPrincipal = ApplicationContext.getInstance().getDashboard();
        CommonHelper.setModernScrroll(spTablaProfesiones);
        CommonHelper.setModernScrroll(spMain);
        
        // config Tabla
        String[] nombresColumnas = {"Codigo","Nombre","Descripción","Estado","",""};
        DefaultTableModel modeloInicial = new DefaultTableModel(null, nombresColumnas);
        tbProfesiones.setModel(modeloInicial);
        
        TableColumn colEdittar = tbProfesiones.getColumnModel().getColumn(4);
        colEdittar.setCellEditor(new ReusableButton("/images/icon_edit_grilla.png",25,25, (row, column) -> {            
          
            ProfesionModel entity = new ProfesionModel(
                Integer.parseInt(tbProfesiones.getModel().getValueAt(row, 0).toString()),
                tbProfesiones.getModel().getValueAt(row, 1).toString(),
                tbProfesiones.getModel().getValueAt(row, 2).toString(),
                false
            );
            
            
            ProfesionRegEdit form = new ProfesionRegEdit(entity);
            DialogHelper.OpenDialog(frmPrincipal, form, "Editar Profesión");
            
        }));
        colEdittar.setCellRenderer(new CellButtonRenderer("/images/icon_edit_grilla.png",25,25));
        
        
        TableColumn colEliminar = tbProfesiones.getColumnModel().getColumn(5);
        colEliminar.setCellEditor(new ReusableButton("/images/icon-elimnar-grilla.png",25,25, (row, column) -> {            
            
           int respuesta = DialogHelper.mostrarDialogoEliminar(ApplicationContext.getInstance().getDashboard(), "Eliminar Profesion", "¿Esta seguro de querer eliminar a "+tbProfesiones.getModel().getValueAt(row, 1).toString()+"?");
           
           if(respuesta == DialogHelper.RESPUESTA_OK)
           {
               try {
                   controller.ToggleEstadoProfesion(Integer.parseInt(tbProfesiones.getModel().getValueAt(row, 0).toString()));
               } catch (Exception e) {
                   JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
               }
               
           }
           
            
        }));
        colEliminar.setCellRenderer(new CellButtonRenderer("/images/icon-elimnar-grilla.png",25,25));
        
        
        TableHelpers.initTableSettings(tbProfesiones);
        TableHelpers.centrarColuma(tbProfesiones, 0);
        TableHelpers.centrarColuma(tbProfesiones, 3);
        TableHelpers.setAnchoColumna(tbProfesiones, 3, 100);
        TableHelpers.setAnchoColumna(tbProfesiones, 0, 100);
        TableHelpers.setAnchoColumna(tbProfesiones, 4, 29);
        TableHelpers.setAnchoColumna(tbProfesiones, 5, 29);
    }
    
    private ActionListener getAccionCambioPagina()
    {
        return e ->{
            String command = e.getActionCommand();
            pagina = Integer.parseInt(command);            
            CargarProfesiones();
        };
    }
    
    private void CargarProfesiones()
    {        
        String filtro = txtFiltro.getText();
            
           
        ResponsePaginador<ProfesionModel> result;
        try {
            result = controller.GetParofesionPaginado(filtro, pagina, itemsPage);
           
            DefaultTableModel modeloActual = (DefaultTableModel) tbProfesiones.getModel();
            modeloActual.setRowCount(0);
            
            for (ProfesionModel profesion : result.getData()) {            
                Object[] item = {
                    profesion.getCodigo(),
                    profesion.getNombre(),
                    profesion.getDescripcion(),
                    profesion.isEstado() ? "Activo" : "Inactivo"
                };

                modeloActual.addRow(item);

            }
             
                
        paginador.renderPaginador(pagina, itemsPage, result.getTotal(), getAccionCambioPagina());
        } catch (Exception e) {
            
        }
    }
    
    @Override
   public void update()
   {
       pagina =1;
       CargarProfesiones();
   }
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        spMain = new javax.swing.JScrollPane();
        main = new javax.swing.JPanel();
        page = new javax.swing.JPanel();
        labelTitleForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm();
        panelBorder1 = new edu.utp.proyectojsg.views.components.Cards.PanelBorder();
        labelForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtFiltro = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        btnBuscar = new edu.utp.proyectojsg.views.components.Buttons.PrimaryButton();
        btnLimpiar = new edu.utp.proyectojsg.views.components.Buttons.InfoButton();
        panelBorder2 = new edu.utp.proyectojsg.views.components.Cards.PanelBorder();
        spTablaProfesiones = new javax.swing.JScrollPane();
        tbProfesiones = new edu.utp.proyectojsg.views.components.table.MyTable();
        labelSubTitle1 = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        btnNuevo = new edu.utp.proyectojsg.views.components.Buttons.SecondaryButton();
        paginador = new edu.utp.proyectojsg.views.components.Paginador();

        setPreferredSize(new java.awt.Dimension(900, 700));

        spMain.setBorder(null);
        spMain.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        main.setBackground(new java.awt.Color(246, 247, 248));
        main.setPreferredSize(new java.awt.Dimension(900, 700));
        main.setLayout(new java.awt.GridBagLayout());

        page.setBackground(new java.awt.Color(248, 249, 252));
        page.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));
        page.setPreferredSize(new java.awt.Dimension(900, 700));

        labelTitleForm1.setText("Gestión de Profesiones");

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));

        labelForm1.setText("Buscar Profesión");

        txtFiltro.setPlaceholder("");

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
                    .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(txtFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 444, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        panelBorder2.setBackground(new java.awt.Color(255, 255, 255));

        tbProfesiones.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Codigo", "Nombre", "Descripcion", "Estado"
            }
        ));
        spTablaProfesiones.setViewportView(tbProfesiones);

        labelSubTitle1.setText("Listado de Profesiones");
        labelSubTitle1.setFont(new java.awt.Font("Segoe UI", 1, 15)); // NOI18N

        btnNuevo.setText("Nuevo");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout panelBorder2Layout = new javax.swing.GroupLayout(panelBorder2);
        panelBorder2.setLayout(panelBorder2Layout);
        panelBorder2Layout.setHorizontalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(spTablaProfesiones, javax.swing.GroupLayout.DEFAULT_SIZE, 830, Short.MAX_VALUE)
                    .addGroup(panelBorder2Layout.createSequentialGroup()
                        .addComponent(labelSubTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, 282, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        panelBorder2Layout.setVerticalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder2Layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelSubTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(spTablaProfesiones, javax.swing.GroupLayout.PREFERRED_SIZE, 322, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(10, 10, 10))
        );

        javax.swing.GroupLayout pageLayout = new javax.swing.GroupLayout(page);
        page.setLayout(pageLayout);
        pageLayout.setHorizontalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(labelTitleForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelBorder1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelBorder2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(paginador, javax.swing.GroupLayout.DEFAULT_SIZE, 850, Short.MAX_VALUE))
                .addGap(0, 20, Short.MAX_VALUE))
        );
        pageLayout.setVerticalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addComponent(labelTitleForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(panelBorder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(panelBorder2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paginador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 61, Short.MAX_VALUE))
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

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
       
        this.pagina = 1;
        CargarProfesiones();
        
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
        
        this.pagina = 1;
        this.txtFiltro.setText("");
        CargarProfesiones();
        
    }//GEN-LAST:event_btnLimpiarActionPerformed

    private void btnNuevoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNuevoActionPerformed
       
        ProfesionRegEdit form = new ProfesionRegEdit(null);
        DialogHelper.OpenDialog(frmPrincipal, form, "Nueva Profesión");
        
    }//GEN-LAST:event_btnNuevoActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.PrimaryButton btnBuscar;
    private edu.utp.proyectojsg.views.components.Buttons.InfoButton btnLimpiar;
    private edu.utp.proyectojsg.views.components.Buttons.SecondaryButton btnNuevo;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm1;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle labelSubTitle1;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm labelTitleForm1;
    private javax.swing.JPanel main;
    private javax.swing.JPanel page;
    private edu.utp.proyectojsg.views.components.Paginador paginador;
    private edu.utp.proyectojsg.views.components.Cards.PanelBorder panelBorder1;
    private edu.utp.proyectojsg.views.components.Cards.PanelBorder panelBorder2;
    private javax.swing.JScrollPane spMain;
    private javax.swing.JScrollPane spTablaProfesiones;
    private edu.utp.proyectojsg.views.components.table.MyTable tbProfesiones;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtFiltro;
    // End of variables declaration//GEN-END:variables
}
