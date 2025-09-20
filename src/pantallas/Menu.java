/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package pantallas;
import disenos.*;
import javax.swing.JOptionPane;

public class Menu extends javax.swing.JFrame {
    FuncionesDiseño diseño = new FuncionesDiseño();
    public Menu() {
        initComponents();
        jLabel1.setIcon(diseño.crearImagen("/imagenes/titulo.png",300 , 200)); 
        jLabel3.setIcon(diseño.crearImagen("/carros/Vortex X9.png",100 , 90)); 
        jLabel2.setIcon(diseño.crearImagen("/carros/Pc.png",100 , 90)); 
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {
        java.awt.GridBagConstraints gridBagConstraints;

        jPanel1 = new PanelFondo("/imagenes/cesped1.png");
        jPanel9 = new javax.swing.JPanel();
        jLabel3 = new javax.swing.JLabel();
        jPanel2 = new PanelFondo("/imagenes/carretera1.png");
        jPanel4 = new javax.swing.JPanel();
        jPanel8 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        jComboBox2 = new javax.swing.JComboBox<>();
        jComboBox1 = new javax.swing.JComboBox<>();
        jPanel6 = new javax.swing.JPanel();
        jButton1 = new javax.swing.JButton();
        jPanel7 = new javax.swing.JPanel();
        jButton3 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jPanel3 = new PanelFondo("/imagenes/cesped1.png");
        jPanel10 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Car Racing - Menu");
        setExtendedState(MAXIMIZED_BOTH);
        setPreferredSize(new java.awt.Dimension(0, 0));
        getContentPane().setLayout(new javax.swing.BoxLayout(getContentPane(), javax.swing.BoxLayout.LINE_AXIS));

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));
        jPanel1.setLayout(new java.awt.GridBagLayout());

        jPanel9.setBackground(new java.awt.Color(255, 255, 255));
        jPanel9.setToolTipText("");
        jPanel9.setOpaque(false);
        jPanel9.setLayout(new java.awt.GridBagLayout());

        jLabel3.setMaximumSize(new java.awt.Dimension(100, 90));
        jLabel3.setMinimumSize(new java.awt.Dimension(100, 90));
        jLabel3.setPreferredSize(new java.awt.Dimension(100, 90));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(41, 27, 43, 36);
        jPanel9.add(jLabel3, gridBagConstraints);

        jPanel1.add(jPanel9, new java.awt.GridBagConstraints());

        getContentPane().add(jPanel1);

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setMaximumSize(new java.awt.Dimension(600, 32767));
        jPanel2.setPreferredSize(new java.awt.Dimension(600, 487));
        jPanel2.setLayout(new java.awt.GridBagLayout());

        jPanel4.setBackground(new java.awt.Color(255, 255, 255));
        jPanel4.setOpaque(false);
        jPanel4.setPreferredSize(new java.awt.Dimension(307, 326));
        jPanel4.setLayout(new javax.swing.BoxLayout(jPanel4, javax.swing.BoxLayout.Y_AXIS));

        jPanel8.setOpaque(false);
        jPanel8.setPreferredSize(new java.awt.Dimension(224, 120));
        jPanel8.setLayout(new java.awt.BorderLayout());

        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setMaximumSize(new java.awt.Dimension(300, 200));
        jLabel1.setMinimumSize(new java.awt.Dimension(300, 200));
        jLabel1.setPreferredSize(new java.awt.Dimension(300, 200));
        jPanel8.add(jLabel1, java.awt.BorderLayout.CENTER);

        jPanel4.add(jPanel8);

        jPanel5.setLayout(new javax.swing.BoxLayout(jPanel5, javax.swing.BoxLayout.LINE_AXIS));

