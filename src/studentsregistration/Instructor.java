package studentsregistration;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.PrintWriter;
import javax.swing.JOptionPane;
import net.glxn.qrgen.QRCode;
import net.glxn.qrgen.image.ImageType;



public class Instructor extends javax.swing.JFrame {
   public Instructor() {
        initComponents();
    }
    public Instructor(String name , int id , int NationalID , String rank ,String Department , long Telephon_No , String Address , int FaculityID ){
  this.name = name ;
  
  this.NationalID = NationalID ;
  this.rank = rank ;
  this.Department = Department ;
  this.Telephon_No = Telephon_No;
  this.Address = Address ;
  this.FaculityID = FaculityID ;
}

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        btnID = new javax.swing.JTextField();
        btnName = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        btnNationalID = new javax.swing.JTextField();
        btnNo = new javax.swing.JTextField();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        btnRank = new javax.swing.JTextField();
        btnAddress = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        btnDep = new javax.swing.JTextField();
        btnFacID = new javax.swing.JTextField();
        btnSubmit = new javax.swing.JButton();
        btnHome = new javax.swing.JButton();
        btnSave1 = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Tahoma", 1, 38)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(12, 74, 167));
        jLabel1.setText("Please enter your the following data : ");
        getContentPane().add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 790, 55));

        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(12, 74, 167));
        jLabel2.setText("ID");
        getContentPane().add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 159, 86, 32));

        jLabel3.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel3.setForeground(new java.awt.Color(12, 74, 167));
        jLabel3.setText("Name");
        getContentPane().add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 80, 112, 51));

        btnID.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnIDActionPerformed(evt);
            }
        });
        getContentPane().add(btnID, new org.netbeans.lib.awtextra.AbsoluteConstraints(267, 152, 359, 37));

        btnName.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnName.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNameActionPerformed(evt);
            }
        });
        getContentPane().add(btnName, new org.netbeans.lib.awtextra.AbsoluteConstraints(267, 99, 359, 35));

        jLabel4.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel4.setForeground(new java.awt.Color(12, 74, 167));
        jLabel4.setText("National ID ");
        getContentPane().add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 269, 159, 32));

        jLabel5.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel5.setForeground(new java.awt.Color(12, 74, 167));
        jLabel5.setText("Telephon Number");
        getContentPane().add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 209, 233, 32));

        btnNationalID.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnNationalID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNationalIDActionPerformed(evt);
            }
        });
        getContentPane().add(btnNationalID, new org.netbeans.lib.awtextra.AbsoluteConstraints(267, 272, 359, 34));

        btnNo.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnNo.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnNoActionPerformed(evt);
            }
        });
        getContentPane().add(btnNo, new org.netbeans.lib.awtextra.AbsoluteConstraints(266, 211, 359, 37));

        jLabel6.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(12, 74, 167));
        jLabel6.setText("Rank");
        getContentPane().add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 391, 86, 32));

        jLabel7.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel7.setForeground(new java.awt.Color(12, 74, 167));
        jLabel7.setText("Address");
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 331, 127, 32));

        btnRank.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnRank.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRankActionPerformed(evt);
            }
        });
        getContentPane().add(btnRank, new org.netbeans.lib.awtextra.AbsoluteConstraints(267, 390, 359, 42));

        btnAddress.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnAddress.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddressActionPerformed(evt);
            }
        });
        getContentPane().add(btnAddress, new org.netbeans.lib.awtextra.AbsoluteConstraints(267, 332, 359, 40));

        jLabel8.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(12, 74, 167));
        jLabel8.setText("Department");
        getContentPane().add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 501, 159, 32));

        jLabel9.setFont(new java.awt.Font("Tahoma", 1, 24)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(12, 74, 167));
        jLabel9.setText("Faculity id");
        getContentPane().add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(27, 449, 159, 32));

        btnDep.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnDep.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnDepActionPerformed(evt);
            }
        });
        getContentPane().add(btnDep, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 500, 359, 40));

        btnFacID.setFont(new java.awt.Font("Tahoma", 1, 20)); // NOI18N
        btnFacID.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnFacIDActionPerformed(evt);
            }
        });
        getContentPane().add(btnFacID, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 450, 360, 40));

        btnSubmit.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnSubmit.setForeground(new java.awt.Color(255, 51, 153));
        btnSubmit.setText("Submit");
        btnSubmit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSubmitActionPerformed(evt);
            }
        });
        getContentPane().add(btnSubmit, new org.netbeans.lib.awtextra.AbsoluteConstraints(700, 430, 160, 52));

        btnHome.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnHome.setForeground(new java.awt.Color(255, 51, 153));
        btnHome.setText("Home");
        btnHome.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHomeActionPerformed(evt);
            }
        });
        getContentPane().add(btnHome, new org.netbeans.lib.awtextra.AbsoluteConstraints(940, 0, 130, 52));

        btnSave1.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        btnSave1.setForeground(new java.awt.Color(255, 51, 153));
        btnSave1.setText("Save");
        btnSave1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSave1ActionPerformed(evt);
            }
        });
        getContentPane().add(btnSave1, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 430, 160, 52));

        jButton1.setFont(new java.awt.Font("Tahoma", 1, 30)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 51, 153));
        jButton1.setText("CreateQR");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(753, 520, 210, 60));

        jLabel10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/studentsregistration/WhatsApp Image 2023-05-22 at 02.21.57.jpg"))); // NOI18N
        jLabel10.setText("jLabel10");
        getContentPane().add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 1070, 610));

        pack();
    }// </editor-fold>//GEN-END:initComponents
