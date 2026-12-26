
package studentsregistration;

import javax.swing.JOptionPane;


public class Fac_Of_Engineering extends javax.swing.JFrame {

   
    public Fac_Of_Engineering() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jToggleButton1 = new javax.swing.JToggleButton();
        btnPhysics2 = new javax.swing.JRadioButton();
        btnProg = new javax.swing.JRadioButton();
        jLabel3 = new javax.swing.JLabel();
        btnSubmit = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        btnMath3 = new javax.swing.JRadioButton();
        btnMechanics = new javax.swing.JRadioButton();
        jToggleButton2 = new javax.swing.JToggleButton();
        jLabel2 = new javax.swing.JLabel();

        jToggleButton1.setBackground(new java.awt.Color(255, 0, 51));
        jToggleButton1.setFont(new java.awt.Font("Tahoma", 3, 36)); // NOI18N
        jToggleButton1.setText("X");
        jToggleButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton1ActionPerformed(evt);
            }
        });

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnPhysics2.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnPhysics2.setForeground(new java.awt.Color(51, 51, 51));
        btnPhysics2.setText("Physics 2");
        btnPhysics2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPhysics2ActionPerformed(evt);
            }
        });
        getContentPane().add(btnPhysics2, new org.netbeans.lib.awtextra.AbsoluteConstraints(200, 280, -1, -1));

        btnProg.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnProg.setForeground(new java.awt.Color(51, 51, 51));
        btnProg.setText("Programming");
        btnProg.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProgActionPerformed(evt);
            }
        });
        getContentPane().add(btnProg, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 350, -1, -1));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(88, 126, 30));
        jLabel3.setText("Please choose the courses you will register :");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, 850, 90));

        btnSubmit.setFont(new java.awt.Font("Tahoma", 1, 32)); // NOI18N
        btnSubmit.setForeground(new java.awt.Color(86, 86, 15));
        btnSubmit.setText("Submit");
        btnSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitActionPerformed(evt);
            }
        });
        getContentPane().add(btnSubmit, new org.netbeans.lib.awtextra.AbsoluteConstraints(810, 530, 186, 61));

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 38)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(45, 178, 178));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Faculty Of Engineering");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 30, 462, 63));

        btnMath3.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnMath3.setForeground(new java.awt.Color(51, 51, 51));
        btnMath3.setText("Math3");
        getContentPane().add(btnMath3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 220, 129, -1));

        btnMechanics.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnMechanics.setForeground(new java.awt.Color(51, 51, 51));
        btnMechanics.setText("Mechanics 2");
        getContentPane().add(btnMechanics, new org.netbeans.lib.awtextra.AbsoluteConstraints(210, 410, 225, -1));

        jToggleButton2.setBackground(new java.awt.Color(255, 0, 51));
        jToggleButton2.setFont(new java.awt.Font("Tahoma", 3, 36)); // NOI18N
        jToggleButton2.setText("X");
        jToggleButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jToggleButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 0, 60, 50));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentsregistration/WhatsApp Image 2023-05-22 at 17.02.32.jpg"))); // NOI18N
        jLabel2.setText("jLabel2");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1030, 630));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitActionPerformed

        if(btnMath3.isSelected()==true && btnPhysics2.isSelected()==true 
            && btnProg.isSelected()==true && btnMechanics.isSelected()==true )
            
        JOptionPane.showMessageDialog(null, " Your Registration is done succseefully");
        else 
            
        JOptionPane.showMessageDialog(null, "You should register all courses " , "login Error" , JOptionPane.ERROR_MESSAGE);    
        
    }//GEN-LAST:event_btnSubmitActionPerformed

    private void btnProgActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProgActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnProgActionPerformed

    private void jToggleButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton1ActionPerformed
        // TODO add your handling code here:
        this.setVisible(false);
    }//GEN-LAST:event_jToggleButton1ActionPerformed

    private void jToggleButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton2ActionPerformed
        // TODO add your handling code here:
        this.setVisible(false);
    }//GEN-LAST:event_jToggleButton2ActionPerformed

    private void btnPhysics2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPhysics2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnPhysics2ActionPerformed

    /**
     * @param args the command line arguments
     */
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
            java.util.logging.Logger.getLogger(Fac_Of_Engineering.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Fac_Of_Engineering.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Fac_Of_Engineering.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Fac_Of_Engineering.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Fac_Of_Engineering().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton btnMath3;
    private javax.swing.JRadioButton btnMechanics;
    private javax.swing.JRadioButton btnPhysics2;
    private javax.swing.JRadioButton btnProg;
    private javax.swing.JButton btnSubmit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JToggleButton jToggleButton1;
    private javax.swing.JToggleButton jToggleButton2;
    // End of variables declaration//GEN-END:variables
}
