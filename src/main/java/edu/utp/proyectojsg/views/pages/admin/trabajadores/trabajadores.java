package edu.utp.proyectojsg.views.pages.admin.trabajadores;

import edu.utp.proyectojsg.controller.CommonController;
import edu.utp.proyectojsg.controller.TrabajadorController;
import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.core.ResponsePaginador;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.EmpleadoModel;
import edu.utp.proyectojsg.models.FakeDataDemo;
import edu.utp.proyectojsg.repository.IDataObserver;
import edu.utp.proyectojsg.views.components.ScrollBar;
import edu.utp.proyectojsg.views.dashboard;
import edu.utp.proyectojsg.views.helpers.CommonHelper;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.Box;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.TableModel;


public class trabajadores extends javax.swing.JInternalFrame implements IDataObserver{

 
    private dashboard frmPrincipal;
    private int pagina  =1, itemsPage = 5;
    private TrabajadorController controller; 
    private CommonController commonController;
    public trabajadores() {
        initComponents();
        
        frmPrincipal = ApplicationContext.getInstance().getDashboard();
        controller = DependencyFactory.getInstance().getTrabajadorController();
        controller.trabajadorRepository.addObserver(this);
        commonController = DependencyFactory.getInstance().getCommonController();
        
        startComponents();  
        CargarProfesiones();
        CargarTrabajadores();
        
        CargarTrabajadores();
        
        
    }
    
    private void startComponents()
    {        
        CommonHelper.setModernScrroll(spMain);
    }
    
    private void CargarProfesiones()
    {
        cboProfesion.removeAllItems();
        try {
            List<ComboListItem> profesiones = commonController.GetComboProfesiones();
            for (ComboListItem profesion : profesiones) {
                cboProfesion.addItem(profesion);
            }
            
        } catch (Exception e) {
            
        }
        
    }
    
