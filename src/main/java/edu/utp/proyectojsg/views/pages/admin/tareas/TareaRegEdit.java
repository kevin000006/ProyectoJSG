package edu.utp.proyectojsg.views.pages.admin.tareas;

import com.toedter.calendar.JCalendar;
import edu.utp.proyectojsg.controller.CommonController;
import edu.utp.proyectojsg.controller.TareaController;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.models.PrioridadTareaModel;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.views.helpers.DialogHelper;
import java.awt.Component;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import javax.swing.JTextField;

public class TareaRegEdit extends javax.swing.JPanel {

    private TareaModel tarea;
    private Date fechaSet;
    private CommonController commonController;
    private TareaController controller;
    
    public TareaRegEdit(TareaModel tarea) {
        initComponents();
        this.tarea = tarea;
        this.commonController = DependencyFactory.getInstance().getCommonController();
        this.controller = DependencyFactory.getInstance().getTareaController();
        
        startComponents();
        CargarPrioridadTarea();
        CargarInformacion();
        
    }

    private void CargarInformacion(){
    
        if(tarea != null)
        {
            lbTitulo.setText("Editar Tarea");
            
            txtNombre.setText(tarea.getNombre());
            txtDescripcion.setText(tarea.getDescripcion());
            cboPrioridad.setSelectedItem(new ComboListItem(
             tarea.getPrioridad().getCodigo(),
            tarea.getPrioridad().getNombre()
            ));
            
            if(tarea.getFechaLimite() != null){
             fechaSet=  Date.from(
            tarea.getFechaLimite().atZone(ZoneId.systemDefault())
                           .toInstant()
                );
            
            jDateFechaLimite.setDate(fechaSet);
            }
            
           
            
        }else{
            lbTitulo.setText("Registrar Tarea");
            
        }
        
    };
        
    private void startComponents()
    {
        
        Calendar calendario = Calendar.getInstance();
        calendario.set(Calendar.HOUR_OF_DAY, 0);
        calendario.set(Calendar.MINUTE, 0);
        calendario.set(Calendar.SECOND, 0);
        calendario.set(Calendar.MILLISECOND, 0);
        calendario.add(Calendar.DAY_OF_YEAR, 1);
        fechaSet = calendario.getTime(); 
        jDateFechaLimite.setMinSelectableDate(fechaSet); 
        JCalendar calendarioInterno = jDateFechaLimite.getJCalendar();
        if (calendarioInterno != null) {
            calendarioInterno.setMinSelectableDate(fechaSet);
        }

      
        jDateFechaLimite.setDate(fechaSet);        
        Component editorComponent = jDateFechaLimite.getDateEditor().getUiComponent();     
        if (editorComponent instanceof JTextField) {
            JTextField textField = (JTextField) editorComponent;
            textField.setEditable(false);
        }
        
    }
    
    private void CargarPrioridadTarea()
    {
        cboPrioridad.removeAllItems();
        try {
            List<ComboListItem> prioridades = commonController.GetComboPrioridadTarea();
            for (ComboListItem item : prioridades) {
                cboPrioridad.addItem(item);
            }
            
        } catch (Exception e) {
            
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbTitulo = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm();
        labelSubTitle1 = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        labelForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        txtNombre = new edu.utp.proyectojsg.views.components.Inputs.CustomTextField();
        labelForm2 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtDescripcion = new edu.utp.proyectojsg.views.components.Inputs.CustomTextArea();
        labelForm3 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        cboPrioridad = new javax.swing.JComboBox<>();
        labelForm4 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        jSeparator1 = new javax.swing.JSeparator();
        btnGuardar = new edu.utp.proyectojsg.views.components.Buttons.SecondaryButton();
        btnCancelar = new edu.utp.proyectojsg.views.components.Buttons.DefaultButton();
        jDateFechaLimite = new com.toedter.calendar.JDateChooser();

        setBackground(new java.awt.Color(255, 255, 255));
        setBorder(javax.swing.BorderFactory.createEmptyBorder(15, 15, 15, 15));

        lbTitulo.setText("Registrar Nueva Tarea");

        labelSubTitle1.setText("Complete los detalles a continuación para crear una nueva tarea");

        labelForm1.setText("Nombre de tarea");

        labelForm2.setText("Descripcion de la tarea");

        jScrollPane1.setBorder(null);
        jScrollPane1.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        txtDescripcion.setColumns(20);
        txtDescripcion.setRows(3);
        jScrollPane1.setViewportView(txtDescripcion);

        labelForm3.setText("Prioridad");

        cboPrioridad.setFocusable(false);

        labelForm4.setText("Fecha Limite Estimada");

        btnGuardar.setText("Guardar Cambios");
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

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelSubTitle1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(lbTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 445, Short.MAX_VALUE)
                    .addComponent(jScrollPane1)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(cboPrioridad, 0, 200, Short.MAX_VALUE)
                            .addComponent(labelForm3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(labelForm4, javax.swing.GroupLayout.DEFAULT_SIZE, 200, Short.MAX_VALUE)
                            .addComponent(jDateFechaLimite, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(0, 0, Short.MAX_VALUE)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(txtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
            .addComponent(jSeparator1)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelSubTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(27, 27, 27)
                .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelForm3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelForm4, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jDateFechaLimite, javax.swing.GroupLayout.DEFAULT_SIZE, 32, Short.MAX_VALUE)
                        .addGap(106, 106, 106))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(cboPrioridad, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addComponent(jSeparator1, javax.swing.GroupLayout.PREFERRED_SIZE, 14, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(5, 5, 5)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnGuardar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
       
        DialogHelper.closeDialog(evt);
        
    }//GEN-LAST:event_btnCancelarActionPerformed

    private void btnGuardarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGuardarActionPerformed
       
        try {
            
            String nombre = txtNombre.getText();
            String descripcion = txtDescripcion.getText();
            ComboListItem prioridad = (ComboListItem)cboPrioridad.getSelectedItem();
            Date fechaSeleccionada = jDateFechaLimite.getDate();
            LocalDateTime fechalimite = fechaSeleccionada.toInstant() 
            .atZone(ZoneId.systemDefault())                         
            .toLocalDateTime();
            
            if(tarea == null)
            {
                tarea = new TareaModel();
                
                tarea.setNombre(nombre);
                tarea.setDescripcion(descripcion);
                tarea.setFechaLimite(fechalimite);
                tarea.setPrioridad(new PrioridadTareaModel(prioridad.getId(), "", "", "", "", false, 0));
                
                
                controller.RegistrarTarea(tarea);
               
                
            }else{
                tarea.setNombre(nombre);
                tarea.setDescripcion(descripcion);
                tarea.setFechaLimite(fechalimite);
                tarea.setPrioridad(new PrioridadTareaModel(prioridad.getId(), "", "", "", "", false, 0));
                
                
                controller.EditarTarea(tarea);
            }
            
            
            DialogHelper.closeDialog(evt);
            
        } catch (Exception e) {
        }
        
    }//GEN-LAST:event_btnGuardarActionPerformed


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.DefaultButton btnCancelar;
    private edu.utp.proyectojsg.views.components.Buttons.SecondaryButton btnGuardar;
    private javax.swing.JComboBox<ComboListItem> cboPrioridad;
    private com.toedter.calendar.JDateChooser jDateFechaLimite;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm2;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm3;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm4;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle labelSubTitle1;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm lbTitulo;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextArea txtDescripcion;
    private edu.utp.proyectojsg.views.components.Inputs.CustomTextField txtNombre;
    // End of variables declaration//GEN-END:variables
}
