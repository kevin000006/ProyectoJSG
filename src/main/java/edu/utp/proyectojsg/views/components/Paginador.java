
package edu.utp.proyectojsg.views.components;

import edu.utp.proyectojsg.views.components.Buttons.DefaultButton;
import edu.utp.proyectojsg.views.components.Buttons.PrimaryButton;
import java.awt.event.ActionListener;


public class Paginador extends javax.swing.JPanel {

   
    public Paginador() {
        initComponents();
    }

    public void renderPaginador(int paginaActual, int tamanoPagina, int totalRegistros,
            ActionListener pageActionListener)
    {
       panelPaginas.removeAll();
    
        // --- 1. Manejo del Caso Cero Registros (SOLUCIÓN AL ERROR) ---
        if (totalRegistros == 0) {
            lbRegistros.setText("Mostrando 0 de 0 registros.");
            panelPaginas.revalidate();
            panelPaginas.repaint();
           
        }else{
              // --- 2. Cálculo del Total de Páginas (SIN ERROR DE DIVISIÓN POR CERO) ---
                // La fórmula funciona correctamente ahora que totalRegistros > 0
                int totalPages = (totalRegistros + tamanoPagina - 1) / tamanoPagina;

                // --- 3. Renderizado de Botones ---
                for (int i = 1; i <= totalPages; i++)
                {
                    final int pageNumber = i;

                    if (pageNumber != paginaActual) {
                        // Botón de página no activa
                        DefaultButton button = new DefaultButton();
                        button.setText(String.valueOf(pageNumber));

                        // 💡 Asegúrate de que el ActionCommand lleve el número de página
                        button.setActionCommand(String.valueOf(pageNumber)); 
                        button.addActionListener(pageActionListener);

                        panelPaginas.add(button);
                    } else {
                        // Botón de página activa (no necesita Listener)
                        PrimaryButton button = new PrimaryButton();
                        button.setText(String.valueOf(pageNumber));
                        panelPaginas.add(button);
                    }
                }

    }
    
    // --- 4. Cálculo y Texto del Rango de Registros (CORRECCIÓN) ---
    
    // Índice del primer registro de la página actual
    int registroInicio = (paginaActual - 1) * tamanoPagina + 1;
    
    // Índice del último registro (debe ser el menor entre el final teórico y el total real)
    int registroFin = Math.min(registroInicio + tamanoPagina - 1, totalRegistros);
    
    // 💡 Texto mejorado
    lbRegistros.setText("Mostrando " + registroInicio + " al " + registroFin + " de " + totalRegistros + " registros");
    
    // --- 5. Forzar el Redibujado ---
    panelPaginas.revalidate();
    panelPaginas.repaint();
        
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        lbRegistros = new javax.swing.JLabel();
        panelPaginas = new javax.swing.JPanel();

        setOpaque(false);
        setLayout(new java.awt.GridLayout(1, 2));

        jPanel1.setOpaque(false);

        lbRegistros.setFont(new java.awt.Font("Segoe UI Semibold", 0, 12)); // NOI18N
        lbRegistros.setText("1 al 5 de 20 registros");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lbRegistros)
                .addContainerGap(321, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lbRegistros)
                .addContainerGap(12, Short.MAX_VALUE))
        );

        add(jPanel1);

        panelPaginas.setOpaque(false);
        panelPaginas.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.RIGHT));
        add(panelPaginas);
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel jPanel1;
    private javax.swing.JLabel lbRegistros;
    private javax.swing.JPanel panelPaginas;
    // End of variables declaration//GEN-END:variables
}