    private void CargarTrabajadores()
    {
        try {
            
            String filtros = fNroDocumento.getText() + "|" + fNombreApellido.getText() + "|" +  String.valueOf(((ComboListItem)cboProfesion.getSelectedItem()).getId());
            
            ResponsePaginador<EmpleadoModel> response = controller.GetParofesionPaginado(filtros, pagina, itemsPage);
                panelTrabajdores.removeAll();
                for (EmpleadoModel empleado : response.getData()) {
                    trabajadorCard item = new trabajadorCard(empleado);

                    panelTrabajdores.add(item);
                    panelTrabajdores.add(Box.createVerticalStrut(10));
                }

                paginadorTrabajador.renderPaginador(pagina,itemsPage, response.getTotal(),getAccionCambioPagina());
        
                panelTrabajdores.repaint();
                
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
            CargarTrabajadores();
        };
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        spMain = new javax.swing.JScrollPane();
        main = new javax.swing.JPanel();
        page = new javax.swing.JPanel();
        panelFiltro = new edu.utp.proyectojsg.views.components.Cards.PanelBorder();
        fNroDocumento = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        fNombreApellido = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        cboProfesion = new javax.swing.JComboBox<>();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnBuscar = new edu.utp.proyectojsg.views.components.Buttons.PrimaryButton();
        btnLimpiar = new edu.utp.proyectojsg.views.components.Buttons.InfoButton();
        titulo = new javax.swing.JLabel();
        btnNuevo = new edu.utp.proyectojsg.views.components.Buttons.SecondaryButton();
        panelTrabajdores = new javax.swing.JPanel();
        jLabel4 = new javax.swing.JLabel();
        paginadorTrabajador = new edu.utp.proyectojsg.views.components.Paginador();

        setBackground(new java.awt.Color(246, 247, 248));
        setPreferredSize(new java.awt.Dimension(900, 900));

        spMain.setBorder(null);
        spMain.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        main.setBackground(new java.awt.Color(246, 247, 248));
        main.setPreferredSize(new java.awt.Dimension(900, 700));
        main.setLayout(new java.awt.GridBagLayout());

        page.setBackground(new java.awt.Color(248, 249, 252));
        page.setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));
        page.setOpaque(false);
        page.setPreferredSize(new java.awt.Dimension(900, 700));

        panelFiltro.setBackground(new java.awt.Color(255, 255, 255));

        fNroDocumento.setPlaceholder("");

        fNombreApellido.setPlaceholder("");

        cboProfesion.setFocusable(false);

        jLabel1.setText("Nro Documento");

        jLabel2.setText("Nombres y Apellidos");

        jLabel3.setText("Profesión");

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

        javax.swing.GroupLayout panelFiltroLayout = new javax.swing.GroupLayout(panelFiltro);
        panelFiltro.setLayout(panelFiltroLayout);
        panelFiltroLayout.setHorizontalGroup(
            panelFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelFiltroLayout.createSequentialGroup()
                .addGroup(panelFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addGroup(panelFiltroLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(panelFiltroLayout.createSequentialGroup()
                        .addGap(19, 19, 19)
                        .addGroup(panelFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(fNroDocumento, javax.swing.GroupLayout.DEFAULT_SIZE, 244, Short.MAX_VALUE)
                            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(18, 18, 18)
                        .addGroup(panelFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(fNombreApellido, javax.swing.GroupLayout.PREFERRED_SIZE, 271, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 242, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(panelFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(cboProfesion, 0, 253, Short.MAX_VALUE)
                            .addComponent(jLabel3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                .addGap(27, 27, 27))
        );
        panelFiltroLayout.setVerticalGroup(
            panelFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, panelFiltroLayout.createSequentialGroup()
                .addContainerGap(17, Short.MAX_VALUE)
                .addGroup(panelFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel3)
                    .addGroup(panelFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jLabel1)
                        .addComponent(jLabel2)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(panelFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(fNroDocumento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(fNombreApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cboProfesion, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(16, 16, 16)
                .addGroup(panelFiltroLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnLimpiar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        titulo.setFont(new java.awt.Font("Arial Black", 1, 30)); // NOI18N
        titulo.setText("Empleados");

        btnNuevo.setText("Nuevo Empleado");
        btnNuevo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNuevoActionPerformed(evt);
            }
        });

        panelTrabajdores.setOpaque(false);
        panelTrabajdores.setLayout(new javax.swing.BoxLayout(panelTrabajdores, javax.swing.BoxLayout.Y_AXIS));

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setText("Bandeja de Empleados");

        javax.swing.GroupLayout pageLayout = new javax.swing.GroupLayout(page);
        page.setLayout(pageLayout);
        pageLayout.setHorizontalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(panelTrabajdores, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, pageLayout.createSequentialGroup()
                        .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 256, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnNuevo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(paginadorTrabajador, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 0, Short.MAX_VALUE)
                    .addComponent(titulo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(panelFiltro, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap())
        );
        pageLayout.setVerticalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(titulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(panelFiltro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel4, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnNuevo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(11, 11, 11)
                .addComponent(panelTrabajdores, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(paginadorTrabajador, javax.swing.GroupLayout.PREFERRED_SIZE, 42, javax.swing.GroupLayout.PREFERRED_SIZE)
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
        
        trabajadorRegEdit form = new trabajadorRegEdit(null);        
        
        DialogHelper.OpenDialog(ApplicationContext.getInstance().getDashboard(), form, "Nuevo Empleado");
       
    }//GEN-LAST:event_btnNuevoActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
      
        pagina = 1;
        CargarTrabajadores();
        
        
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void btnLimpiarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLimpiarActionPerformed
      
        fNroDocumento.setText("");
        fNombreApellido.setText("");
        cboProfesion.setSelectedIndex(0);
        
        pagina = 1;
        CargarTrabajadores();
        
    }//GEN-LAST:event_btnLimpiarActionPerformed

    @Override
    public void update() {
    
        pagina = 1;
        CargarTrabajadores();
        
    }
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.PrimaryButton btnBuscar;
    private edu.utp.proyectojsg.views.components.Buttons.InfoButton btnLimpiar;
    private edu.utp.proyectojsg.views.components.Buttons.SecondaryButton btnNuevo;
    private javax.swing.JComboBox<ComboListItem> cboProfesion;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField fNombreApellido;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField fNroDocumento;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPanel main;
    private javax.swing.JPanel page;
    private edu.utp.proyectojsg.views.components.Paginador paginadorTrabajador;
    private edu.utp.proyectojsg.views.components.Cards.PanelBorder panelFiltro;
    private javax.swing.JPanel panelTrabajdores;
    private javax.swing.JScrollPane spMain;
    private javax.swing.JLabel titulo;
    // End of variables declaration//GEN-END:variables

   
}
