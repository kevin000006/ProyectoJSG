/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package edu.utp.proyectojsg.views;

import com.formdev.flatlaf.FlatIntelliJLaf;
import edu.utp.proyectojsg.core.ApplicationContext;
import edu.utp.proyectojsg.models.ComboListItem;
import edu.utp.proyectojsg.views.components.MenuItem;
import edu.utp.proyectojsg.views.pages.admin.Maestras.EstadosTarea;
import edu.utp.proyectojsg.views.pages.admin.Maestras.PrioridadeTarea;
import edu.utp.proyectojsg.views.pages.admin.Maestras.Profesiones;
import edu.utp.proyectojsg.views.pages.admin.principal;
import edu.utp.proyectojsg.views.pages.admin.tareas.Bandeja;
import edu.utp.proyectojsg.views.pages.admin.trabajadores.trabajadores;
import edu.utp.proyectojsg.views.pages.shareds.error.frmSinEquipo;
import edu.utp.proyectojsg.views.pages.shareds.seguridad.frmCambioClave;
import edu.utp.proyectojsg.views.pages.supervisor.principalSupervisor;
import edu.utp.proyectojsg.views.pages.trabajador.principalTrabajador;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JComponent;
import javax.swing.JInternalFrame;
import javax.swing.JLabel;
import javax.swing.border.Border;
import javax.swing.plaf.basic.BasicInternalFrameUI;



public class dashboard extends javax.swing.JFrame {

    private final int ANCHO_SIDEBAR_DEFAULT = 270;
    private login login;
   
    public dashboard() {
        initComponents();
       
        userName.setText(ApplicationContext.getInstance().getSesion().toString());
        userRol.setText(ApplicationContext.getInstance().getSesion().getPerfil().getNombre());
        hUserName.setText("Hola, "+ApplicationContext.getInstance().getSesion().toString());
        lbUltimoIngreso.setText("Ultimo Ingreso: "+ApplicationContext.getInstance().getSesion().getUltimaFechaIngresoFormateada());
        
        if(ApplicationContext.getInstance().getSesion().getPerfil().getCodigo() == 1)
        {
            sectionEquipo.setVisible(false);
        }else{
            
            cboMisEquipos.removeAll();
            for (ComboListItem equipo : ApplicationContext.getInstance().getMisEquipos()) {                                
                cboMisEquipos.addItem(equipo);
            }
            
            sectionEquipo.setVisible(true);
            
            
        }
        
        setLocationRelativeTo(null);
        Border shadowHeader = BorderFactory.createMatteBorder(0, 0, 1, 0,
             //new Color(150, 150, 150)
                new Color(190, 190, 190)
        );
        Border shadowMenu = BorderFactory.createMatteBorder(0, 0, 0, 1,
             new Color(190, 190, 190)
        );
        header.setBorder(shadowHeader);
        sidebar.setBorder(shadowMenu);
        //hLogo.setBorder(shadowMenu);
        escritorio.putClientProperty("FlatLaf.styleClass", "background");
         Border shadowSalir = BorderFactory.createMatteBorder(1, 0, 0, 0,
             new Color(190, 190, 190)
        );
        sSalir.setBorder(shadowSalir);
        
        List<JComponent> opcioens;
        JInternalFrame pageInit;
        switch (ApplicationContext.getInstance().getSesion().getPerfil().getCodigo()) {
            case 1:
                 opcioens = getOpcionesAdministrador();
                 pageInit = new principal();
                break;
            case 2:
                 opcioens = getOpcionesSupervisor();
                 pageInit = ApplicationContext.getInstance().getMisEquipos().isEmpty() ? new frmSinEquipo() : new principalSupervisor();
                break;
            case 3:
                 opcioens = getOpcionesTrabajador();
                 pageInit = ApplicationContext.getInstance().getMisEquipos().isEmpty() ? new frmSinEquipo() : new principalTrabajador();
                break;
            default:
                opcioens = new ArrayList<JComponent>();
                pageInit = null;
        }
        
        ShowPage(pageInit);
        for(JComponent comp : opcioens)
        {
            menu.add(comp);
        }
        
        
        
    }
    
