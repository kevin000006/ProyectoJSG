
package edu.utp.proyectojsg.views.pages.admin;

import edu.utp.proyectojsg.controller.TareaController;
import edu.utp.proyectojsg.core.DependencyFactory;
import edu.utp.proyectojsg.models.DashboardResumen;
import edu.utp.proyectojsg.views.helpers.CommonHelper;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.util.List;
import javax.swing.JOptionPane;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.plot.PiePlot;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.RingPlot;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;


public class principal extends javax.swing.JInternalFrame {

     DashboardResumen data;
    private TareaController controller;
    public principal() {
        initComponents();
        
        CommonHelper.setModernScrroll(spMain);
        controller = DependencyFactory.getInstance().getTareaController();
        CargarDataDashboard();
       
        
    }


    
    private void CargarDataDashboard(){
        try {
            
            data = controller.ObtenerDatosDashboard();
        
            
            cdProceso.setData("En Proceso", String.valueOf(data.getTotalEnProgreso())+" Actividades", "En ejecución actualmente.", null);
            cdPendientes.setData("Pendientes", String.valueOf(data.getTotalPendientes())+" Actividades", "Aún no han comenzado.", null);
            cdTerminadas.setData("Terminados", String.valueOf(data.getTotalCerradas())+" Actividades", "Finalizadas y cerradas.", null);
            
            pGraf1.add(getChartPrioridades(data.getPrioridades()));
            pGraf2.add(getChartTendencia4Meses(data.getTendenciaCierre()));
            pGraf3.add(getChartDesempeñoEquipos(data.getTareasPorEquipo()));
           
            
            this.cargarGraficos();
        } catch (Exception e) {
             JOptionPane.showMessageDialog(null,
                    e.getMessage(),
                    "Error!!",
                    JOptionPane.ERROR_MESSAGE);
        }
   
    }
    
    
    
    private void cargarGraficos()
    {
        
      
                
       
        
        
        
    }
    
