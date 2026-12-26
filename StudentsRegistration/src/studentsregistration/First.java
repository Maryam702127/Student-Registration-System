package studentsregistration;

public class First extends javax.swing.JFrame {

    
    public First() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnStu = new javax.swing.JButton();
        btnProf = new javax.swing.JButton();
        btnAssist = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(12, 74, 167));
        jLabel1.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel1.setText("Are you Student,Teaching or Assistant Instructor ?");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 140, -1, -1));

        btnStu.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnStu.setForeground(new java.awt.Color(106, 106, 240));
        btnStu.setText("Student ");
        btnStu.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnStuActionPerformed(evt);
            }
        });
        getContentPane().add(btnStu, new org.netbeans.lib.awtextra.AbsoluteConstraints(590, 250, 230, 60));

        btnProf.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnProf.setForeground(new java.awt.Color(106, 106, 240));
        btnProf.setText("Instructor");
        btnProf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProfActionPerformed(evt);
            }
        });
        getContentPane().add(btnProf, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 260, 240, 60));

        btnAssist.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnAssist.setForeground(new java.awt.Color(106, 106, 240));
        btnAssist.setText("Teaching Assistant ");
        btnAssist.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAssistActionPerformed(evt);
            }
        });
        getContentPane().add(btnAssist, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 380, 370, 60));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 38)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 51, 153));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel2.setText("Students Registration");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 10, 490, 70));

        jLabel3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentsregistration/WhatsApp Image 2023-05-22 at 02.18.29.jpg"))); // NOI18N
        jLabel3.setText("jLabel3");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(6, 0, 1030, 600));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnProfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProfActionPerformed
    Instructor ins = new Instructor ();
    ins.setVisible(true);
    
    this.setVisible(false); 
    }//GEN-LAST:event_btnProfActionPerformed

    private void btnAssistActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAssistActionPerformed
        Teaching_Assistant Assis = new Teaching_Assistant();
        Assis.setVisible(true);
        
         this.setVisible(false);
    }//GEN-LAST:event_btnAssistActionPerformed

    private void btnStuActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnStuActionPerformed
      CheckGrade check = new CheckGrade();
      check.setVisible(true);
      
      this.setVisible(false);
    }//GEN-LAST:event_btnStuActionPerformed

    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new First().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAssist;
    private javax.swing.JButton btnProf;
    private javax.swing.JButton btnStu;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    // End of variables declaration//GEN-END:variables
}