    private void CargarPaginaInicio()
    {
        JInternalFrame pageInit;
        switch (ApplicationContext.getInstance().getSesion().getPerfil().getCodigo()) {
            case 1:                 
                 pageInit = new principal();
                break;
            case 2:
                 pageInit = ApplicationContext.getInstance().getMisEquipos().isEmpty() ? new frmSinEquipo() : new principalSupervisor();
                break;
            case 3:
                 pageInit = ApplicationContext.getInstance().getMisEquipos().isEmpty() ? new frmSinEquipo() : new principalTrabajador();
                break;
            default:
                pageInit = null;
        }
         ShowPage(pageInit);
    }

   
    public Dimension getAnchoSidebar()
    {
        return new Dimension( ANCHO_SIDEBAR_DEFAULT,0);
    }
    
     public List<JComponent> getOpcionesTrabajador()
    {              
        List<JComponent> opcioens = new ArrayList<>();
        
        JInternalFrame myPrincipal = 
                ApplicationContext.getInstance().getMisEquipos().isEmpty() ? new frmSinEquipo() : new principalTrabajador();
        
        opcioens.add(new MenuItem("/images/menu-icon-default.png","Mis Tareas",
                ActionListener ->{ this.ShowPage( myPrincipal);}
        ));

        /*opcioens.add(new MenuItem("/images/menu-icon-default.png","Tareas Completadas",
                ActionListener ->{ this.ShowPage(new principalTrabajador());}
        ));*/
        
        opcioens.add(new MenuItem("/images/menu-icon-default.png","Cambiar Contraseña",
                ActionListener ->{ this.ShowPage(new frmCambioClave());}
        ));
        
        return opcioens;
    }
    
    public List<JComponent> getOpcionesSupervisor()
    {              
        List<JComponent> opcioens = new ArrayList<>();
        
        JInternalFrame myPrincipal = 
                ApplicationContext.getInstance().getMisEquipos().isEmpty() ? new frmSinEquipo() : new principalSupervisor();
        
        
        opcioens.add(new MenuItem("/images/menu-icon-default.png","Principal",
                ActionListener ->{ this.ShowPage(myPrincipal);}
        ));
        
         JInternalFrame myBandeja = 
                ApplicationContext.getInstance().getMisEquipos().isEmpty() ? new frmSinEquipo() : new Bandeja();
        
        
        opcioens.add(new MenuItem("/images/menu-icon-default.png","Gestionar Mis Tareas",
           ActionListener ->{ this.ShowPage(myBandeja);}
        ));

         opcioens.add(new MenuItem("/images/menu-icon-default.png","Cambiar Contraseña",
                ActionListener ->{ this.ShowPage(new frmCambioClave());}
        ));
        
        return opcioens;
    }
    
    
    
    private List<JComponent> getOpcionesAdministrador()
    {
        List<JComponent> opcioens = new ArrayList<>();
        
        opcioens.add(new MenuItem("/images/menu-icon-dashboard.png","Principal",
                ActionListener ->{ this.ShowPage(new principal());}
        ));
        /*
        opcioens.add(getTitleGroupMenu("Reportes"));
       
        opcioens.add(new MenuItem("/images/menu-icon-default.png","Actividades",null));
        */
        opcioens.add(getTitleGroupMenu("MAESTRAS"));
        opcioens.add(new MenuItem("/images/menu-icon-default.png","Empleados",
         ActionListener ->{ this.ShowPage(new trabajadores());}
        ));
        opcioens.add(new MenuItem("/images/menu-icon-default.png","Tareas",
           ActionListener ->{ this.ShowPage(new Bandeja());}
        ));
        opcioens.add(new MenuItem("/images/menu-icon-default.png","Equipos",
           ActionListener ->{ this.ShowPage(new edu.utp.proyectojsg.views.pages.admin.equipos.Bandeja());}
        ));
        opcioens.add(new MenuItem("/images/menu-icon-default.png","Profesiones",
         ActionListener ->{ this.ShowPage(new Profesiones());}
        ));
        opcioens.add(new MenuItem("/images/menu-icon-default.png","Estados",
         ActionListener ->{ this.ShowPage(new EstadosTarea());}
        ));
        opcioens.add(new MenuItem("/images/menu-icon-default.png","Prioridades",
        ActionListener ->{ this.ShowPage(new PrioridadeTarea());}
        ));
        
        
        opcioens.add(getTitleGroupMenu("SEGURIDAD"));
        opcioens.add(new MenuItem("/images/menu-icon-default.png","Cambiar Contraseña",
                ActionListener ->{ this.ShowPage(new frmCambioClave());}
        ));
        
        
        return opcioens;
    }
    