    private static ChartPanel getChartDesempeñoEquipos(List<DashboardResumen.TareasPorEquipo> datos)
    {
        // 1. Dataset para Línea/Barra: DefaultCategoryDataset (Serie, Valor, Categoría)
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        
        for (DashboardResumen.TareasPorEquipo dato : datos) {
            
            dataset.addValue(dato.getTareasActivas(), "Asignadas", dato.getEquipoNombre());
            dataset.addValue(dato.getTareasCerradasTotales(), "Completadas", dato.getEquipoNombre());
        }
        
        
        
        // 2. Crear el Gráfico de Barras
        JFreeChart chart = ChartFactory.createBarChart(
            "Desempeño por Equipos",
            "Equipo",     // Etiqueta del Eje X
            "Cantidad",        // Etiqueta del Eje Y
            dataset,
            PlotOrientation.VERTICAL,
            true,              // Leyenda (Muestra Asignadas y Completadas)
            true,
            false
        );
        
        // 3. Devolver el Panel de Swing
        
        if(chart.getPlot() instanceof PiePlot) {
        // Estilos para Pastel
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setBackgroundPaint(Color.WHITE);
        // ... otros estilos de PiePlot        
        } else if (chart.getPlot() instanceof CategoryPlot) {
            // Estilos para Barras o Líneas
            CategoryPlot plot = (CategoryPlot) chart.getPlot();
            plot.setBackgroundPaint(Color.WHITE);
            // ... otros estilos de CategoryPlot
        }
    
        chart.setBackgroundPaint(Color.WHITE);
        
        
        
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(500, 300));
        return chartPanel;
    }
    
    
    private static ChartPanel getChartTendencia4Meses(List<DashboardResumen.CerradasPorMes> tendencias)
    {
        // 1. Dataset para Línea/Barra: DefaultCategoryDataset (Serie, Valor, Categoría)
        DefaultCategoryDataset dataset = new DefaultCategoryDataset();
        
        // Simulación de tareas completadas a lo largo de 4 meses
        for (DashboardResumen.CerradasPorMes tendencia : tendencias) {
            dataset.addValue(tendencia.getTareasCerradasMes(), "Completadas", tendencia.getMesCierre());
        }
        
        
      

        // 2. Crear el Gráfico de Líneas
        JFreeChart chart = ChartFactory.createLineChart(
            "Tendencia de Tareas Completadas (Últimos 4 Meses)",
            "Mes",             // Etiqueta del Eje X
            "Cantidad",        // Etiqueta del Eje Y
            dataset,
            PlotOrientation.VERTICAL,
            true,
            true,
            false
        );
        
        // 3. Devolver el Panel de Swing
        
        if(chart.getPlot() instanceof PiePlot) {
        // Estilos para Pastel
        PiePlot plot = (PiePlot) chart.getPlot();
        plot.setBackgroundPaint(Color.WHITE);
        // ... otros estilos de PiePlot        
        } else if (chart.getPlot() instanceof CategoryPlot) {
            // Estilos para Barras o Líneas
            CategoryPlot plot = (CategoryPlot) chart.getPlot();
            plot.setBackgroundPaint(Color.WHITE);
            // ... otros estilos de CategoryPlot
        }
    
        chart.setBackgroundPaint(Color.WHITE);
        
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(500, 300));
        return chartPanel;
    }
    
    private static ChartPanel getChartPrioridades(List<DashboardResumen.PrioridadPorcentaje> prioridades)
    {
        // 1. Dataset para Anillo/Pastel: DefaultPieDataset (Categoría y Valor)
        DefaultPieDataset dataset = new DefaultPieDataset();
        // Datos de ejemplo: Conteo de tareas no finalizadas por prioridad
        
        
        for (DashboardResumen.PrioridadPorcentaje prioridad : prioridades) {
            dataset.setValue("Prioridad "+prioridad.getPrioridadNombre()+" ("+String.valueOf(prioridad.getPorcentaje())+"%)", prioridad.getCantidadTareas());
        }
        
        //dataset.setValue("Prioridad Media (45%)", 65);
        //dataset.setValue("Prioridad Baja (20%)", 30); // Total de 145 tareas pendientes

        // 2. Crear el Gráfico de Anillo
        JFreeChart chart = ChartFactory.createRingChart(
            "Prioridad de Tareas Totales", // Título
            dataset,
            true,  // Mostrar Leyenda
            true,  // Mostrar Tooltips
            false  // URLs
        );
        
        // 3. ✨ APLICAR ESTILOS Y TRANSPARENCIA ✨
        
        // Fondo General del Gráfico: Transparente
        chart.setBackgroundPaint(null); 
        
        // Plot (Área de dibujo del Anillo)
        RingPlot plot = (RingPlot) chart.getPlot();
        
        // Fondo del Plot: Transparente
        plot.setBackgroundPaint(null); 
        plot.setOutlineVisible(false); // Quitar el borde del área de dibujo
        
        // Opcional: Personalizar el agujero central
        plot.setSectionDepth(0.40); // Define el grosor del anillo
        plot.setSeparatorsVisible(false); // Quita las líneas entre secciones para un look más limpio
        
        // Opcional: Quitar leyenda si no la quieres
        // chart.removeLegend();
        
        // 4. Devolver el Panel de Swing
        ChartPanel chartPanel = new ChartPanel(chart);
        chartPanel.setPreferredSize(new Dimension(300, 300));
        chartPanel.setOpaque(false); // Importante: Asegura que el ChartPanel es transparente
        return chartPanel;
    }
    
    
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        spMain = new javax.swing.JScrollPane();
        main = new javax.swing.JPanel();
        page = new javax.swing.JPanel();
        pCardInfo = new edu.utp.proyectojsg.views.components.Cards.PanelBorder();
        cdTerminadas = new edu.utp.proyectojsg.views.components.Cards.CardDashboard();
        cdProceso = new edu.utp.proyectojsg.views.components.Cards.CardDashboard();
        cdPendientes = new edu.utp.proyectojsg.views.components.Cards.CardDashboard();
        ptitulo = new javax.swing.JPanel();
        lbBienvenida = new javax.swing.JLabel();
        psubtitulo = new javax.swing.JPanel();
        lbSubTitulo = new javax.swing.JLabel();
        ptitulografrico = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        pGraficos = new javax.swing.JPanel();
        pGraf1 = new javax.swing.JPanel();
        pGraf2 = new javax.swing.JPanel();
        pGraf3 = new javax.swing.JPanel();

        setBackground(new java.awt.Color(188, 188, 202));
        setBorder(null);
        setAutoscrolls(true);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setPreferredSize(new java.awt.Dimension(900, 324));

        spMain.setBorder(null);
        spMain.setHorizontalScrollBarPolicy(javax.swing.ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        spMain.setMinimumSize(new java.awt.Dimension(900, 5));
        spMain.setPreferredSize(new java.awt.Dimension(900, 102));

        main.setBackground(new java.awt.Color(213, 213, 218));
        main.setMinimumSize(new java.awt.Dimension(0, 0));
        main.setLayout(new java.awt.GridBagLayout());

        page.setBackground(new java.awt.Color(248, 249, 252));
        page.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(204, 204, 204)));
        page.setForeground(new java.awt.Color(190, 190, 190));
        page.setAutoscrolls(true);
        page.setMaximumSize(new java.awt.Dimension(900, 10000));
        page.setMinimumSize(new java.awt.Dimension(900, 1070));
        page.setPreferredSize(new java.awt.Dimension(900, 1070));

        pCardInfo.setBackground(new java.awt.Color(255, 255, 255));
        pCardInfo.setLayout(new java.awt.GridLayout(1, 3, 10, 10));

        cdTerminadas.setColor1(new java.awt.Color(142, 142, 250));
        cdTerminadas.setColor2(new java.awt.Color(123, 123, 245));
        cdTerminadas.setMinimumSize(new java.awt.Dimension(240, 130));
        cdTerminadas.setPreferredSize(new java.awt.Dimension(240, 130));
        pCardInfo.add(cdTerminadas);

        cdProceso.setColor1(new java.awt.Color(186, 123, 247));
        cdProceso.setColor2(new java.awt.Color(167, 94, 236));
        cdProceso.setMinimumSize(new java.awt.Dimension(240, 130));
        cdProceso.setPreferredSize(new java.awt.Dimension(240, 130));
        pCardInfo.add(cdProceso);

        cdPendientes.setColor1(new java.awt.Color(241, 208, 62));
        cdPendientes.setColor2(new java.awt.Color(211, 184, 61));
        cdPendientes.setMinimumSize(new java.awt.Dimension(240, 130));
        cdPendientes.setPreferredSize(new java.awt.Dimension(240, 130));
        pCardInfo.add(cdPendientes);

        ptitulo.setOpaque(false);
        ptitulo.setPreferredSize(new java.awt.Dimension(369, 100));
        ptitulo.setLayout(new javax.swing.BoxLayout(ptitulo, javax.swing.BoxLayout.LINE_AXIS));

        lbBienvenida.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lbBienvenida.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lbBienvenida.setText("Bienvenido, Junior M.");
        lbBienvenida.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        ptitulo.add(lbBienvenida);

        psubtitulo.setOpaque(false);
        psubtitulo.setPreferredSize(new java.awt.Dimension(0, 100));
        psubtitulo.setLayout(new javax.swing.BoxLayout(psubtitulo, javax.swing.BoxLayout.LINE_AXIS));

        lbSubTitulo.setForeground(new java.awt.Color(102, 102, 102));
        lbSubTitulo.setText("Aqui tienes un resumen del estado general de las actividades.");
        lbSubTitulo.setPreferredSize(new java.awt.Dimension(322, 17));
        psubtitulo.add(lbSubTitulo);

        ptitulografrico.setBorder(javax.swing.BorderFactory.createMatteBorder(0, 0, 1, 0, new java.awt.Color(204, 204, 204)));
        ptitulografrico.setForeground(new java.awt.Color(204, 204, 204));
        ptitulografrico.setOpaque(false);
        ptitulografrico.setLayout(new javax.swing.BoxLayout(ptitulografrico, javax.swing.BoxLayout.LINE_AXIS));

        jLabel2.setFont(new java.awt.Font("SansSerif", 1, 18)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(204, 204, 204));
        jLabel2.setText("Análisis y Tendencias de Tareas");
        ptitulografrico.add(jLabel2);

        pGraficos.setBackground(new java.awt.Color(255, 255, 255));
        pGraficos.setLayout(new java.awt.GridLayout(1, 2));

        pGraf1.setOpaque(false);
        pGraf1.setLayout(new javax.swing.BoxLayout(pGraf1, javax.swing.BoxLayout.LINE_AXIS));
        pGraficos.add(pGraf1);

        pGraf2.setOpaque(false);
        pGraf2.setLayout(new javax.swing.BoxLayout(pGraf2, javax.swing.BoxLayout.LINE_AXIS));
        pGraficos.add(pGraf2);

        pGraf3.setOpaque(false);
        pGraf3.setLayout(new javax.swing.BoxLayout(pGraf3, javax.swing.BoxLayout.LINE_AXIS));

        javax.swing.GroupLayout pageLayout = new javax.swing.GroupLayout(page);
        page.setLayout(pageLayout);
        pageLayout.setHorizontalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(pageLayout.createSequentialGroup()
                        .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                            .addComponent(psubtitulo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ptitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 884, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(16, 16, 16))
                    .addGroup(pageLayout.createSequentialGroup()
                        .addGroup(pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(pGraf3, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(pGraficos, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(ptitulografrico, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                            .addComponent(pCardInfo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                        .addContainerGap())))
        );
        pageLayout.setVerticalGroup(
            pageLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pageLayout.createSequentialGroup()
                .addComponent(ptitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(psubtitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(pCardInfo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(59, 59, 59)
                .addComponent(ptitulografrico, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pGraficos, javax.swing.GroupLayout.PREFERRED_SIZE, 382, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(pGraf3, javax.swing.GroupLayout.PREFERRED_SIZE, 300, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        main.add(page, new java.awt.GridBagConstraints());

        spMain.setViewportView(main);

        getContentPane().add(spMain, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private edu.utp.proyectojsg.views.components.Cards.CardDashboard cdPendientes;
    private edu.utp.proyectojsg.views.components.Cards.CardDashboard cdProceso;
    private edu.utp.proyectojsg.views.components.Cards.CardDashboard cdTerminadas;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel lbBienvenida;
    private javax.swing.JLabel lbSubTitulo;
    private javax.swing.JPanel main;
    private edu.utp.proyectojsg.views.components.Cards.PanelBorder pCardInfo;
    private javax.swing.JPanel pGraf1;
    private javax.swing.JPanel pGraf2;
    private javax.swing.JPanel pGraf3;
    private javax.swing.JPanel pGraficos;
    private javax.swing.JPanel page;
    private javax.swing.JPanel psubtitulo;
    private javax.swing.JPanel ptitulo;
    private javax.swing.JPanel ptitulografrico;
    private javax.swing.JScrollPane spMain;
    // End of variables declaration//GEN-END:variables
}
