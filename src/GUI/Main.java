/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package GUI;

public class Main extends javax.swing.JFrame {

    public Main() {
        initComponents();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        BloodDriveSignUp = new javax.swing.JButton();
        ViewSchedule = new javax.swing.JButton();
        Login = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jMenuBar1 = new javax.swing.JMenuBar();
        File = new javax.swing.JMenu();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        homeMenu_SignUp = new javax.swing.JMenuItem();
        exitMenu_SignUp = new javax.swing.JMenuItem();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setBackground(new java.awt.Color(255, 255, 255));
        setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        setForeground(java.awt.Color.red);

        BloodDriveSignUp.setText("Sign Up for Blood Drive");
        BloodDriveSignUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BloodDriveSignUpActionPerformed(evt);
            }
        });

        ViewSchedule.setText("View Schedule for Blood Drive");
        ViewSchedule.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                ViewScheduleActionPerformed(evt);
            }
        });

        Login.setText("Login");
        Login.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                LoginActionPerformed(evt);
            }
        });

        jLabel1.setFont(new java.awt.Font("PT Serif Caption", 1, 36)); // NOI18N
        jLabel1.setText("ABO SUPPORTERS");

        File.setText("File");
        File.add(jSeparator1);

        homeMenu_SignUp.setText("Home");
        homeMenu_SignUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                homeMenu_SignUpActionPerformed(evt);
            }
        });
        File.add(homeMenu_SignUp);

        exitMenu_SignUp.setText("Exit");
        exitMenu_SignUp.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                exitMenu_SignUpActionPerformed(evt);
            }
        });
        File.add(exitMenu_SignUp);

        jMenuBar1.add(File);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(168, 168, 168)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(ViewSchedule, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(Login, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, 566, Short.MAX_VALUE)
                    .addComponent(BloodDriveSignUp, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(172, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1)
                .addGap(318, 318, 318))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(94, 94, 94)
                .addComponent(jLabel1)
                .addGap(43, 43, 43)
                .addComponent(BloodDriveSignUp, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41)
                .addComponent(ViewSchedule, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(32, 32, 32)
                .addComponent(Login, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(129, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void ViewScheduleActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_ViewScheduleActionPerformed
        this.dispose();
        new Schedule().setVisible(true); 
    }//GEN-LAST:event_ViewScheduleActionPerformed

    private void BloodDriveSignUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BloodDriveSignUpActionPerformed
        this.dispose();
        new home().setVisible(true); 
    }//GEN-LAST:event_BloodDriveSignUpActionPerformed

    private void homeMenu_SignUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_homeMenu_SignUpActionPerformed
        this.dispose();
        new Main().setVisible(true);
    }//GEN-LAST:event_homeMenu_SignUpActionPerformed

    private void exitMenu_SignUpActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_exitMenu_SignUpActionPerformed
        this.dispose();
    }//GEN-LAST:event_exitMenu_SignUpActionPerformed

    private void LoginActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_LoginActionPerformed
        this.dispose();
        new ChairLogin().setVisible(true);
    }//GEN-LAST:event_LoginActionPerformed

    
    public static void main(String args[]) {
       
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Main().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BloodDriveSignUp;
    private javax.swing.JMenu File;
    private javax.swing.JButton Login;
    private javax.swing.JButton ViewSchedule;
    private javax.swing.JMenuItem exitMenu_SignUp;
    private javax.swing.JMenuItem homeMenu_SignUp;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    // End of variables declaration//GEN-END:variables
}
