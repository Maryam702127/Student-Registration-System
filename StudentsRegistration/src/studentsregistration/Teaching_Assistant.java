package studentsregistration;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import javax.swing.JOptionPane;
import net.glxn.qrgen.QRCode;
import net.glxn.qrgen.image.ImageType;
import static studentsregistration.Instructor.btnName;

public class Teaching_Assistant extends javax.swing.JFrame {
    
    public Teaching_Assistant() {
        initComponents();
    }
   public Teaching_Assistant(String name , int id , int NationalID , long Telephon_No , String Address , String Department){
       this.name = name ;
       this.id = id ;
       this.NationalID = NationalID ;
       this.Telephon_No = Telephon_No ;
       this.Address = Address ;
       this.Department = Department;
   } 

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnNo = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        btnSubmit = new javax.swing.JButton();
        btnName = new javax.swing.JTextField();
        btnID = new javax.swing.JTextField();
        btnNationalID = new javax.swing.JTextField();
        btnDep = new javax.swing.JTextField();
        btnAddress = new javax.swing.JTextField();
        btnHome = new javax.swing.JButton();
        btnQR = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 36)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(12, 74, 167));
        jLabel1.setText("Please Enter The Following Data :");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 20, 675, 49));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(12, 74, 167));
        jLabel2.setText("Name");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 120, 90, 32));

        btnNo.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        btnNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNoActionPerformed(evt);
            }
        });
        getContentPane().add(btnNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 350, 331, 40));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(12, 74, 167));
        jLabel3.setText("ID");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 190, 54, 38));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(12, 74, 167));
        jLabel4.setText("Telephon Number");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 350, -1, -1));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(12, 74, 167));
        jLabel5.setText("National ID");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 270, -1, 47));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(12, 74, 167));
        jLabel6.setText("Department");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 490, -1, 47));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(12, 74, 167));
        jLabel9.setText("Address");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 410, -1, 44));

        btnSubmit.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnSubmit.setForeground(new java.awt.Color(255, 51, 153));
        btnSubmit.setText("Submit");
        btnSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitActionPerformed(evt);
            }
        });
        getContentPane().add(btnSubmit, new org.netbeans.lib.awtextra.AbsoluteConstraints(750, 490, 140, 60));

        btnName.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        btnName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNameActionPerformed(evt);
            }
        });
        getContentPane().add(btnName, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 120, 331, 40));

        btnID.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        btnID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIDActionPerformed(evt);
            }
        });
        getContentPane().add(btnID, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 200, 331, 40));

        btnNationalID.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        btnNationalID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNationalIDActionPerformed(evt);
            }
        });
        getContentPane().add(btnNationalID, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 270, 331, 40));

        btnDep.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        btnDep.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDepActionPerformed(evt);
            }
        });
        getContentPane().add(btnDep, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 500, 331, 40));

        btnAddress.setFont(new java.awt.Font("Tahoma", 1, 15)); // NOI18N
        btnAddress.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddressActionPerformed(evt);
            }
        });
        getContentPane().add(btnAddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(370, 420, 331, 40));

        btnHome.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnHome.setForeground(new java.awt.Color(255, 51, 153));
        btnHome.setText("Home");
        btnHome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHomeActionPerformed(evt);
            }
        });
        getContentPane().add(btnHome, new org.netbeans.lib.awtextra.AbsoluteConstraints(931, 0, 140, 60));

        btnQR.setFont(new java.awt.Font("Tahoma", 1, 25)); // NOI18N
        btnQR.setForeground(new java.awt.Color(255, 51, 153));
        btnQR.setText("CreateQR");
        btnQR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQRActionPerformed(evt);
            }
        });
        getContentPane().add(btnQR, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 570, 160, 60));

        btnSave.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnSave.setForeground(new java.awt.Color(255, 51, 153));
        btnSave.setText("Save");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });
        getContentPane().add(btnSave, new org.netbeans.lib.awtextra.AbsoluteConstraints(930, 490, 130, 60));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentsregistration/Screenshot (108).png"))); // NOI18N
        jLabel8.setText("jLabel8");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, -20, 1070, 690));

        pack();
    }// </editor-fold>//GEN-END:initComponents
