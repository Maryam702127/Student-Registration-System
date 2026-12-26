package studentsregistration;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import net.glxn.qrgen.QRCode;
import net.glxn.qrgen.image.ImageType;
import static studentsregistration.Instructor.btnName;

//import static studentsregistration.Students_Grade_2.btnName;

public class Students_Grade_1 extends javax.swing.JFrame {
    
    public Students_Grade_1() {
        initComponents();
    }

    public Students_Grade_1(JTextField btnDOB, JComboBox<String> btnFaculity, JTextField btnName, JTextField btnNationalID, JTextField btnSemester, JTextField btnTeleNo) {
        this.btnDOB = btnDOB;
        this.btnFaculty = btnFaculity;
        this.btnName = btnName;
        this.btnNationalID = btnNationalID;
        this.btnSemester = btnSemester;
        this.btnTeleNo = btnTeleNo;
    }
     public Students_Grade_1(String n , int ID , int Tele , String DOB , int semes , String address){
        name = n ;
        NationalID = ID ;
        Telephon_No= Tele ;
        this.DOB  = DOB;
        semesterEnrolled = semes;
        Address = address ;
    }
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnName = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        btnNationalID = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        btnTeleNo = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        btnDOB = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        btnSemester = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        btnFaculty = new javax.swing.JComboBox<>();
        btnSave = new javax.swing.JButton();
        jLabel8 = new javax.swing.JLabel();
        btnAddress = new javax.swing.JTextField();
        btnSubmit1 = new javax.swing.JButton();
        btnQR = new javax.swing.JButton();
        btnHome = new javax.swing.JToggleButton();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 38)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(250, 112, 112));
        jLabel1.setText("Please Enter The Following Data :");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(15, 16, 677, 73));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 35)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("Name");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 140, 160, 34));

        btnName.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNameActionPerformed(evt);
            }
        });
        getContentPane().add(btnName, new org.netbeans.lib.awtextra.AbsoluteConstraints(401, 139, 316, 39));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3.setText("National ID");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 200, 269, 34));

        btnNationalID.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnNationalID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNationalIDActionPerformed(evt);
            }
        });
        getContentPane().add(btnNationalID, new org.netbeans.lib.awtextra.AbsoluteConstraints(401, 196, 316, 39));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(255, 255, 255));
        jLabel4.setText("Teleohon Number");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 250, -1, 34));

        btnTeleNo.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnTeleNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTeleNoActionPerformed(evt);
            }
        });
        getContentPane().add(btnTeleNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(401, 255, 316, 39));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(255, 255, 255));
        jLabel5.setText("D.O.B");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 300, 89, 34));

        btnDOB.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnDOB.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDOBActionPerformed(evt);
            }
        });
        getContentPane().add(btnDOB, new org.netbeans.lib.awtextra.AbsoluteConstraints(401, 305, 316, 39));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("Semester Enrolled");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 410, -1, 34));

        btnSemester.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnSemester.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSemesterActionPerformed(evt);
            }
        });
        getContentPane().add(btnSemester, new org.netbeans.lib.awtextra.AbsoluteConstraints(401, 412, 316, 39));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(255, 255, 255));
        jLabel7.setText("Faculty");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 470, 181, 34));

        btnFaculty.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnFaculty.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Computer Science", "Engineering", "Medicine", "Pharmacy" }));
        btnFaculty.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFacultyActionPerformed(evt);
            }
        });
        getContentPane().add(btnFaculty, new org.netbeans.lib.awtextra.AbsoluteConstraints(401, 469, 316, 43));

        btnSave.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnSave.setForeground(new java.awt.Color(109, 109, 247));
        btnSave.setText("Save");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });
        getContentPane().add(btnSave, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 540, 139, 59));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8.setText("Address");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 350, 170, 34));

        btnAddress.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnAddress.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddressActionPerformed(evt);
            }
        });
        getContentPane().add(btnAddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(401, 355, 316, 39));

        btnSubmit1.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnSubmit1.setForeground(new java.awt.Color(109, 109, 247));
        btnSubmit1.setText("Submit");
        btnSubmit1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmit1ActionPerformed(evt);
            }
        });
        getContentPane().add(btnSubmit1, new org.netbeans.lib.awtextra.AbsoluteConstraints(660, 540, -1, 59));

        btnQR.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnQR.setForeground(new java.awt.Color(109, 109, 247));
        btnQR.setText("CreateQR");
        btnQR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQRActionPerformed(evt);
            }
        });
        getContentPane().add(btnQR, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 630, 193, 49));

        btnHome.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnHome.setForeground(new java.awt.Color(109, 109, 247));
        btnHome.setText("Home");
        btnHome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHomeActionPerformed(evt);
            }
        });
        getContentPane().add(btnHome, new org.netbeans.lib.awtextra.AbsoluteConstraints(840, 0, 140, 60));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentsregistration/Screenshot (109).png"))); // NOI18N
        jLabel10.setText("jLabel10");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 970, 710));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnFacultyActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFacultyActionPerformed
     
    }//GEN-LAST:event_btnFacultyActionPerformed
 String name;
    private void btnNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNameActionPerformed
    name = btnName.getText();
    }//GEN-LAST:event_btnNameActionPerformed
int NationalID ;
    private void btnNationalIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNationalIDActionPerformed
NationalID = Integer.parseInt(btnNationalID.getText());
// To convert from String to Integer.
    }//GEN-LAST:event_btnNationalIDActionPerformed
int Telephon_No;
    private void btnTeleNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTeleNoActionPerformed
     Telephon_No = Integer.parseInt(btnTeleNo.getText());
    }//GEN-LAST:event_btnTeleNoActionPerformed
String DOB;
    private void btnDOBActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDOBActionPerformed
     DOB = btnDOB.getText();
    }//GEN-LAST:event_btnDOBActionPerformed
 int semesterEnrolled;
    private void btnSemesterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSemesterActionPerformed
      semesterEnrolled = Integer.parseInt(btnSemester.getText());
    }//GEN-LAST:event_btnSemesterActionPerformed
String Address ;
    private void btnAddressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddressActionPerformed
    Address = btnAddress.getText();
    
    }//GEN-LAST:event_btnAddressActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed
     try{
         PrintWriter w = new PrintWriter(btnName.getText() + ".txt");
         w.println(" Student Name  : " +btnName.getText());
         w.println(" Student NationalID : " + btnNationalID.getText());
         w.println(" Student Telephone Number : " + btnTeleNo.getText());
         w.println("Student Date Of Birth: " + btnNationalID.getText());
         w.println(" Student  Address : " + btnAddress.getText());
         w.println(" Student Semester Enroled : " + btnDOB.getText());
         w.println(" Student Faculty : " + btnFaculty.getSelectedItem());
         w.close();
        JOptionPane.showMessageDialog(null,"Your Information are saved");
     }
       catch( Exception e){
          JOptionPane.showMessageDialog(null, e);
     }     
         
    
    }//GEN-LAST:event_btnSaveActionPerformed

    private void btnSubmit1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmit1ActionPerformed
   
      String s1 =(String) btnFaculty.getSelectedItem();  
      // As comboBox can read object only so that we need to convert it into String
        

 if( btnName.getText().length()>0  && btnNationalID.getText().length()>0 
    && btnTeleNo.getText().length()>0 && btnDOB.getText().length()>0 
    && btnAddress.getText().length()>0 && btnSemester.getText().length()>0){
     
    JOptionPane.showMessageDialog(null, "Successful , You can see courses now" , "login" , JOptionPane.INFORMATION_MESSAGE);

  
      if(s1.contains("Computer Science")){
      Fac2_ComputerScience F1 = new Fac2_ComputerScience();
     F1.setVisible(true);
    }
 
      if(s1.contains("Pharmacy")){
     Fac2_pharmacy F1 = new Fac2_pharmacy();
     F1.setVisible(true);
    }
     if(s1.contains("Medicine")){
      Fac2_Medicine F1 = new Fac2_Medicine();
     F1.setVisible(true);
    }
     if(s1.contains("Engineering")){
     Fac2_Engineering F1 = new Fac2_Engineering ();
     F1.setVisible(true);
    }

 } else {
    JOptionPane.showMessageDialog(null, " Enter all data ","Error",JOptionPane.ERROR_MESSAGE);
 }
 

     }//GEN-LAST:event_btnSubmit1ActionPerformed

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeActionPerformed
        First F =new First();
        F.setVisible(true);
        
        this.setVisible(false);  // To close the current frame.
    }//GEN-LAST:event_btnHomeActionPerformed

    private void btnQRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQRActionPerformed
        // TODO add your handling code here:
        try { 
                       
         ByteArrayOutputStream out = QRCode.from( " Instructor Name : " +btnName.getText()+
         "Date of birth :"+btnDOB.getText()+
         " His/Her Telephone Number : " + btnTeleNo.getText()+
         "His/Her National ID : " + btnNationalID.getText()+
         " His/Her Address : " + btnAddress.getText()+
        "Semester :"+btnSemester.getText()+
         "Faculty"+btnFaculty.getSelectedItem()
         ).to(ImageType.PNG).stream();

            String f_name=btnName.getText();
            String Path_name ="C:\\Users\\Waheed\\Documents\\StudentsRegistration\\QR";
            FileOutputStream fout = new FileOutputStream(new File(Path_name +(f_name +".PNG")));
            fout.write(out.toByteArray());
            fout.flush();
         } catch(Exception e) {
             System.out.println(e);
         }
        
     btnName.setText(null);
     btnNationalID.setText(null);
     btnAddress.setText(null);
     btnDOB.setText(null);
     btnTeleNo.setText(null);
     btnSemester.setText(null);       
        
        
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
            java.util.logging.Logger.getLogger(Students_Grade_1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Students_Grade_1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Students_Grade_1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Students_Grade_1.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Students_Grade_1().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField btnAddress;
    private javax.swing.JTextField btnDOB;
    private javax.swing.JComboBox<String> btnFaculty;
    private javax.swing.JToggleButton btnHome;
    public javax.swing.JTextField btnName;
    private javax.swing.JTextField btnNationalID;
    private javax.swing.JButton btnQR;
    private javax.swing.JButton btnSave;
    private javax.swing.JTextField btnSemester;
    private javax.swing.JButton btnSubmit1;
    private javax.swing.JTextField btnTeleNo;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    // End of variables declaration//GEN-END:variables
}
