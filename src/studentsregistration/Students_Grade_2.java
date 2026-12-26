package studentsregistration;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import net.glxn.qrgen.QRCode;
import net.glxn.qrgen.image.ImageType;
import static studentsregistration.Instructor.btnName;

public class Students_Grade_2 extends javax.swing.JFrame {

   
    public Students_Grade_2() {
        initComponents();
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        buttonGroup1 = new javax.swing.ButtonGroup();
        jMenuItem1 = new javax.swing.JMenuItem();
        jCheckBoxMenuItem1 = new javax.swing.JCheckBoxMenuItem();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        btnName = new javax.swing.JTextField();
        jLabel3 = new javax.swing.JLabel();
        btnID = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        btnSemester = new javax.swing.JTextField();
        jLabel5 = new javax.swing.JLabel();
        btnGPA = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        btnDep = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        btnFac = new javax.swing.JComboBox<>();
        btnTable = new javax.swing.JButton();
        btnSubmit1 = new javax.swing.JButton();
        btnQR = new javax.swing.JButton();
        btnSave = new javax.swing.JButton();
        jLabel9 = new javax.swing.JLabel();
        btnCGPA = new javax.swing.JTextField();
        btnShow = new javax.swing.JRadioButton();
        btnCourse = new javax.swing.JButton();
        btnHome = new javax.swing.JToggleButton();
        jLabel8 = new javax.swing.JLabel();

        jMenuItem1.setText("jMenuItem1");

        jCheckBoxMenuItem1.setSelected(true);
        jCheckBoxMenuItem1.setText("jCheckBoxMenuItem1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Times New Roman", 3, 38)); // NOI18N
        jLabel1.setText("Please Enter The Following Data:");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 120, 675, 52));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(12, 74, 167));
        jLabel2.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel2.setText("Name");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 230, 160, 30));

        btnName.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNameActionPerformed(evt);
            }
        });
        getContentPane().add(btnName, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 220, 313, 37));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(12, 74, 167));
        jLabel3.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel3.setText("ID");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 290, 160, 30));

        btnID.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIDActionPerformed(evt);
            }
        });
        getContentPane().add(btnID, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 290, 313, 37));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(12, 74, 167));
        jLabel4.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel4.setText("Semester Enrolled");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 410, 286, 30));

        btnSemester.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnSemester.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSemesterActionPerformed(evt);
            }
        });
        getContentPane().add(btnSemester, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 410, 313, 37));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(12, 74, 167));
        jLabel5.setHorizontalAlignment(javax.swing.SwingConstants.LEFT);
        jLabel5.setText("GPA");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 350, 160, 30));

        btnGPA.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        getContentPane().add(btnGPA, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 350, 313, 37));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(12, 74, 167));
        jLabel6.setText("Department");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 470, 193, 30));

        btnDep.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnDep.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDepActionPerformed(evt);
            }
        });
        getContentPane().add(btnDep, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 470, 313, 37));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(12, 74, 167));
        jLabel7.setText("Faculty");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 530, 160, 30));

        btnFac.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnFac.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Computer Science", "Engineering", "Medicine", "Pharmacy" }));
        btnFac.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFacActionPerformed(evt);
            }
        });
        getContentPane().add(btnFac, new org.netbeans.lib.awtextra.AbsoluteConstraints(390, 530, 316, 40));

        btnTable.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnTable.setForeground(new java.awt.Color(255, 51, 153));
        btnTable.setText("Table of available faculities with its details");
        btnTable.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTableActionPerformed(evt);
            }
        });
        getContentPane().add(btnTable, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 470, 60));

        btnSubmit1.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnSubmit1.setForeground(new java.awt.Color(255, 51, 153));
        btnSubmit1.setText("Submit");
        btnSubmit1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmit1ActionPerformed(evt);
            }
        });
        getContentPane().add(btnSubmit1, new org.netbeans.lib.awtextra.AbsoluteConstraints(860, 630, 150, 60));

        btnQR.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnQR.setForeground(new java.awt.Color(255, 51, 153));
        btnQR.setText("CreateQR");
        btnQR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnQRActionPerformed(evt);
            }
        });
        getContentPane().add(btnQR, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 630, 190, 60));

        btnSave.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnSave.setForeground(new java.awt.Color(255, 51, 153));
        btnSave.setText("Save");
        btnSave.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSaveActionPerformed(evt);
            }
        });
        getContentPane().add(btnSave, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 630, 140, 60));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(12, 74, 167));
        jLabel9.setText("Show My CGPA :");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 100, 190, 30));

        btnCGPA.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnCGPA.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCGPAActionPerformed(evt);
            }
        });
        getContentPane().add(btnCGPA, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 100, 190, 30));

        btnShow.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnShow.setForeground(new java.awt.Color(12, 74, 167));
        btnShow.setText("You Want ?");
        btnShow.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnShowActionPerformed(evt);
            }
        });
        getContentPane().add(btnShow, new org.netbeans.lib.awtextra.AbsoluteConstraints(920, 150, -1, -1));

        btnCourse.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnCourse.setForeground(new java.awt.Color(255, 51, 153));
        btnCourse.setText("Courses");
        btnCourse.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCourseActionPerformed(evt);
            }
        });
        getContentPane().add(btnCourse, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 630, 160, 60));

        btnHome.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnHome.setForeground(new java.awt.Color(255, 51, 153));
        btnHome.setText("Home");
        btnHome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHomeActionPerformed(evt);
            }
        });
        getContentPane().add(btnHome, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 0, 130, 60));

        jLabel8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentsregistration/Screenshot (111).png"))); // NOI18N
        jLabel8.setText("jLabel8");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1080, 690));

        pack();
    }// </editor-fold>//GEN-END:initComponents
 String name ;
    private void btnNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNameActionPerformed
  name = btnName.getText();
    }//GEN-LAST:event_btnNameActionPerformed
  String ID ;
    private void btnIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIDActionPerformed
   ID = btnID.getText();
    }//GEN-LAST:event_btnIDActionPerformed

    private void btnTableActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTableActionPerformed
 
  Table_Of_Faculitites T1 = new Table_Of_Faculitites();
  T1.setVisible(true);
  
    }//GEN-LAST:event_btnTableActionPerformed

    private void btnSubmit1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmit1ActionPerformed
     name = btnName.getText();
     ID = btnID.getText();
     String s1 =(String) btnFac.getSelectedItem();
        
