package edu.utp.proyectojsg.views.pages.admin.trabajadores;

import edu.utp.proyectojsg.controller.TrabajadorController;
import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.models.EmpleadoModel;
import edu.utp.proyectojsg.views.helpers.CommonHelper;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import java.util.List;
import javax.swing.JOptionPane;



public class trabajadorCard extends javax.swing.JPanel {

  
    private EmpleadoModel empleado;
    private TrabajadorController controller; 
   
    public trabajadorCard(EmpleadoModel _empleado) {
        initComponents();
        controller = DependencyFactory.getInstance().getTrabajadorController();
        empleado = _empleado;
        cargarInformacion(empleado);
    }

    
    
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder1 = new edu.utp.proyectojsg.views.components.Cards.PanelBorder();
        jLabel1 = new javax.swing.JLabel();
        lbCodigo = new javax.swing.JLabel();
        lbNombre = new javax.swing.JLabel();
        lbPerfil = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        lbUsuario = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        lbBloqueado = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        btnBloqueo = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        btnEliminar = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        btnEditar = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        btnDetalle = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();

        setOpaque(false);
        setPreferredSize(new java.awt.Dimension(855, 60));

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));
        panelBorder1.setPreferredSize(new java.awt.Dimension(865, 60));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon_user_worker.png"))); // NOI18N

        lbCodigo.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        lbCodigo.setText("71397689");

        lbNombre.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        lbNombre.setText("Junior Mariños");

        lbPerfil.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        lbPerfil.setText("Supervisor");

        jLabel5.setForeground(new java.awt.Color(153, 153, 153));
        jLabel5.setText("Codigo");

        jLabel6.setForeground(new java.awt.Color(153, 153, 153));
        jLabel6.setText("Nombre");

        jLabel7.setForeground(new java.awt.Color(153, 153, 153));
        jLabel7.setText("Perfil");

        lbUsuario.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        lbUsuario.setText("JMarinos");

        jLabel9.setForeground(new java.awt.Color(153, 153, 153));
        jLabel9.setText("Usuario");

        lbBloqueado.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        lbBloqueado.setText("No");

        jLabel11.setForeground(new java.awt.Color(153, 153, 153));
        jLabel11.setText("Estado");

        btnBloqueo.setText("B");
        btnBloqueo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBloqueoActionPerformed(evt);
            }
        });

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

        btnDetalle.setText("V");

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGap(0, 0, 0)
                .addComponent(jLabel1)
                .addGap(18, 18, 18)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel5, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbCodigo, javax.swing.GroupLayout.DEFAULT_SIZE, 76, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lbNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 160, Short.MAX_VALUE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel9, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbUsuario, javax.swing.GroupLayout.DEFAULT_SIZE, 150, Short.MAX_VALUE))
                .addGap(18, 18, 18)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jLabel11, javax.swing.GroupLayout.DEFAULT_SIZE, 85, Short.MAX_VALUE)
                    .addComponent(lbBloqueado, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnBloqueo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 16, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6)
                            .addComponent(jLabel7)
                            .addComponent(jLabel9)
                            .addComponent(jLabel11))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbNombre)
                            .addComponent(lbPerfil)
                            .addComponent(lbCodigo)
                            .addComponent(lbUsuario)
                            .addComponent(lbBloqueado)))
                    .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(btnBloqueo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnDetalle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(8, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(panelBorder1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed

        
     int resultado = DialogHelper.mostrarDialogoEliminar(ApplicationContext.getInstance().getDashboard(), "Eliminar Trabajador", 
               "¿Quieres eliminar a "+empleado.toString()+"?");
        
      
      if(resultado == DialogHelper.RESPUESTA_OK)
      {
          try {
              
              controller.EliminarEmpleado(empleado.getCodigo());
              
              
          } catch (Exception e) {
               JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
          }
      }
        
        
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
     
        trabajadorRegEdit form = new trabajadorRegEdit(empleado);        
        
        DialogHelper.OpenDialog(ApplicationContext.getInstance().getDashboard(), form, "Editar Empleado");
        
        
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnBloqueoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBloqueoActionPerformed
      
        String mensaje = empleado.isBloqueado() 
                ? "¿Desea desbloquear el acceso al empelado '"+empleado.toString()+"' ?" 
                : "¿Desea bloquear el acceso al empelado '"+empleado.toString()+"' ?";
        
        
        int resultado = DialogHelper.mostrarDialogoEliminar(
                ApplicationContext.getInstance().getDashboard(), 
                "Bloqueo Empelado", 
                 mensaje);
        
      
      if(resultado == DialogHelper.RESPUESTA_OK)
      {
          try {
              
              controller.BloqueoEmpleado(empleado.getCodigo());
              
              
          } catch (Exception e) {
               JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
          }
      }
        
    }//GEN-LAST:event_btnBloqueoActionPerformed


    
    private void cargarInformacion(EmpleadoModel emp)
    {
        lbCodigo.setText(emp.getCodigo());
        lbNombre.setText(emp.toString());
        //lbProfesion.setText(emp.getProfesion().getNombre());
        lbPerfil.setText(emp.getPerfil().getNombre());
        lbUsuario.setText(emp.getUsuario());
        lbBloqueado.setText(emp.isBloqueado() ? "Bloqueado" : "Activo");
    }
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnBloqueo;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnDetalle;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnEditar;
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnEliminar;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JLabel lbBloqueado;
    private javax.swing.JLabel lbCodigo;
    private javax.swing.JLabel lbNombre;
    private javax.swing.JLabel lbPerfil;
    private javax.swing.JLabel lbUsuario;
    private edu.utp.proyectojsg.views.components.Cards.PanelBorder panelBorder1;
    // End of variables declaration//GEN-END:variables
}
