package studentsregistration;

public class CheckGrade extends javax.swing.JFrame {

    
    public CheckGrade() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        Grade1 = new javax.swing.JButton();
        Grade2 = new javax.swing.JButton();
        jLabel3 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();

        jButton1.setText("jButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        Grade1.setBackground(new java.awt.Color(101, 63, 2));
        Grade1.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        Grade1.setForeground(new java.awt.Color(255, 255, 255));
        Grade1.setText("Grade 1");
        Grade1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Grade1ActionPerformed(evt);
            }
        });
        getContentPane().add(Grade1, new org.netbeans.lib.awtextra.AbsoluteConstraints(51, 170, 170, 50));

        Grade2.setBackground(new java.awt.Color(101, 63, 2));
        Grade2.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        Grade2.setForeground(new java.awt.Color(255, 255, 255));
        Grade2.setText("Grade 2");
        Grade2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Grade2ActionPerformed(evt);
            }
        });
        getContentPane().add(Grade2, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 170, 160, 50));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 35)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(101, 63, 2));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel3.setText("Choose your Grade :");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 10, 370, 40));

        jLabel2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentsregistration/WhatsApp Image 2023-05-22 at 02.18.28.jpg"))); // NOI18N
        jLabel2.setText("jLabel2");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 580, 370));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void Grade1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Grade1ActionPerformed
       Students_Grade_1 G = new Students_Grade_1();
       G.setVisible(true);
       
       this.setVisible(false);  // To colse the current frame. 
    }//GEN-LAST:event_Grade1ActionPerformed

    private void Grade2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Grade2ActionPerformed
     Students_Grade_2 G2 = new Students_Grade_2();
     G2.setVisible(true);
     
     this.setVisible(false);
    }//GEN-LAST:event_Grade2ActionPerformed

    public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CheckGrade().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Grade1;
    public javax.swing.JButton Grade2;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    // End of variables declaration//GEN-END:variables
}