long Telephon_No;
    private void btnNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNoActionPerformed
      Telephon_No = Long.parseLong(btnNo.getText());
    }//GEN-LAST:event_btnNoActionPerformed

    private void btnSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitActionPerformed
 name = btnName.getText();
   if(((name.contains("Mayar") || (name.contains("Sara") || (name.contains("Karen"))))) 
    && btnName.getText().length()>0 && btnID.getText().length()>0 && btnNo.getText().length()>0
     && btnNationalID.getText().length()>0 && btnAddress.getText().length()>0 && btnDep.getText().length()>0){
       
         JOptionPane.showMessageDialog(null, " Successfuly , You can see courses now ");
          Courses_Of_Assistent c1 = new Courses_Of_Assistent();
          c1.setVisible(true);
 }else{
       
     JOptionPane.showMessageDialog(null, " There is a problem in your registration ","Login Error " , JOptionPane.ERROR_MESSAGE);

        
 }
           
    }//GEN-LAST:event_btnSubmitActionPerformed
  String name ;
    private void btnNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNameActionPerformed
       name = btnName.getText();
    }//GEN-LAST:event_btnNameActionPerformed
int id ;
    private void btnIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIDActionPerformed
   id =Integer.parseInt(btnID.getText());
    }//GEN-LAST:event_btnIDActionPerformed
int NationalID ;
    private void btnNationalIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNationalIDActionPerformed
NationalID = Integer.parseInt(btnNationalID.getText());
    }//GEN-LAST:event_btnNationalIDActionPerformed
String Department;
    private void btnDepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDepActionPerformed
    Department = btnDep.getText();
    }//GEN-LAST:event_btnDepActionPerformed
String Address;
    private void btnAddressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddressActionPerformed
    Address = btnAddress.getText();
    }//GEN-LAST:event_btnAddressActionPerformed

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeActionPerformed
 
  First f = new First();
  f.setVisible(true);
  
  
  this.setVisible(false);
    }//GEN-LAST:event_btnHomeActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
    
          try{
         PrintWriter w = new PrintWriter(btnName.getText() + ".txt");
         w.println(" Name : " +btnName.getText());
         w.println(" ID : " + btnID.getText());
         w.println(" Natioanl ID : " + btnNationalID.getText());
         w.println(" Telephon Number : " + btnNo.getText());
         w.println(" Address : " + btnAddress.getText());
         w.println(" Department : " + btnDep.getText());
        
         w.close();
        JOptionPane.showMessageDialog(null,"Your Information are saved");
     }
       catch( Exception e){
          JOptionPane.showMessageDialog(null, e);
     }     




    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnQRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQRActionPerformed
         // TODO add your handling code here:
        try { 
                       
                        
            ByteArrayOutputStream out = QRCode.from( " Eng Name : " +btnName.getText()+
         " Eng ID : " + btnID.getText()+
         " His/Her Telephone Number : " + btnNo.getText()+
         " His/Her National ID : " + btnNationalID.getText()+
         " His/Her Address : " + btnAddress.getText()+
         " His/Her Department : " + btnDep.getText()).to(ImageType.PNG).stream();

            String f_name=btnName.getText();
            String Path_name ="C:\\Users\\Waheed\\Documents\\StudentsRegistration\\QR";
            FileOutputStream fout = new FileOutputStream(new File(Path_name +(f_name +".PNG")));
            fout.write(out.toByteArray());
            fout.flush();
         } catch(Exception e) {
             System.out.println(e);
         }
        
      btnName.setText(null);
      btnID.setText(null);
      btnNo.setText(null);
      btnNationalID.setText(null);
      btnAddress.setText(null);
      btnDep.setText(null);       
        
        
    }//GEN-LAST:event_btnQRActionPerformed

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
            java.util.logging.Logger.getLogger(Teaching_Assistant.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Teaching_Assistant.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Teaching_Assistant.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Teaching_Assistant.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Teaching_Assistant().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField btnAddress;
    private javax.swing.JTextField btnDep;
    private javax.swing.JButton btnHome;
    private javax.swing.JTextField btnID;
    private javax.swing.JTextField btnName;
    private javax.swing.JTextField btnNationalID;
    private javax.swing.JTextField btnNo;
    private javax.swing.JButton btnQR;
    private javax.swing.JButton btnSave;
    private javax.swing.JButton btnSubmit;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    // End of variables declaration//GEN-END:variables
}
