package edu.utp.proyectojsg.views.pages.shareds.bitacoraTarea;

import edu.utp.proyectojsg.models.BitacoraTareaModel;
import java.awt.Color;


public class bitacoraItem extends javax.swing.JPanel {

    private BitacoraTareaModel registro;
    public bitacoraItem(BitacoraTareaModel _registro) {
        initComponents();
        
        this.registro = _registro;
        renderInformacion();
    }

    
    
    private void renderInformacion()
    {
        lbFecha.setText(registro.getFechaRegistroFormateada());
        
        if(registro.getEstadoOrigen() != null)
        {
            lbEstadoInicial.setTagColor(Color.decode(registro.getEstadoOrigen().getColorTag()));
            lbEstadoInicial.setText(registro.getEstadoOrigen().getNombre());
            lbEstadoInicial.setTextColor(Color.decode(registro.getEstadoOrigen().getColorTexto()));
        }else{
            lbEstadoInicial.setVisible(false);
        }
        
        lbEstadoSiguiente.setTagColor(Color.decode(registro.getEstadoDestino().getColorTag()));
        lbEstadoSiguiente.setText(registro.getEstadoDestino().getNombre());
        lbEstadoSiguiente.setTextColor(Color.decode(registro.getEstadoDestino().getColorTexto()));
        
        lbComentario.setText(registro.getComentario());
        
        lbResponsable.setText(registro.getEmpleadoResponsable().toString() + "(" + registro.getEmpleadoResponsable().getPerfil().getNombre() + ")");
        
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        panelBorder1 = new edu.utp.proyectojsg.views.components.Cards.PanelBorder();
        lbFecha = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        lbResponsable = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        lbEstadoInicial = new edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors();
        labelForm2 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        lbEstadoSiguiente = new edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors();
        labelForm3 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        jScrollPane2 = new javax.swing.JScrollPane();
        lbComentario = new javax.swing.JTextArea();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        setBorder(javax.swing.BorderFactory.createEmptyBorder(3, 3, 6, 3));
        setMaximumSize(new java.awt.Dimension(540, 110));
        setMinimumSize(new java.awt.Dimension(540, 110));
        setOpaque(false);
        setPreferredSize(new java.awt.Dimension(540, 110));
        setLayout(new javax.swing.BoxLayout(this, javax.swing.BoxLayout.LINE_AXIS));

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));

        lbFecha.setText("15/11/2025 - 08:00");

        lbResponsable.setText("Junior Mariños (Supervisor)");

        lbEstadoInicial.setText("Pendiente");
        lbEstadoInicial.setTagColor(new java.awt.Color(204, 204, 204));
        lbEstadoInicial.setTextColor(new java.awt.Color(102, 102, 102));

        labelForm2.setText(" a");

        lbEstadoSiguiente.setText("En Curso");
        lbEstadoSiguiente.setTagColor(new java.awt.Color(204, 255, 204));
        lbEstadoSiguiente.setTextColor(new java.awt.Color(0, 102, 51));

        labelForm3.setText("Tarea cambio");

        jScrollPane2.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 1, 0, 0, new java.awt.Color(204, 204, 204)));
        jScrollPane2.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);

        lbComentario.setColumns(20);
        lbComentario.setFont(new java.awt.Font("Segoe UI", 2, 12)); // NOI18N
        lbComentario.setRows(2);
        lbComentario.setText("El requisito del endpoint ha cambiado y la funcionalidad será obsoleta. Tarea se cancela.");
        lbComentario.setFocusable(false);
        jScrollPane2.setViewportView(lbComentario);

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(jScrollPane2)
                        .addContainerGap())
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(lbResponsable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(lbFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 138, Short.MAX_VALUE)
                        .addComponent(labelForm3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(lbEstadoInicial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lbEstadoSiguiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(17, 17, 17))))
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbFecha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbEstadoInicial, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbEstadoSiguiente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelForm3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(lbResponsable, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(6, 6, 6)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        add(panelBorder1);

        getAccessibleContext().setAccessibleName("");
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTextArea jTextArea1;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm2;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm3;
    private javax.swing.JTextArea lbComentario;
    private edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors lbEstadoInicial;
    private edu.utp.proyectojsg.views.components.Labels.LabelStye2Colors lbEstadoSiguiente;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle lbFecha;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm lbResponsable;
    private edu.utp.proyectojsg.views.components.Cards.PanelBorder panelBorder1;
    // End of variables declaration//GEN-END:variables
}
