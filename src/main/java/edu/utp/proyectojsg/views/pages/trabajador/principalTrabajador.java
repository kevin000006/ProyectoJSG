package edu.utp.proyectojsg.views.pages.trabajador;

import edu.utp.proyectojsg.core.ApplicationContext;


public class principalTrabajador extends javax.swing.JInternalFrame {


    public principalTrabajador() {
        initComponents();
        //lbTitulo.setText("Bienvenido," + ApplicationContext.getInstance().getSesion().toString());
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        spMain = new javax.swing.JScrollPane();
        main = new javax.swing.JPanel();
        page = new javax.swing.JPanel();
        labelTitleForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelTitleForm();
        labelSubTitle1 = new edu.utp.proyectojsg.views.components.Labels.LabelSubTitle();

        spMain.setBorder(null);
        spMain.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        spMain.setPreferredSize(new java.awt.Dimension(900, 800));

        main.setBackground(new java.awt.Color(246, 247, 248));
        main.setPreferredSize(new java.awt.Dimension(900, 800));
        main.setLayout(new java.awt.GridBagLayout());

        page.setBackground(new java.awt.Color(248, 249, 252));
        page.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        page.setPreferredSize(new java.awt.Dimension(900, 800));

        labelTitleForm1.setText("Mi Flujo de Trabajo");

        labelSubTitle1.setText("Gestiona tus tareas: Listas para empezar, en proceso o a la espera de aprobación.");

        javax.swing.GroupLayout pageLayout = new javax.swing.GroupLayout(page);
        page.setLayout(pageLayout);
        pageLayout.setHorizontalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelTitleForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelSubTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, 711, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 169, Short.MAX_VALUE))
        );
        pageLayout.setVerticalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelTitleForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelSubTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(709, Short.MAX_VALUE))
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


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Labels.LabelSubTitle labelSubTitle1;
    private edu.utp.proyectojsg.views.components.Labels.LabelTitleForm labelTitleForm1;
    private javax.swing.JPanel main;
    private javax.swing.JPanel page;
    private javax.swing.JScrollPane spMain;
    // End of variables declaration//GEN-END:variables
}
