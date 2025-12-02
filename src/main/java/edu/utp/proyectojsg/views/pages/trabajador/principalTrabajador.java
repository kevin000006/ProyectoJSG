package edu.utp.proyectojsg.views.pages.trabajador;

import edu.utp.proyectojsg.controller.TareaController;
import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.models.TareaModel;
import edu.utp.proyectojsg.repository.IDataObserver;
import edu.utp.proyectojsg.views.helpers.CommonHelper;
import edu.utp.proyectojsg.views.pages.trabajador.tareaItemCard;
import java.util.List;
import javax.swing.Box;
import javax.swing.JOptionPane;


public class principalTrabajador extends javax.swing.JInternalFrame implements IDataObserver{


    private TareaController tareaController;
    public principalTrabajador() {
        initComponents();
         CommonHelper.setModernScrroll(spMain);
        tareaController = DependencyFactory.getInstance().getTareaController();
        tareaController.tareaRespository.addObserver(this);
        CargarTareas();
        
        
    }

    @Override
    public void update()
    {
        CargarTareas();
    }
    
    private void CargarTareas()
    {
        try {
            
            int equipo = ApplicationContext.getInstance().getEquipoContext().getId();
            String colaborador = ApplicationContext.getInstance().getSesion().getCodigo();
            
            List<TareaModel> tareas = tareaController.GetTareasActivasXColabotadorEquipo(colaborador, equipo);
            pTareas.removeAll();
            for (TareaModel tarea : tareas) {
                 pTareas.add(Box.createVerticalStrut(5));
                tareaItemCard component = new tareaItemCard(tarea);            
                pTareas.add(component);
                pTareas.add(Box.createVerticalStrut(5));
            }
            pTareas.revalidate();
            pTareas.repaint();
            
            
            
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
        }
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
        spTareas = new javax.swing.JScrollPane();
        pTareas = new javax.swing.JPanel();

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

        pTareas.setBackground(new java.awt.Color(248, 249, 252));
        pTareas.setLayout(new javax.swing.BoxLayout(pTareas, javax.swing.BoxLayout.Y_AXIS));
        spTareas.setViewportView(pTareas);

        javax.swing.GroupLayout pageLayout = new javax.swing.GroupLayout(page);
        page.setLayout(pageLayout);
        pageLayout.setHorizontalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(labelTitleForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(labelSubTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, 711, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 169, Short.MAX_VALUE))
            .addGroup(pageLayout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(spTareas, javax.swing.GroupLayout.PREFERRED_SIZE, 840, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        pageLayout.setVerticalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelTitleForm1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(labelSubTitle1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(43, 43, 43)
                .addComponent(spTareas, javax.swing.GroupLayout.PREFERRED_SIZE, 600, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(66, Short.MAX_VALUE))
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
    private javax.swing.JPanel pTareas;
    private javax.swing.JPanel page;
    private javax.swing.JScrollPane spMain;
    private javax.swing.JScrollPane spTareas;
    // End of variables declaration//GEN-END:variables
}