        jComboBox2.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Vortex X9", "Golden Cruiser", "Yamaha 2290", "Minion", "Green Nitro", "Road Hawk", "Mercedes UMG", "FireBolt" }));
        jComboBox2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox2ActionPerformed(evt);
            }
        });
        jPanel5.add(jComboBox2);

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pc", "Vortex X9", "Golden Cruiser", "Yamaha 2290", "Minion", "Green Nitro", "Road Hawk", "Mercedes UMG", "FireBolt" }));
        jComboBox1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jComboBox1ActionPerformed(evt);
            }
        });
        jPanel5.add(jComboBox1);

        jPanel4.add(jPanel5);

        jPanel6.setOpaque(false);
        jPanel6.setPreferredSize(new java.awt.Dimension(24, 50));
        jPanel6.setLayout(new java.awt.GridBagLayout());

        jButton1.setBackground(new java.awt.Color(1, 138, 216));
        jButton1.setFont(new java.awt.Font("Roboto", 1, 18)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("J U G A R");
        jButton1.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(255, 255, 255), 2, true));
        jButton1.setPreferredSize(new java.awt.Dimension(170, 35));
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel6.add(jButton1, new java.awt.GridBagConstraints());

        jPanel4.add(jPanel6);

        jPanel7.setMinimumSize(new java.awt.Dimension(59, 59));
        jPanel7.setOpaque(false);
        jPanel7.setPreferredSize(new java.awt.Dimension(90, 90));
        jPanel7.setLayout(new java.awt.BorderLayout());

        jButton3.setBackground(new java.awt.Color(164, 236, 92));
        jButton3.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jButton3.setForeground(new java.awt.Color(255, 255, 255));
        jButton3.setText("Desarrolladores");
        jButton3.setPreferredSize(new java.awt.Dimension(128, 35));
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        jPanel7.add(jButton3, java.awt.BorderLayout.PAGE_START);

        jButton2.setBackground(new java.awt.Color(164, 236, 92));
        jButton2.setFont(new java.awt.Font("Roboto", 1, 14)); // NOI18N
        jButton2.setForeground(new java.awt.Color(255, 255, 255));
        jButton2.setText("Diagramas");
        jButton2.setMaximumSize(new java.awt.Dimension(86, 35));
        jButton2.setMinimumSize(new java.awt.Dimension(86, 35));
        jButton2.setPreferredSize(new java.awt.Dimension(86, 35));
        jPanel7.add(jButton2, java.awt.BorderLayout.PAGE_END);

        jPanel4.add(jPanel7);

        jPanel2.add(jPanel4, new java.awt.GridBagConstraints());

        getContentPane().add(jPanel2);

        jPanel3.setBackground(new java.awt.Color(255, 255, 255));
        jPanel3.setLayout(new java.awt.GridBagLayout());

        jPanel10.setBackground(new java.awt.Color(255, 255, 255));
        jPanel10.setMinimumSize(new java.awt.Dimension(163, 174));
        jPanel10.setOpaque(false);
        jPanel10.setLayout(new java.awt.GridBagLayout());

        jLabel2.setMaximumSize(new java.awt.Dimension(100, 90));
        jLabel2.setMinimumSize(new java.awt.Dimension(100, 90));
        jLabel2.setPreferredSize(new java.awt.Dimension(100, 90));
        gridBagConstraints = new java.awt.GridBagConstraints();
        gridBagConstraints.gridx = 0;
        gridBagConstraints.gridy = 0;
        gridBagConstraints.anchor = java.awt.GridBagConstraints.NORTHWEST;
        gridBagConstraints.insets = new java.awt.Insets(30, 35, 54, 28);
        jPanel10.add(jLabel2, gridBagConstraints);

        jPanel3.add(jPanel10, new java.awt.GridBagConstraints());

        getContentPane().add(jPanel3);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jComboBox2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox2ActionPerformed
        int index = jComboBox2.getSelectedIndex();
        switch(index)
        {
            case 0:
                jLabel3.setIcon(diseño.crearImagen("/carros/Vortex X9.png",100 , 90)); 
                break;
            case 1:
                jLabel3.setIcon(diseño.crearImagen("/carros/Golden Cruiser.png",100 , 90)); 
                break;
            case 2:
                jLabel3.setIcon(diseño.crearImagen("/carros/Yamaha 2290.png",100 , 90)); 
                break;
            case 3:
                jLabel3.setIcon(diseño.crearImagen("/carros/Minion.png",100 , 90)); 
                break;
            case 4:
                jLabel3.setIcon(diseño.crearImagen("/carros/Green Nitro.png",100 , 90)); 
                break;
            case 5:
                jLabel3.setIcon(diseño.crearImagen("/carros/Road Hawk.png",100 , 90)); 
                break;
            case 6:
                jLabel3.setIcon(diseño.crearImagen("/carros/Mercedes UMG.png",100 , 90)); 
                break;
            case 7:
                jLabel3.setIcon(diseño.crearImagen("/carros/Firebolt.png",100 , 90)); 
                break;
            default:
                jLabel3.setIcon(diseño.crearImagen("/carros/Vortex X9.png",100 , 90)); 
                break;
        }
    }//GEN-LAST:event_jComboBox2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jComboBox1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jComboBox1ActionPerformed
        int index = jComboBox1.getSelectedIndex();
        switch(index)
        {
            case 0:
                jLabel2.setIcon(diseño.crearImagen("/carros/Pc.png",100 , 90)); 
                break;
            case 1:
                jLabel2.setIcon(diseño.crearImagen("/carros/Vortex X9.png",100 , 90)); 
                break;
            case 2:
                jLabel2.setIcon(diseño.crearImagen("/carros/Golden Cruiser.png",100 , 90)); 
                break;
            case 3:
                jLabel2.setIcon(diseño.crearImagen("/carros/Yamaha 2290.png",100 , 90)); 
                break;
            case 4:
                jLabel2.setIcon(diseño.crearImagen("/carros/Minion.png",100 , 90)); 
                break;
            case 5:
                jLabel2.setIcon(diseño.crearImagen("/carros/Green Nitro.png",100 , 90)); 
                break;
            case 6:
                jLabel2.setIcon(diseño.crearImagen("/carros/Road Hawk.png",100 , 90)); 
                break;
            case 7:
                jLabel2.setIcon(diseño.crearImagen("/carros/Mercedes UMG.png",100 , 90)); 
                break;
            case 8:
                jLabel2.setIcon(diseño.crearImagen("/carros/Firebolt.png",100 , 90)); 
                break;
            default:
                jLabel3.setIcon(diseño.crearImagen("/carros/Vortex X9.png",100 , 90)); 
                break;
        }
    }//GEN-LAST:event_jComboBox1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed

        if((String)jComboBox2.getSelectedItem() == (String)jComboBox1.getSelectedItem())
        {
            JOptionPane.showMessageDialog(this, "No se puede seleccionar el mismo carro","Adevertencia",JOptionPane.WARNING_MESSAGE);
            return;
        }
        Partida p = new Partida((String)jComboBox2.getSelectedItem(),(String)jComboBox1.getSelectedItem());
        p.setVisible(true);
        dispose();
    }//GEN-LAST:event_jButton1ActionPerformed

  
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Menu.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

         java.awt.EventQueue.invokeLater(() -> {
            new Menu().setVisible(true);    
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JComboBox<String> jComboBox2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel10;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JPanel jPanel6;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JPanel jPanel9;
    // End of variables declaration//GEN-END:variables
}