String id ;
    private void btnIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIDActionPerformed
   id = btnID.getText();
    }//GEN-LAST:event_btnIDActionPerformed
int NationalID;
    private void btnNationalIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNationalIDActionPerformed
      NationalID = Integer.parseInt(btnNationalID.getText());
    }//GEN-LAST:event_btnNationalIDActionPerformed
 String rank ;
    private void btnRankActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRankActionPerformed
 rank = btnRank.getText();
    }//GEN-LAST:event_btnRankActionPerformed
String Department;
    private void btnDepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDepActionPerformed
     Department = btnDep.getText();
    }//GEN-LAST:event_btnDepActionPerformed
String name ;
    private void btnNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNameActionPerformed
    name = btnName.getText();
    }//GEN-LAST:event_btnNameActionPerformed
    long Telephon_No;
    private void btnNoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNoActionPerformed
      Telephon_No = Long.parseLong(btnNo.getText());
    }//GEN-LAST:event_btnNoActionPerformed
String Address;
    private void btnAddressActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddressActionPerformed
   Address = btnAddress.getText();
    }//GEN-LAST:event_btnAddressActionPerformed
int FaculityID;
    private void btnFacIDActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFacIDActionPerformed
      FaculityID = Integer.parseInt(btnFacID.getText());
    }//GEN-LAST:event_btnFacIDActionPerformed

    private void btnSubmitActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSubmitActionPerformed
 name = btnName.getText();
 id = btnID.getText();
 
  if(((name.contains("Sara"))&& (id.contains("2205022"))) || ((name.contains("Ziad"))&&(id.contains("2205021")) || ((name.contains("Karen"))&&(id.contains("2205236")))
   &&btnName.getText().length()>0 && btnID.getText().length()>0 &&  btnNo.getText().length()>0
       && btnNationalID.getText().length()>0 &&  btnAddress.getText().length()>0 
        &&  btnRank.getText().length()>0 && btnFacID.getText().length()>0 && btnDep.getText().length()>0)){
      
       JOptionPane.showMessageDialog(null, " Successfuly , You can see courses now ");
       Courses_Of_Instructor c1 = new Courses_Of_Instructor();
          c1.setVisible(true);

      }else{
      JOptionPane.showMessageDialog(null, " There is a problem in your registration ","Login Error " , JOptionPane.ERROR_MESSAGE);
     }
        
    }//GEN-LAST:event_btnSubmitActionPerformed

    private void btnHomeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHomeActionPerformed
  First F1 = new First();
  F1.setVisible(true);
  
  this.setVisible(false);
    }//GEN-LAST:event_btnHomeActionPerformed

    private void btnSave1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSave1ActionPerformed
   if(btnName.getText().length()<=0 || btnID.getText().length()<=0 || btnNo.getText().length()<=0
        || btnNationalID.getText().length()<=0 || btnAddress.getText().length()<=0 
        || btnRank.getText().length() <=0 || btnFacID.getText().length()<=0 || btnDep.getText().length()<=0){
             JOptionPane.showMessageDialog(null, " You should enter all data ","Login Error " , JOptionPane.ERROR_MESSAGE);
      }else{
          JOptionPane.showMessageDialog(null, " Successfuly , Your Data can be saved now");
      }
   try{
         PrintWriter w = new PrintWriter(btnName.getText() + ".txt");
         w.println(" Instructor Name : " +btnName.getText());
         w.println(" Instructor ID : " + btnID.getText());
         w.println(" His/Her Telephone Number : " + btnNo.getText());
         w.println("His/Her National ID : " + btnNationalID.getText());
         w.println(" His/Her Address : " + btnAddress.getText());
         w.println(" His/Her Rank : " + btnRank.getText());
         w.println(" His/Her Faculity ID : " + btnFacID.getText());
         w.println("His/Her Department : " + btnDep.getText());
         
         w.close();
        JOptionPane.showMessageDialog(null,"Your Information are saved");
     }
       catch( Exception e){
          JOptionPane.showMessageDialog(null , e);
     }     
    }//GEN-LAST:event_btnSave1ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try { 
                       
         ByteArrayOutputStream out = QRCode.from( " Instructor Name : " + btnName.getText()+
         " Instructor ID : " + btnID.getText()+
         " His/Her Telephone Number : " + btnNo.getText()+
         " His/Her National ID : " + btnNationalID.getText()+
         " His/Her Address : " + btnAddress.getText()+
         " His/Her Rank : " + btnRank.getText()+
         " His/Her Faculity ID : " + btnFacID.getText()+
         " His/Her department : " + btnDep.getText()).to(ImageType.PNG).stream();

            String f_name=btnName.getText();
            String Path_name ="C:\\Users\\Waheed\\Documents\\StudentsRegistration\\QR";
            FileOutputStream fout = new FileOutputStream(new File(Path_name +(f_name +".PNG"))); // To appear QR code form.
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
      btnRank.setText(null);
      btnFacID.setText(null);
      btnDep.setText(null);                
    }//GEN-LAST:event_jButton1ActionPerformed

        public static void main(String args[]) {
        
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
            `    new Instructor().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    public javax.swing.JTextField btnAddress;
    public javax.swing.JTextField btnDep;
    public javax.swing.JTextField btnFacID;
    private javax.swing.JButton btnHome;
    public javax.swing.JTextField btnID;
    public static javax.swing.JTextField btnName;
    public javax.swing.JTextField btnNationalID;
    public javax.swing.JTextField btnNo;
    public javax.swing.JTextField btnRank;
    private javax.swing.JButton btnSave1;
    private javax.swing.JButton btnSubmit;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    // End of variables declaration//GEN-END:variables
}
