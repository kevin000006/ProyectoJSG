package edu.utp.proyectojsg.views;

import com.formdev.flatlaf.FlatIntelliJLaf;
import edu.utp.proyectojsg.controller.TrabajadorController;
import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.models.EmpleadoModel;
import edu.utp.proyectojsg.models.PerfilModel;
import javax.swing.JFrame;
import javax.swing.JOptionPane;


public class login extends javax.swing.JFrame {


    private dashboard frmPrincipal;
    private TrabajadorController controller;
    public login() {
        initComponents();
        
        //frmPrincipal = new dashboard();
        this.controller = DependencyFactory.getInstance().getTrabajadorController();
        this.setLocationRelativeTo(null);         
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        labelTitleForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm();
        labelForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtusuario = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm2 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        btnIniciarSesion = new edu.utp.proyectojsg.views.components.Buttons.SecondaryButton();
        btnSalir = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        txtclave = new edu.utp.proyectojsg.views.components.Inputs.CustomPasswordField();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setMaximumSize(new java.awt.Dimension(1000, 1000));
        setMinimumSize(new java.awt.Dimension(850, 450));
        setUndecorated(true);
        setResizable(false);
        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.LINE_AXIS));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setMaximumSize(new java.awt.Dimension(850, 450));
        jPanel1.setMinimumSize(new java.awt.Dimension(850, 450));

        jLabel1.setBackground(new java.awt.Color(21, 58, 87));
        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/bg_login.png"))); // NOI18N
        jLabel1.setText("jLabel1");
        jLabel1.setOpaque(true);
        jLabel1.setPreferredSize(new java.awt.Dimension(450, 450));

        labelTitleForm1.setForeground(new java.awt.Color(21, 58, 87));
        labelTitleForm1.setText("Sistema de Asignación Estratégica");
        labelTitleForm1.setFont(new java.awt.Font("Verdana", 1, 18)); // NOI18N

        labelForm1.setForeground(new java.awt.Color(21, 58, 87));
        labelForm1.setText("Usuario");
        labelForm1.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        txtusuario.setPlaceholder("");

        labelForm2.setForeground(new java.awt.Color(21, 58, 87));
        labelForm2.setText("Contraseña");
        labelForm2.setFont(new java.awt.Font("Calibri", 1, 14)); // NOI18N

        btnIniciarSesion.setText("Iniciar Sesion");
        btnIniciarSesion.setFont(new java.awt.Font("Calibri", 1, 16)); // NOI18N
        btnIniciarSesion.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIniciarSesionActionPerformed(evt);
            }
        });

        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });

        txtclave.setPlaceholder("");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 432, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(136, 136, 136)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(btnIniciarSesion, javax.swing.GroupLayout.DEFAULT_SIZE, 170, Short.MAX_VALUE)
                            .addComponent(btnSalir, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(labelTitleForm1, javax.swing.GroupLayout.DEFAULT_SIZE, 358, Short.MAX_VALUE)
                            .addComponent(txtusuario, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, 58, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, 82, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtclave, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap(24, Short.MAX_VALUE))))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(labelTitleForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(120, 120, 120)
                .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(txtusuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtclave, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnIniciarSesion, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel1);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        
        
        if(ApplicationContext.getInstance().getDashboard() != null){
            ApplicationContext.getInstance().getDashboard().dispose();
        }
        
        ApplicationContext.getInstance().getLogin().dispose();
        
        
    }//GEN-LAST:event_btnSalirActionPerformed

    private void btnIniciarSesionActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIniciarSesionActionPerformed
       
        try {
            String usuario = txtusuario.getText();
            String clave = txtclave.getText();
            this.controller.IniciarSesion(usuario, clave);
            
            this.setVisible(false);
            ApplicationContext.getInstance().setDashboardInstance(new dashboard());
            ApplicationContext.getInstance().getDashboard().setVisible(true);
            
        } catch (Exception e) {
            
             JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
        }
        
        
        /*EmpleadoModel empleado = new EmpleadoModel();
            
        if(txtusuario.getText().equals("admin"))
        {
            empleado.setCodigo("70000001");
            empleado.setUsuario("Administrador");
            empleado.setNombre("Junior");
            empleado.setApellido("Mariños");
            empleado.setPerfil(new PerfilModel(1,"Administrador",true,""));
        }else if(txtusuario.getText().equals("supervisor"))
        {
            empleado.setUsuario("supervisor");
            empleado.setNombre("Ronald");
            empleado.setApellido("Velasquez");
            empleado.setPerfil(new PerfilModel(2,"Supervisor",true,""));
        }else if(txtusuario.getText().equals("trabajador"))
        {
            empleado.setUsuario("colaborador");
            empleado.setNombre("Liliana");
            empleado.setApellido("Contreras");
            empleado.setPerfil(new PerfilModel(3,"Colaborador",true,""));
        }else{
             JOptionPane.showMessageDialog(
                            null, 
                            "Credenciales incorrectas.", 
                            "Mensaje", 
                            JOptionPane.INFORMATION_MESSAGE);
             return;
        }
        
        ApplicationContext.getInstance().setUsuarioSesion(empleado);
        */
        
        
        
        
    }//GEN-LAST:event_btnIniciarSesionActionPerformed

   
    
    public static void main(String args[]) {
       
        try {
             FlatIntelliJLaf.setup();
             ApplicationContext.getInstance();
             
        } catch (Exception e) {
            System.err.println("Error al aplicar FlatLaf: " + e.getMessage());
        }
        
        login _login = new login();
        ApplicationContext.getInstance().setLogin(_login);
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                _login.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.SecondaryButton btnIniciarSesion;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnSalir;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm2;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm labelTitleForm1;
    private edu.utp.proyectojsg.views.components.Inputs.CustomPasswordField txtclave;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtusuario;
    // End of variables declaration//GEN-END:variables
}