    private void ShowPage(JInternalFrame page)
    {
        CloseAllFrameJDesktopPane();
               
        JInternalFrame ventana = page;
        escritorio.add(ventana);
        ventana.setVisible(true);
        try {
            ventana.setMaximum(true);
            BasicInternalFrameUI ui = (BasicInternalFrameUI) ventana.getUI();
            ui.setNorthPane(null);
        } catch (Exception e) {
        }
    }
    
    private void CloseAllFrameJDesktopPane()
    {
        JInternalFrame[] frames = escritorio.getAllFrames();
        
        for (JInternalFrame frame : frames) {
            try {
                frame.setSelected(false);                        
                frame.setClosed(true);                        
                escritorio.remove(frame);
            } catch (Exception ex) {
                System.err.println("Error al cerrar JInternalFrame: " + ex.getMessage());
                escritorio.remove(frame); 
            }
        }
        escritorio.revalidate();
        escritorio.repaint();        
        
    }
    
    
    private JLabel getTitleGroupMenu(String text)
    {
        JLabel title = new JLabel(text);
        title.setFont(new Font("Segoe UI", Font.BOLD, 13));
        title.setForeground(new Color(204, 204, 204));
        title.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 0));
        
        return title;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        header = new javax.swing.JPanel();
        hLogo = new javax.swing.JPanel();
        logo = new javax.swing.JLabel();
        hInfoUser = new javax.swing.JPanel();
        hUserIcon = new javax.swing.JLabel();
        hUserName = new javax.swing.JLabel();
        sectionEquipo = new javax.swing.JPanel();
        labelForm1 = new edu.utp.proyectojsg.views.components.Labels.LabelForm();
        cboMisEquipos = new javax.swing.JComboBox<>();
        btnCambiarEquipo = new edu.utp.proyectojsg.views.components.Buttons.SecondaryButton();
        escritorio = new javax.swing.JDesktopPane();
        sidebar = new edu.utp.proyectojsg.views.components.sidebar();
        sInfoUser = new javax.swing.JPanel();
        sImgUser = new javax.swing.JPanel();
        userIcon = new javax.swing.JLabel();
        sUserData = new javax.swing.JPanel();
        userName = new javax.swing.JLabel();
        userRol = new javax.swing.JLabel();
        lbUltimoIngreso = new javax.swing.JLabel();
        menu = new javax.swing.JPanel();
        sSalir = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Gestor de Tareas J.S.G");
        setLocationByPlatform(true);
        setMinimumSize(new java.awt.Dimension(1200, 680));
        setPreferredSize(new java.awt.Dimension(1200, 680));
        setSize(new java.awt.Dimension(1200, 680));

        header.setBackground(new java.awt.Color(246, 247, 248));
        header.setPreferredSize(new java.awt.Dimension(0, 50));
        header.setLayout(new java.awt.BorderLayout());

        hLogo.setBackground(new java.awt.Color(34, 46, 60));
        hLogo.setPreferredSize(new java.awt.Dimension(270, 0));
        hLogo.setLayout(new java.awt.BorderLayout());

        logo.setFont(new java.awt.Font("Segoe UI", 3, 16)); // NOI18N
        logo.setForeground(new java.awt.Color(255, 255, 255));
        logo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        logo.setText("Task Master J.S.G");
        hLogo.add(logo, java.awt.BorderLayout.CENTER);

        header.add(hLogo, java.awt.BorderLayout.WEST);

        hInfoUser.setOpaque(false);
        hInfoUser.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT, 10, 10));

        hUserIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-user.png"))); // NOI18N
        hInfoUser.add(hUserIcon);

        hUserName.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        hUserName.setText("Hola, Junior M.");
        hInfoUser.add(hUserName);

        header.add(hInfoUser, java.awt.BorderLayout.EAST);

        labelForm1.setText("Mis Equipos:");

        cboMisEquipos.setFocusable(false);

        btnCambiarEquipo.setText("Ir");
        btnCambiarEquipo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCambiarEquipoActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout sectionEquipoLayout = new javax.swing.GroupLayout(sectionEquipo);
        sectionEquipo.setLayout(sectionEquipoLayout);
        sectionEquipoLayout.setHorizontalGroup(
            sectionEquipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sectionEquipoLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(labelForm1, javax.swing.GroupLayout.PREFERRED_SIZE, 76, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(cboMisEquipos, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnCambiarEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, 49, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(113, Short.MAX_VALUE))
        );
        sectionEquipoLayout.setVerticalGroup(
            sectionEquipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(sectionEquipoLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(sectionEquipoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(labelForm1, javax.swing.GroupLayout.DEFAULT_SIZE, 38, Short.MAX_VALUE)
                    .addComponent(cboMisEquipos, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCambiarEquipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap())
        );

        header.add(sectionEquipo, java.awt.BorderLayout.CENTER);

        getContentPane().add(header, java.awt.BorderLayout.NORTH);

        escritorio.setBackground(new java.awt.Color(246, 247, 248));

        javax.swing.GroupLayout escritorioLayout = new javax.swing.GroupLayout(escritorio);
        escritorio.setLayout(escritorioLayout);
        escritorioLayout.setHorizontalGroup(
            escritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 701, Short.MAX_VALUE)
        );
        escritorioLayout.setVerticalGroup(
            escritorioLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 441, Short.MAX_VALUE)
        );

        getContentPane().add(escritorio, java.awt.BorderLayout.CENTER);

        sidebar.setColor1(new java.awt.Color(34, 46, 60));
        sidebar.setColor2(new java.awt.Color(34, 46, 60));
        sidebar.setLayout(new java.awt.BorderLayout());

        sInfoUser.setBackground(new java.awt.Color(255, 255, 255));
        sInfoUser.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        sInfoUser.setOpaque(false);
        sInfoUser.setPreferredSize(new java.awt.Dimension(270, 80));
        sInfoUser.setLayout(new java.awt.BorderLayout());

        sImgUser.setBackground(new java.awt.Color(204, 255, 255));
        sImgUser.setOpaque(false);
        sImgUser.setPreferredSize(new java.awt.Dimension(60, 0));

        userIcon.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        userIcon.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-user2.png"))); // NOI18N
        userIcon.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        userIcon.setVerticalTextPosition(javax.swing.SwingConstants.TOP);
        sImgUser.add(userIcon);

        sInfoUser.add(sImgUser, java.awt.BorderLayout.WEST);

        sUserData.setBackground(new java.awt.Color(204, 204, 255));
        sUserData.setOpaque(false);
        sUserData.setLayout(new java.awt.BorderLayout());

        userName.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        userName.setForeground(new java.awt.Color(255, 255, 255));
        userName.setText("Junior M.");
        userName.setVerticalAlignment(javax.swing.SwingConstants.BOTTOM);
        userName.setBorder(javax.swing.BorderFactory.createEmptyBorder(5, 0, 0, 0));
        sUserData.add(userName, java.awt.BorderLayout.NORTH);

        userRol.setForeground(new java.awt.Color(204, 204, 204));
        userRol.setText("Administrador");
        userRol.setToolTipText("");
        userRol.setVerticalAlignment(javax.swing.SwingConstants.TOP);
        sUserData.add(userRol, java.awt.BorderLayout.CENTER);

        lbUltimoIngreso.setFont(new java.awt.Font("Segoe UI", 2, 10)); // NOI18N
        lbUltimoIngreso.setForeground(new java.awt.Color(255, 102, 102));
        lbUltimoIngreso.setText("Ultimo Ingreso: 2025-11-25 08:25:55");
        sUserData.add(lbUltimoIngreso, java.awt.BorderLayout.PAGE_END);

        sInfoUser.add(sUserData, java.awt.BorderLayout.CENTER);

        sidebar.add(sInfoUser, java.awt.BorderLayout.NORTH);

        menu.setBorder(javax.swing.BorderFactory.createEmptyBorder(10, 10, 10, 10));
        menu.setOpaque(false);
        menu.setLayout(new javax.swing.BoxLayout(menu, javax.swing.BoxLayout.Y_AXIS));
        sidebar.add(menu, java.awt.BorderLayout.CENTER);

        sSalir.setBorder(javax.swing.BorderFactory.createEmptyBorder(1, 15, 1, 15));
        sSalir.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        sSalir.setOpaque(false);
        sSalir.setPreferredSize(new java.awt.Dimension(270, 50));
        sSalir.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                sSalirMouseClicked(evt);
            }
        });
        sSalir.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 10));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/icon-salir.png"))); // NOI18N
        jLabel1.setHorizontalTextPosition(javax.swing.SwingConstants.LEFT);
        sSalir.add(jLabel1);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 204));
        jLabel2.setText("Salir");
        sSalir.add(jLabel2);

        sidebar.add(sSalir, java.awt.BorderLayout.SOUTH);

        getContentPane().add(sidebar, java.awt.BorderLayout.WEST);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void sSalirMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_sSalirMouseClicked
        
        ApplicationContext.getInstance().getDashboard().setVisible(false);
        ApplicationContext.getInstance().getDashboard().dispose();
         ApplicationContext.getInstance().getLogin().limpiarControles();
        ApplicationContext.getInstance().getLogin().setVisible(true);
        
    }//GEN-LAST:event_sSalirMouseClicked

    private void btnCambiarEquipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCambiarEquipoActionPerformed
      
        ApplicationContext.getInstance().setEquipoContext(
         (ComboListItem)cboMisEquipos.getSelectedItem()
        );
        
        CargarPaginaInicio();
        
        
        
    }//GEN-LAST:event_btnCambiarEquipoActionPerformed

   
    
    public static void main(String args[]) {
       
        try {
             FlatIntelliJLaf.setup();
             
        } catch (Exception e) {
            System.err.println("Error al aplicar FlatLaf: " + e.getMessage());
        }
        dashboard principalForm = new dashboard();
        //ApplicationContext.getInstance().setDashboardInstance(principalForm);
        java.awt.EventQueue.invokeLater(new Runnable() {
            
            public void run() {                
                principalForm.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Buttons.SecondaryButton btnCambiarEquipo;
    private javax.swing.JComboBox<ComboListItem> cboMisEquipos;
    private javax.swing.JDesktopPane escritorio;
    private javax.swing.JPanel hInfoUser;
    private javax.swing.JPanel hLogo;
    private javax.swing.JLabel hUserIcon;
    private javax.swing.JLabel hUserName;
    private javax.swing.JPanel header;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private edu.utp.proyectojsg.views.components.Labels.LabelForm labelForm1;
    private javax.swing.JLabel lbUltimoIngreso;
    private javax.swing.JLabel logo;
    private javax.swing.JPanel menu;
    private javax.swing.JPanel sImgUser;
    private javax.swing.JPanel sInfoUser;
    private javax.swing.JPanel sSalir;
    private javax.swing.JPanel sUserData;
    private javax.swing.JPanel sectionEquipo;
    private edu.utp.proyectojsg.views.components.sidebar sidebar;
    private javax.swing.JLabel userIcon;
    private javax.swing.JLabel userName;
    private javax.swing.JLabel userRol;
    // End of variables declaration//GEN-END:variables
}
