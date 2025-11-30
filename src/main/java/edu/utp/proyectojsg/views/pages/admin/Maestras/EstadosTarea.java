
package edu.utp.proyectojsg.views.pages.admin.Maestras;

import edu.utp.proyectojsg.controller.MaestrasControlller;
import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.EstadoTareaModel;
import edu.utp.proyectojsg.repository.IDataObserver;
import edu.utp.proyectojsg.views.components.table.CellButtonRenderer;
import edu.utp.proyectojsg.views.components.table.ReusableButton;
import edu.utp.proyectojsg.views.dashboard;
import edu.utp.proyectojsg.views.helpers.CommonHelper;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import edu.utp.proyectojsg.views.helpers.TableHelpers;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableColumn;



public class EstadosTarea extends javax.swing.JInternalFrame implements IDataObserver{


    private dashboard frmPrincipal;
    private int pagina  =1, itemsPage = 8;
    private MaestrasControlller controller; 
    
    public EstadosTarea() {
        initComponents();
        controller = DependencyFactory.getInstance().getMaestraController();
        controller.estadoTareaRepository.addObserver(this);
        startComponents();      
        CargarDataGrilla();
        
        
    }

    private void startComponents()
    {
        btnNuevo.setVisible(false);
        frmPrincipal = ApplicationContext.getInstance().getDashboard();
        CommonHelper.setModernScrroll(spTablaTarea);
        CommonHelper.setModernScrroll(spMain);
        
        JTable mytable = tbEstadoTarea;
        
        // config Tabla
        String[] nombresColumnas = {"Codigo","Nombre","Descripción","Color Tag","Color Texto","Estado","",""};
        DefaultTableModel modeloInicial = new DefaultTableModel(null, nombresColumnas);
        mytable.setModel(modeloInicial);
        
        TableColumn colEdittar = mytable.getColumnModel().getColumn(6);
        colEdittar.setCellEditor(new ReusableButton("/images/icon_edit_grilla.png",25,25, (row, column) -> {            
          
            EstadoTareaModel entity = new EstadoTareaModel(
                Integer.parseInt(mytable.getModel().getValueAt(row, 0).toString()),
                mytable.getModel().getValueAt(row, 1).toString(),
                mytable.getModel().getValueAt(row, 2).toString(),
                mytable.getModel().getValueAt(row, 3).toString(),
                mytable.getModel().getValueAt(row, 4).toString(),
                false
            );
            
            
            EstadoTareaRegEdit form = new EstadoTareaRegEdit(entity);
            DialogHelper.OpenDialog(frmPrincipal, form, "Editar Estado Tarea");
            
        }));
        colEdittar.setCellRenderer(new CellButtonRenderer("/images/icon_edit_grilla.png",25,25));
        
        
        TableColumn colEliminar = mytable.getColumnModel().getColumn(7);
        colEliminar.setCellEditor(new ReusableButton("/images/icon-elimnar-grilla.png",25,25, (row, column) -> {            
            
           int respuesta = DialogHelper.mostrarDialogoEliminar(ApplicationContext.getInstance().getDashboard(), "Eliminar Estado", "¿Esta seguro de querer eliminar el estado ' "+mytable.getModel().getValueAt(row, 1).toString()+"'?");
           
           if(respuesta == DialogHelper.RESPUESTA_OK)
           {
               try {
                   controller.ToggleEstadoEstadoTarea(Integer.parseInt(mytable.getModel().getValueAt(row, 0).toString()));
               } catch (Exception e) {
                   JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
               }
               
           }
           
            
        }));
        colEliminar.setCellRenderer(new CellButtonRenderer("/images/icon-elimnar-grilla.png",25,25));
        
        TableHelpers.initTableSettings(mytable);
        TableHelpers.centrarColuma(mytable, 0);
        TableHelpers.centrarColuma(mytable, 3);
        TableHelpers.centrarColuma(mytable, 4);
        TableHelpers.setAnchoColumna(mytable, 5, 100);
        TableHelpers.setAnchoColumna(mytable, 1, 120);
        TableHelpers.setAnchoColumna(mytable, 4, 0);
        TableHelpers.setAnchoColumna(mytable, 3, 100);
        TableHelpers.setAnchoColumna(mytable, 0, 100);
        TableHelpers.setAnchoColumna(mytable, 6, 29);
        TableHelpers.setAnchoColumna(mytable, 7, 29);
        
    }
  
