package edu.utp.proyectojsg.views.pages.admin.trabajadores;

import edu.utp.proyectojsg.controller.CommonController;
import edu.utp.proyectojsg.controller.TrabajadorController;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.ComboListItemString;
import edu.utp.proyectojsg.models.EmpleadoModel;
import edu.utp.proyectojsg.models.FakeDataDemo;
import edu.utp.proyectojsg.models.PerfilModel;
import edu.utp.proyectojsg.models.ProfesionModel;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import java.awt.Component;
import java.awt.Window;
import java.util.List;
import javax.swing.JDialog;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

public class trabajadorRegEdit extends javax.swing.JPanel {

    private EmpleadoModel empleado;
    private CommonController commonController;
    private TrabajadorController controller;
    public trabajadorRegEdit(EmpleadoModel empl) {
        initComponents();       
        empleado = empl;
        controller = DependencyFactory.getInstance().getTrabajadorController();
        commonController = DependencyFactory.getInstance().getCommonController();
        CargarProfesiones();
        CargarPerfiles();
        CargarGeneros();
        
        cargarFormulario();
        
    }

    
   private void CargarPerfiles()
   {
        cboPerfil.removeAllItems();
        try {
            List<ComboListItem> lista = commonController.GetComboPerfiles();
            for (ComboListItem item : lista) {
                cboPerfil.addItem(item);
            }
            
        } catch (Exception e) {
            
        }
   }
    
   private void CargarProfesiones()
    {
        cboProfesion.removeAllItems();
        try {
            List<ComboListItem> lista = commonController.GetComboProfesiones();
            for (ComboListItem item : lista) {
                cboProfesion.addItem(item);
            }
            
        } catch (Exception e) {
            
        }
        
    }
   
   private void CargarGeneros()
   {
        for (ComboListItemString gen : FakeDataDemo.getGenerosComboList()) {
            cboGenero.addItem(gen);
        }
   }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbTitulo = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnGuardar = new edu.utp.proyectojsg.views.components.Buttons.SecondaryButton();
        btnCancelar = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        txtCodigo = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtCorreo = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm2 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        labelForm3 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtNombre = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm4 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtApellido = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm5 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        cboProfesion = new javax.swing.JComboBox<>();
        labelForm6 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtEdad = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm7 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        cboGenero = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel4 = new javax.swing.JLabel();
        labelForm8 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtUsuario = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm10 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        cboPerfil = new javax.swing.JComboBox<>();

        setBackground(new java.awt.Color(255, 255, 255));

        lbTitulo.setFont(new java.awt.Font("Arial Black", 1, 24)); // NOI18N
        lbTitulo.setText("Registro de Nuevo Empleado");

        jLabel2.setForeground(new java.awt.Color(102, 102, 102));
        jLabel2.setText("Complete los siguientes datos para crear una nuevo cuenta");