if(btnName.getText().length()>0  && btnID.getText().length()>0 
    && btnGPA.getText().length()>0 && btnSemester.getText().length()>0 
    && btnDep.getText().length()>0 && btnSemester.getText().length()>0){
     if(((name.contains("Maryam") && (ID.contains("2205020"))) || ((name.contains("Aseel"))&&(ID.contains("2205021"))) || (name.contains("Karen"))&&(ID.contains("22052022"))
         ||(name.contains("Aya") && ID.contains("22023")) || (name.contains("Mohamed") && ID.contains("2205024")))){

        JOptionPane.showMessageDialog(null, "Successful , You can see courses now" , "login" , JOptionPane.INFORMATION_MESSAGE);
  
     }else{
         JOptionPane.showMessageDialog(null, "You Are not in grade2 " , "login Error" , JOptionPane.ERROR_MESSAGE);
    }    
 }else
    JOptionPane.showMessageDialog(null, " Enter all data " , "login Error" , JOptionPane.ERROR_MESSAGE); 
    }//GEN-LAST:event_btnSubmit1ActionPerformed

    private void btnFacActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFacActionPerformed

    }//GEN-LAST:event_btnFacActionPerformed

    private void btnSemesterActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSemesterActionPerformed


    }//GEN-LAST:event_btnSemesterActionPerformed

    private void btnDepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDepActionPerformed
    }//GEN-LAST:event_btnDepActionPerformed

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeActionPerformed
        First f = new First ();
        f.setVisible(true);
        
        this.setVisible(false);
    }//GEN-LAST:event_btnHomeActionPerformed

    private void btnCourseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCourseActionPerformed
        name = btnName.getText();
        ID = btnID.getText();
        
        
      String s1 =(String) btnFac.getSelectedItem();
        
