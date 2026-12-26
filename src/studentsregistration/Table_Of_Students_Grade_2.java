package studentsregistration;

import javax.swing.JFrame;
import javax.swing.JTable;


public class Table_Of_Students_Grade_2 extends javax.swing.JFrame {

    public Table_Of_Students_Grade_2 () {
   
       this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
       this.setSize(600,500);
       this.setLocationRelativeTo(null);
       this.setLocationRelativeTo(null);
       this.setLayout(null);
      
      String columnsNames[] = {"Student Name " ," His/Her Faculity", " No_Of_Courses passed", " Names_OF_Courses passed  " };
     Object[][] Data = {
    { " Maryam " , " Computer Science "  ,new Integer(3) ," Probablity 1 & Programming1 & Algebra" },
    { " Karen  " , "Pharamcy ", new Integer(4) , " Anotomy & Clinical Pharmacy & Pharmacy History & Pharmacy History"},
    {"  Aseel " , " Medicine " , new Integer(5) ," Histology & Physiology , Human Anotomy & Embrylogy ", "Bio Chimesty" },
    {" Aya" , " Engineering " , new Integer(3) , " Math1 &  Mechanics  &  Chemitry"},
    {" Mohamed " , "Computer Science  " , new Integer(2) , " Electronics  , & Programming"},
   };
        JTable table = new JTable(Data,columnsNames);
      table.getTableHeader().setBounds(50,0,700,50); // to show the colmn names in the table
        table.setBounds(50,50,700,200);  
        this.add(table.getTableHeader());
        this.add(table);
        this.setVisible(true);
}  
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    /*public Table_Of_Students_Grade_2() {
        initComponents();
    }
*/
    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 617, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 451, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
            java.util.logging.Logger.getLogger(Table_Of_Students_Grade_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Table_Of_Students_Grade_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Table_Of_Students_Grade_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Table_Of_Students_Grade_2.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Table_Of_Students_Grade_2().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
