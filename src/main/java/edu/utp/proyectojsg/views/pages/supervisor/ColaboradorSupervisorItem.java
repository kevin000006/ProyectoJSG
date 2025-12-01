package edu.utp.proyectojsg.views.pages.supervisor;

import edu.utp.proyectojsg.models.EmpeladoInEquipoModel;


public class ColaboradorSupervisorItem extends javax.swing.JPanel {

    private EmpeladoInEquipoModel empelado;
   
    public ColaboradorSupervisorItem(EmpeladoInEquipoModel empelado) {
        initComponents();
        
        this.empelado = empelado;
        CargarInfo();
    }

    
    private void CargarInfo()
    {
        lbEmplado.setText(empelado.toString());
        if(empelado.getProfesion()==null){
            lbProfesion.setText("");
        }else{
            lbProfesion.setText(empelado.getProfesion().getNombre());
        }
        
        int total_tareas = empelado.getTotal_tareas_no_canceladas();
        int cerradas = empelado.getTareas_cerradas();
        jpProgreso.setMaximum(total_tareas);
        jpProgreso.setValue(cerradas);
        
        lbStatus.setText(String.valueOf(cerradas)+"/"+String.valueOf(total_tareas));
        
    }
  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        panelBorder1 = new edu.utp.proyectojsg.views.components.Cards.PanelBorder();
        jLabel1 = new javax.swing.JLabel();
        lbEmplado = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        lbProfesion = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();
        labelForm2 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        jpProgreso = new javax.swing.JProgressBar();
        lbStatus = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();

        setMaximumSize(new java.awt.Dimension(390, 130));
        setMinimumSize(new java.awt.Dimension(390, 130));
        setOpaque(false);
        setPreferredSize(new java.awt.Dimension(390, 130));
        setLayout(new java.awt.BorderLayout());

        panelBorder1.setBackground(new java.awt.Color(255, 255, 255));
        panelBorder1.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-user2.png"))); // NOI18N

        lbEmplado.setText("Jhon Kevin Mariños Laguna");

        lbProfesion.setText("Ingeniero Bailarin");
        lbProfesion.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N

        labelForm2.setText("Status Tareas");

        jpProgreso.setForeground(new java.awt.Color(255, 122, 0));
        jpProgreso.setMaximum(5);
        jpProgreso.setValue(3);

        lbStatus.setText("3/5");

        javax.swing.GroupLayout panelBorder1Layout = new javax.swing.GroupLayout(panelBorder1);
        panelBorder1.setLayout(panelBorder1Layout);
        panelBorder1Layout.setHorizontalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jpProgreso, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(lbProfesion, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(lbEmplado, javax.swing.GroupLayout.DEFAULT_SIZE, 210, Short.MAX_VALUE))
                        .addGap(0, 96, Short.MAX_VALUE))
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(lbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        panelBorder1Layout.setVerticalGroup(
            panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(panelBorder1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(panelBorder1Layout.createSequentialGroup()
                        .addComponent(lbEmplado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(lbProfesion, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jLabel1))
                .addGap(24, 24, 24)
                .addGroup(panelBorder1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelForm2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lbStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jpProgreso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        add(panelBorder1, java.awt.BorderLayout.CENTER);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel1;
    private javax.swing.JProgressBar jpProgreso;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm2;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm lbEmplado;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle lbProfesion;
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle lbStatus;
    private edu.utp.proyectojsg.views.components.Cards.PanelBorder panelBorder1;
    // End of variables declaration//GEN-END:variables
}
