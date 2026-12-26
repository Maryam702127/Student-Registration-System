package studentsregistration;

import static com.sun.xml.internal.fastinfoset.alphabet.BuiltInRestrictedAlphabets.table;
import java.awt.FlowLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTable;


public class Courses_Of_Instructor extends javax.swing.JFrame {
     Instructor S1 ; 

// As the relation between Instructor and Courses is Aggregation so that we creat a feild of type Instructor in the class of courses.
 
   public Courses_Of_Instructor() {
       
       this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       this.setSize(800,600);
       this.setLocationRelativeTo(null);
       this.setLocationRelativeTo(null);
       this.setLayout(null);
       
  
      
      String columnsNames[] = {"Instructor Name " ," His/Her Faculity", "His/Her Department", " Courses Names " , "No.Of Courses " 
            ," Location " ,"Time"};
     Object[][] Data = {
    { " Ziad " , " Computer Science "  ," Cyber Security " ," Probablity 1 & Probability2 " ,new Integer(2),"A0L1","3:00"},
    { " Sara " , "Computer Sceince  ", " Cyber Security " , " Prog1 && prog2 " ,new Integer(2),"A0L1","3:00"},
    {" Karn  " , " Computer Sceince " , " Cyber Security " ," Intro  " , new Integer(2) , " A0L3" , "12.00"}
           };
        JTable table = new JTable(Data,columnsNames);
      table.getTableHeader().setBounds(50,0,700,50); // to show the colmn names in the table
        table.setBounds(50,50,700,200);  
        this.add(table.getTableHeader());
        this.add(table);
        this.setVisible(true);
  }  
   
  /* public Courses_Of_Instructor() {
        initComponents();
    }
   */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel3 = new javax.swing.JLabel();
        jSpinner1 = new javax.swing.JSpinner();
        jLabel5 = new javax.swing.JLabel();

        jLabel3.setText("jLabel3");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel5.setText("His/Her Department");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(25, 25, 25)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 152, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(692, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(178, 178, 178)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 0, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(449, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
  
   
    public static void main(String args[]) {
        //</editor-fold>
          /* Create and display the form */
    
          java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Courses_Of_Instructor().setVisible(true);
            }
        });
       
    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JSpinner jSpinner1;
    // End of variables declaration//GEN-END:variables
}
