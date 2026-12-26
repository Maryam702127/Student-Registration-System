package studentsregistration;

import javax.swing.JOptionPane;

public class Fac_OF_ComouterScience extends javax.swing.JFrame {
    
 


   
   public Fac_OF_ComouterScience() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jSlider1 = new javax.swing.JSlider();
        jLabel1 = new javax.swing.JLabel();
        btnProb2 = new javax.swing.JRadioButton();
        btnData = new javax.swing.JRadioButton();
        btnMobApp = new javax.swing.JRadioButton();
        btnNetwork = new javax.swing.JRadioButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        btnSubmit = new javax.swing.JButton();
        jToggleButton1 = new javax.swing.JToggleButton();
        jLabel2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 38)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(24, 201, 201));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Computer Science");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 0, 420, 70));

        btnProb2.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnProb2.setForeground(new java.awt.Color(255, 15, 153));
        btnProb2.setText("Probability II");
        btnProb2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProb2ActionPerformed(evt);
            }
        });
        getContentPane().add(btnProb2, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 430, -1, -1));

        btnData.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnData.setForeground(new java.awt.Color(255, 15, 153));
        btnData.setText("Data Science");
        btnData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDataActionPerformed(evt);
            }
        });
        getContentPane().add(btnData, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 367, -1, -1));

        btnMobApp.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnMobApp.setForeground(new java.awt.Color(255, 15, 153));
        btnMobApp.setText("Mobile Application");
        getContentPane().add(btnMobApp, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 241, -1, -1));

        btnNetwork.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnNetwork.setForeground(new java.awt.Color(255, 15, 153));
        btnNetwork.setText("Network Systems");
        getContentPane().add(btnNetwork, new org.netbeans.lib.awtextra.AbsoluteConstraints(53, 304, -1, -1));

        jLabel3.setFont(new java.awt.Font("Traditional Arabic", 1, 38)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(24, 201, 201));
        jLabel3.setText("Please choose the courses you will register :");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 130, 815, -1));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 28)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(249, 29, 35));
        jLabel4.setText("Note: You must pass probability I before register probability II ");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 500, 970, 50));

        btnSubmit.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnSubmit.setForeground(new java.awt.Color(255, 15, 153));
        btnSubmit.setText("Submit");
        btnSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitActionPerformed(evt);
            }
        });
        getContentPane().add(btnSubmit, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 560, 168, 66));

        jToggleButton1.setBackground(new java.awt.Color(255, 0, 51));
        jToggleButton1.setFont(new java.awt.Font("Tahoma", 3, 36)); // NOI18N
        jToggleButton1.setText("X");
        jToggleButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jToggleButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jToggleButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(960, 0, 60, 50));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentsregistration/WhatsApp Image 2023-05-22 at 17.02.32.jpg"))); // NOI18N
        jLabel2.setText("jLabel2");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1060, 660));

        pack();
    }// </editor-fold>//GEN-END:initComponents
    private void btnProb2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProb2ActionPerformed
     
    }//GEN-LAST:event_btnProb2ActionPerformed
    private void btnSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitActionPerformed
       R1 = new ClassRooms(60);
       R2 = new ClassRooms(60);
       R3 = new ClassRooms(60);
       R4 = new ClassRooms(60);
       
 if(((btnMobApp.isSelected()==true && R1.capacity <=60) || (btnNetwork.isSelected()==true && R2.capacity<=60 )
 || ( btnData.isSelected()==true && R3.capacity <=60 )) || (( btnProb2.isSelected()==true && R4.capacity<=60 )&& prerequist().contains("true")))
   
        JOptionPane.showMessageDialog(null, " Your Registration is done succseefully");
    
    else 
     
     JOptionPane.showMessageDialog(null, " There is a problem in your registration " , "login Error" , JOptionPane.ERROR_MESSAGE);

 
 
 

 
    }//GEN-LAST:event_btnSubmitActionPerformed
    ClassRooms R1 ;
    ClassRooms R2 ;
    ClassRooms R3 ;
    ClassRooms R4 ;
 
    double gpa_Prob1 = 1.5;
    public String prerequist( ){
       if(gpa_Prob1 < 2){
           return "false" ;
       }else{
           return "true";
       }
      
    
    
    }
    private void btnDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDataActionPerformed
    }//GEN-LAST:event_btnDataActionPerformed

    private void jToggleButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jToggleButton1ActionPerformed
       
        this.setVisible(false);
    }//GEN-LAST:event_jToggleButton1ActionPerformed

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
            java.util.logging.Logger.getLogger(Fac_OF_ComouterScience.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Fac_OF_ComouterScience.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Fac_OF_ComouterScience.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Fac_OF_ComouterScience.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Fac_OF_ComouterScience().setVisible(true);
                 
            }
            
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JRadioButton btnData;
    private javax.swing.JRadioButton btnMobApp;
    private javax.swing.JRadioButton btnNetwork;
    private javax.swing.JRadioButton btnProb2;
    private javax.swing.JButton btnSubmit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JSlider jSlider1;
    private javax.swing.JToggleButton jToggleButton1;
    // End of variables declaration//GEN-END:variables
}