        btnGuardar.setText("Guardar");
        btnGuardar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGuardarActionPerformed(evt);
            }
        });

        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCancelarActionPerformed(evt);
            }
        });

        txtCodigo.setPlaceholder("");
        txtCodigo.setPreferredSize(new java.awt.Dimension(100, 32));

        labelForm1.setText("Numero Documento");

        txtCorreo.setPlaceholder("");

        labelForm2.setText("Correo Electronico");

        labelForm3.setText("Nombre");

        txtNombre.setPlaceholder("");

        labelForm4.setText("Apellidos");

        txtApellido.setPlaceholder("Ingrese los apellidos");

        labelForm5.setText("Genero");

        cboProfesion.setFocusable(false);

        labelForm6.setText("Edad");

        txtEdad.setPlaceholder("");

        labelForm7.setText("Profesión");

        cboGenero.setFocusable(false);

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel3.setText("Credenciales de Acceso");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(51, 51, 51));
        jLabel4.setText("Datos Personales");

        labelForm8.setText("Usuario");

        txtUsuario.setPlaceholder("");

        labelForm10.setText("Perfil");

        cboPerfil.setFocusable(false);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(labelForm10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(labelForm7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(labelForm8, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel3, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jLabel4, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, 181, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(txtUsuario, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(cboPerfil, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(jSeparator1, javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18))
                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                        .addComponent(labelForm5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(198, 198, 198)))
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(labelForm6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtApellido, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                            .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbTitulo)
                                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 460, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                        .addComponent(cboProfesion, javax.swing.GroupLayout.Alignment.LEADING, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(layout.createSequentialGroup()
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                                        .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                        .addGap(125, 125, 125))
                                                    .addGroup(layout.createSequentialGroup()
                                                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                            .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                            .addComponent(labelForm3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                                                        .addGap(18, 18, 18)))
                                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                    .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                    .addComponent(labelForm4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                                            .addGroup(layout.createSequentialGroup()
                                                .addComponent(cboGenero, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                                                .addGap(18, 18, 18)
                                                .addComponent(txtEdad, javax.swing.GroupLayout.PREFERRED_SIZE, 224, javax.swing.GroupLayout.PREFERRED_SIZE)))))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(17, 17, 17))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel2)
                .addGap(18, 18, 18)
                .addComponent(jLabel4)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCorreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelForm4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelForm3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelForm6, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelForm5, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(txtEdad, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cboGenero))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelForm7, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboProfesion, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(28, 28, 28)
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 10, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel3)
                .addGap(15, 15, 15)
                .addComponent(labelForm8, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtUsuario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelForm10, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 36, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(15, 15, 15))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed

        DialogHelper.closeDialog(evt);
        
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
       
        try {
            
            String codigo = txtCodigo.getText();
            String correo = txtCorreo.getText();
            String nombres = txtNombre.getText();
            String apellidos = txtApellido.getText();
            int edad = Integer.parseInt(txtEdad.getText());
            ComboListItemString genero = (ComboListItemString)cboGenero.getSelectedItem();
            ComboListItem profesion = (ComboListItem)cboProfesion.getSelectedItem();
            
            String usaurio = txtUsuario.getText();
            
            ComboListItem perfil = (ComboListItem)cboPerfil.getSelectedItem();
            
            if(empleado == null)
            {
                empleado = new EmpleadoModel(
                        codigo,
                        nombres,
                        apellidos,
                         correo,
                        genero.getId(),
                         edad,
                        new ProfesionModel(profesion.getId(), "", "", true),
                        usaurio,
                        new PerfilModel(perfil.getId(),"",false,""),
                        "");
                
                controller.RegistrarEmpleado(empleado);
                        
            }else{
                
                empleado.setNombre(nombres);
                empleado.setApellido(apellidos);
                empleado.setCorreo(correo);
                empleado.setGenero(genero.getId());
                empleado.setEdad(edad);
                empleado.setProfesion(new ProfesionModel(profesion.getId(), "", "", true));
                empleado.setPerfil(new PerfilModel(perfil.getId(),"",false,""));
                empleado.setUsuario(usaurio);
                
                
                controller.ActualizarEmpleado(empleado);
                
            }
                    
            
            
             DialogHelper.closeDialog(evt);
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
        }     
        
    }//GEN-LAST:event_btnGuardarActionPerformed


    private void cargarFormulario()
    {
        if(empleado == null){
            lbTitulo.setText("Registro de Nuevo Empleado");
            txtCodigo.setEditable(true);
        }else{
            lbTitulo.setText("Editar Dato de "+empleado.toString() +"");
            txtCodigo.setText(empleado.getCodigo());
            txtNombre.setText(empleado.getNombre());
            txtApellido.setText(empleado.getApellido());
            txtCorreo.setText(empleado.getCorreo());
            txtUsuario.setText(empleado.getUsuario());
            txtEdad.setText(String.valueOf(empleado.getEdad()));
            txtCodigo.setEditable(false);
        }
        
        if(empleado!= null && empleado.getProfesion() != null)
        {
            cboProfesion.setSelectedItem(new ComboListItem(
                    empleado.getProfesion().getCodigo(),
                    empleado.getProfesion().getNombre()
            ));
            
        }else{
            cboProfesion.setSelectedIndex(0);
        }
        
        if(empleado!= null)
        {
            cboGenero.setSelectedItem(new ComboListItemString(
                    empleado.getGenero(),
                   ""
            ));
            
        }else{
            cboGenero.setSelectedIndex(0);
        }
        
        if(empleado!= null)
        {
            cboPerfil.setSelectedItem(new ComboListItem(
                    empleado.getPerfil().getCodigo(),
                    ""
            ));
            
        }else{
            cboPerfil.setSelectedIndex(0);
        }
        
       
        
    }
    
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnCancelar;
    private edu.utp.proyectojsg.views.components.Buttons.SecondaryButton btnGuardar;
    private javax.swing.JComboBox<ComboListItemString> cboGenero;
    private javax.swing.JComboBox<ComboListItem> cboPerfil;
    private javax.swing.JComboBox<ComboListItem> cboProfesion;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JSeparator jSeparator1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm10;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm2;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm3;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm4;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm5;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm6;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm7;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm8;
    private javax.swing.JLabel lbTitulo;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtApellido;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtCodigo;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtCorreo;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtEdad;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtNombre;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtUsuario;
    // End of variables declaration//GEN-END:variables
}