if(btnName.getText().length()>0  && btnID.getText().length()>0 
    && btnGPA.getText().length()>0 && btnSemester.getText().length()>0 
    && btnDep.getText().length()>0 && btnSemester.getText().length()>0){
     if((name.contains("Maryam") && (ID.contains("2205020"))) || (name.contains("Aseel")&&ID.contains("2205021")) || (name.contains("Karen") && (ID.contains("2205022")))
         ||(name.contains("Aya") && (ID.contains("2205023"))) || (name.contains("Mohammed") && ID.contains("2205024"))){

   
        if(s1.contains("Computer Science")){
          Fac_OF_ComouterScience F1 = new Fac_OF_ComouterScience();
          F1.setVisible(true);
         }
 
        if(s1.contains("Pharmacy")){
          Fac_Of_Pharmacy F1 = new Fac_Of_Pharmacy();
          F1.setVisible(true);
        }
        if(s1.contains("Medicine")){
          Fac_Of_Medicine F1 = new Fac_Of_Medicine();
          F1.setVisible(true);
        }
 
        if(s1.contains("Engineering")){
          Fac_Of_Engineering F1 = new Fac_Of_Engineering();
          F1.setVisible(true);
        }    
     
 }else{
         JOptionPane.showMessageDialog(null, "You Are not in grade2 " , "login Error" , JOptionPane.ERROR_MESSAGE);
    }
     
}else
    JOptionPane.showMessageDialog(null, " Enter all data " , "login Error" , JOptionPane.ERROR_MESSAGE);
          
   
    }//GEN-LAST:event_btnCourseActionPerformed

    private void btnSaveActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaveActionPerformed

      try {
         PrintWriter w = new PrintWriter(btnName.getText() + ".txt");
         w.println("Student Name : " +btnName.getText());
         w.println("Student ID : " + btnID.getText());
         w.println(" Student GPA : " + btnGPA.getText());
         w.println(" Student Semester Enrolled : " + btnSemester.getText());
         w.println(" Student Department : " + btnDep.getText());
         w.println(" Student Faculty : " + btnFac.getSelectedItem());
        
         w.close();
        JOptionPane.showMessageDialog(null,"Your Information are saved");
     }
       catch( Exception e){
          JOptionPane.showMessageDialog(null, e);
     }     

    }//GEN-LAST:event_btnSaveActionPerformed
  
 public double Res ;
    private void btnShowActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnShowActionPerformed

   if(btnName.getText().contains("Maryam")){
       double GPA_Course_Prob1 = 3.5 ;
       double GPA_Course_Prog1 = 3 ;
       double GPA_Course_Algebra = 3.4 ;
       
       double CGPA = ((GPA_Course_Prob1*5) + (GPA_Course_Prog1 * 3 ) + (GPA_Course_Algebra * 2 ));
       Res = (CGPA/10);
     }
   else if( btnName.getText().contains("Mohamed")){
       double GPA_Course_Prog1 = 4 ;
       double GPA_Course_Electronics = 4;
       
       double CGPA = ((GPA_Course_Prog1 * 5 ) + (GPA_Course_Electronics * 3));
       Res = (CGPA / 8 );
   }
   else if ( btnName.getText().contains("Karen")){
       double GPA_Course_Anatomy = 2.5 ;
       double GPA_Cousre_CinicalPharmacy = 3 ;
       double GPA_Course_HumanAnatomy = 2.5 ;
       double GPA_Course_PharmacyHistory = 3 ;
       
       double CGPA = ((GPA_Course_Anatomy * 5 ) + (GPA_Cousre_CinicalPharmacy * 3 ) + (GPA_Course_HumanAnatomy * 3 )
               + (GPA_Course_PharmacyHistory * 2) );
       Res = (CGPA / 13  );
       
   }
   else if ( btnName.getText().contains("Aseel")){
       double GPA_Course_Histology = 1.5 ;
       double GPA_Course_Physiology = 3 ;
       double GPA_Course_HumanAnatomy = 2.5 ;
       double GPA_Course_BioChemistry = 3.5 ;
       double GPA_Course_Embrylogy = 3 ;
       
       double CGPA = ((GPA_Course_Histology * 2 ) + ( GPA_Course_Physiology * 3 ) + (GPA_Course_HumanAnatomy * 3 )
           +(GPA_Course_BioChemistry * 4 ) + (GPA_Course_Embrylogy * 4) );
       
       Res =  (CGPA / 16 );
   }
   else if ( btnName.getText().contains("Aya")){
       double GPA_Course_Math1 = 4 ;
       double GPA_Course_Mechanics = 3 ;
       double GPA_Coures_Chemisty = 3.5 ;
       
       double CGPA = ((GPA_Course_Math1 * 4 ) + (GPA_Course_Mechanics * 3) + (GPA_Coures_Chemisty *3 ));
       
       Res = (CGPA / 10 );
   }
   else 
       Res = 0 ;
   
   if ( btnShow.isSelected() == true ){
       btnCGPA.setText(String.valueOf(Res)); // Convert the double value of result to String to be shown in the text feild.
   }

    }//GEN-LAST:event_btnShowActionPerformed

    private void btnCGPAActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCGPAActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCGPAActionPerformed

    private void btnQRActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnQRActionPerformed
        // TODO add your handling code here:
        try { 
                       
         ByteArrayOutputStream out = QRCode.from( " Name : " +btnName.getText()+
         "  ID : " + btnID.getText()+
         "  GPA : " + btnGPA.getText()+
         " Semester  : " + btnSemester.getText()+
         " Faculty : " + btnFac.getSelectedItem()+
         "His/Her Department : " + btnDep.getText()).to(ImageType.PNG).stream();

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
      btnGPA.setText(null);
      btnSemester.setText(null);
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
            java.util.logging.Logger.getLogger(Students_Grade_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Students_Grade_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Students_Grade_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Students_Grade_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public   void run() {
                new Students_Grade_2().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTextField btnCGPA;
    private javax.swing.JButton btnCourse;
    private javax.swing.JTextField btnDep;
    private javax.swing.JComboBox<String> btnFac;
    private javax.swing.JTextField btnGPA;
    private javax.swing.JToggleButton btnHome;
    private javax.swing.JTextField btnID;
    private javax.swing.JTextField btnName;
    private javax.swing.JButton btnQR;
    private javax.swing.JButton btnSave;
    private javax.swing.JTextField btnSemester;
    private javax.swing.JRadioButton btnShow;
    private javax.swing.JButton btnSubmit1;
    private javax.swing.JButton btnTable;
    private javax.swing.ButtonGroup buttonGroup1;
    private javax.swing.JCheckBoxMenuItem jCheckBoxMenuItem1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JMenuItem jMenuItem1;
    // End of variables declaration//GEN-END:variables
}
