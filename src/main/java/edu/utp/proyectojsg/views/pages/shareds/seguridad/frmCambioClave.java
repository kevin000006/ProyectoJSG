
package edu.utp.proyectojsg.views.pages.shareds.seguridad;

import edu.utp.proyectojsg.controller.TareaController;
import edu.utp.proyectojsg.controller.TrabajadorController;
import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.core.DependencyFactory;
import javax.swing.JOptionPane;


public class frmCambioClave extends javax.swing.JInternalFrame {

    private TrabajadorController trabajadorController;
    public frmCambioClave() {
        initComponents();
        this.trabajadorController = DependencyFactory.getInstance().getTrabajadorController();
        
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        spMain = new javax.swing.JScrollPane();
        main = new javax.swing.JPanel();
        page = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        labelTitleForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm();
        labelSubTitle1 = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        labelForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        labelForm2 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        labelForm3 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtClaveActual = new edu.utp.proyectojsg.views.components.Inputs.CustomPasswordField();
        txtNuevaClave = new edu.utp.proyectojsg.views.components.Inputs.CustomPasswordField();
        txtNuevaClave2 = new edu.utp.proyectojsg.views.components.Inputs.CustomPasswordField();
        btnCambiarClave = new edu.utp.proyectojsg.views.components.Buttons.PrimaryButton();
        jLabel1 = new javax.swing.JLabel();

        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.LINE_AXIS));

        spMain.setBorder(null);
        spMain.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        spMain.setPreferredSize(new java.awt.Dimension(900, 800));

        main.setBackground(new java.awt.Color(246, 247, 248));
        main.setPreferredSize(new java.awt.Dimension(900, 800));
        main.setLayout(new java.awt.GridBagLayout());

        page.setBackground(new java.awt.Color(248, 249, 252));
        page.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        page.setPreferredSize(new java.awt.Dimension(900, 800));
        page.setLayout(new java.awt.GridBagLayout());

        jPanel1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(153, 153, 153), 1, true));
        jPanel1.setOpaque(false);
        jPanel1.setPreferredSize(new java.awt.Dimension(500, 500));

        labelTitleForm1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelTitleForm1.setText("Cambio de Credenciales");

        labelSubTitle1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        labelSubTitle1.setText("Modifica la clave de tu cuenta para mantener la seguridad.");
        labelSubTitle1.setFont(new java.awt.Font("Segoe UI Semibold", 0, 13)); // NOI18N

        labelForm1.setText("Contraseña Actual");

        labelForm2.setText("Nueva contraseña");

        labelForm3.setText("Repita Contraseña");

        btnCambiarClave.setText("Cambiar Contraseña");
        btnCambiarClave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCambiarClaveActionPerformed(evt);
            }
        });

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/img_tapar_cara.png"))); // NOI18N
        jLabel1.setText("jLabel1");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(labelSubTitle1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(100, 100, 100)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(labelForm1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(labelForm2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(labelForm3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtClaveActual, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtNuevaClave, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(txtNuevaClave2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(btnCambiarClave, javax.swing.GroupLayout.DEFAULT_SIZE, 293, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(labelTitleForm1, javax.swing.GroupLayout.DEFAULT_SIZE, 486, Short.MAX_VALUE)))
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(160, 160, 160)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 179, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(17, 17, 17)
                .addComponent(labelTitleForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelSubTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(4, 4, 4)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtClaveActual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNuevaClave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(labelForm3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNuevaClave2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnCambiarClave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.weightx = 0.5;
        gridBagConstraints.weighty = 0.5;
        page.add(jPanel1, gridBagConstraints);

        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTH;
        gridBagConstraints.weightx = 1.0;
        gridBagConstraints.weighty = 1.0;
        main.add(page, gridBagConstraints);

        spMain.setViewportView(main);

        getContentPane().add(spMain);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCambiarClaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarClaveActionPerformed
        
        try {
            
            String claveActual = txtClaveActual.getText();
            String claveNueva = txtNuevaClave.getText();
            String claveNueva2 = txtNuevaClave2.getText();
            
            if(claveActual.isBlank() || claveNueva.isBlank() || claveNueva2.isBlank())
            {
                throw new Exception("Todos los campos son requeridos.");
            }
            
            trabajadorController.CambiarClave(claveActual, claveNueva, claveNueva2);
            
            JOptionPane.showMessageDialog(null,
                    "Contraseña cambiada con exito",
                    "Error!!",
                    JOptionPane.INFORMATION_MESSAGE);
            
            ApplicationContext.getInstance().getDashboard().setVisible(false);
            ApplicationContext.getInstance().getDashboard().dispose();
            ApplicationContext.getInstance().getLogin().limpiarControles();
            ApplicationContext.getInstance().getLogin().setVisible(true);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
        }
        
    }//GEN-LAST:event_btnCambiarClaveActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.PrimaryButton btnCambiarClave;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm2;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm3;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle labelSubTitle1;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm labelTitleForm1;
    private javax.swing.JPanel main;
    private javax.swing.JPanel page;
    private javax.swing.JScrollPane spMain;
    private edu.utp.proyectojsg.views.components.Inputs.CustomPasswordField txtClaveActual;
    private edu.utp.proyectojsg.views.components.Inputs.CustomPasswordField txtNuevaClave;
    private edu.utp.proyectojsg.views.components.Inputs.CustomPasswordField txtNuevaClave2;
    // End of variables declaration//GEN-END:variables
}