    private ActionListener getAccionCambioPagina()
    {
        return e ->{
            String command = e.getActionCommand();
            pagina = Integer.parseInt(command);            
            CargarDataGrilla();
        };
    }
    
    private void CargarDataGrilla()
    {
        String filtro = txtFiltro.getText();
        ResponsePaginador<EstadoTareaModel> result;
        
        try {
            result = controller.GetEstadoTareaPaginado(filtro, pagina, itemsPage);
           
            DefaultTableModel modeloActual = (DefaultTableModel) tbEstadoTarea.getModel();
            modeloActual.setRowCount(0);
            
            for (EstadoTareaModel entity : result.getData()) {            
                Object[] fila = {
                    entity.getCodigo(),
                    entity.getNombre(),
                    entity.getDescripcion(),
                    entity.getColorTag(),
                    entity.getColorTexto(),
                    entity.isEstado() ? "Activo" : "Inactivo"
                };

                modeloActual.addRow(fila);

            }
             
                
        paginador.renderPaginador(pagina, itemsPage, result.getTotal(), getAccionCambioPagina());
        } catch (Exception e) {
            
        }
        
    }
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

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
        spTablaTarea = new javax.swing.JScrollPane();
        tbEstadoTarea = new edu.utp.proyectojsg.views.components.table.MyTable();
        labelSubTitle1 = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        btnNuevo = new edu.utp.proyectojsg.views.components.Buttons.SecondaryButton();
        paginador = new edu.utp.proyectojsg.views.components.Paginador();

        setPreferredSize(new java.awt.Dimension(900, 700));

        spMain.setBorder(null);
        spMain.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        main.setBackground(new java.awt.Color(246, 247, 248));
        main.setPreferredSize(new java.awt.Dimension(900, 700));
        main.setLayout(new java.awt.GridBagLayout());

        page.setBackground(new java.awt.Color(246, 247, 248));
        page.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));
        page.setMaximumSize(new java.awt.Dimension(900, 32767));
        page.setMinimumSize(new java.awt.Dimension(900, 700));
        page.setPreferredSize(new java.awt.Dimension(900, 700));

        labelTitleForm1.setText("Gestión de Estados para Tareas");

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));

        labelForm1.setText("Buscar Estado");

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
                        .addComponent(txtFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, 354, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(294, Short.MAX_VALUE))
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

        tbEstadoTarea.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        spTablaTarea.setViewportView(tbEstadoTarea);

        labelSubTitle1.setText("Listado de Estados");
        labelSubTitle1.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N

        btnNuevo.setText("Nuevo Estado");

        javax.swing.GroupLayout panelBorder2Layout = new javax.swing.GroupLayout(panelBorder2);
        panelBorder2.setLayout(panelBorder2Layout);
        panelBorder2Layout.setHorizontalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(spTablaTarea, javax.swing.GroupLayout.DEFAULT_SIZE, 834, Short.MAX_VALUE)
                    .addGroup(panelBorder2Layout.createSequentialGroup()
                        .addComponent(labelSubTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        panelBorder2Layout.setVerticalGroup(
            panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelBorder2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(panelBorder2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelSubTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(spTablaTarea, javax.swing.GroupLayout.PREFERRED_SIZE, 358, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pageLayout = new javax.swing.GroupLayout(page);
        page.setLayout(pageLayout);
        pageLayout.setHorizontalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                        .addComponent(panelBorder2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(paginador, javax.swing.GroupLayout.DEFAULT_SIZE, 854, Short.MAX_VALUE))
                    .addComponent(labelTitleForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(panelBorder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 16, Short.MAX_VALUE))
        );
        pageLayout.setVerticalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addComponent(labelTitleForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(panelBorder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(33, 33, 33)
                .addComponent(panelBorder2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(paginador, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 16, Short.MAX_VALUE))
        );

        main.add(page, new java.awt.GridBagConstraints());

        spMain.setViewportView(main);

        getContentPane().add(spMain, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        
          this.pagina = 1;
          CargarDataGrilla();
        
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
       
        this.pagina = 1;
        this.txtFiltro.setText("");
        CargarDataGrilla();
        
    }//GEN-LAST:event_btnLimpiarActionPerformed

    @Override
    public void update()
   {
       pagina =1;
       CargarDataGrilla();
   }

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
    private javax.swing.JScrollPane spTablaTarea;
    private edu.utp.proyectojsg.views.components.table.MyTable tbEstadoTarea;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtFiltro;
    // End of variables declaration//GEN-END:variables
}
