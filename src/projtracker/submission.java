/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package projtracker;

import java.sql.*;
import java.text.SimpleDateFormat;
import javax.swing.JOptionPane;

public class submission extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(submission.class.getName());

    Connection conn;
    private String section;
    
    public submission() {
        initComponents();
        score.setModel(new javax.swing.SpinnerNumberModel(0.0, 0.0, 100.0, 0.5)); 
        autoFillDate();
        dropdowns();
    }
    public submission(String section) {
        initComponents();
        score.setModel(new javax.swing.SpinnerNumberModel(0.0, 0.0, 100.0, 0.5)); 
        this.section = section;
        autoFillDate();
    }
    
    private void loadProjectsBySection() {
    String selectedSection = (String) jsection.getSelectedItem();
    if (selectedSection == null || selectedSection.equals("Select")) {
        jproject.removeAllItems();
        jproject.addItem("Select");
        return;
    }

    String tableName = selectedSection.equalsIgnoreCase("Diamond") ? "project_diamond" : "project_rose";

    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/db_tracker", "root", "");
         PreparedStatement pst = conn.prepareStatement("SELECT title FROM " + tableName)) {

        ResultSet rs = pst.executeQuery();

        jproject.removeAllItems();
        jproject.addItem("Select");

        while (rs.next()) {
            jproject.addItem(rs.getString("title"));
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading projects: " + e.getMessage());
    }
}

    private void autoFillDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        String currentDate = sdf.format(new java.util.Date());
        jsubdate.setText(currentDate);
        jsubdate.setEditable(false);
    }
    
    private void dropdowns() {
    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/db_tracker", "root", "")) {
        Statement st = conn.createStatement();

        jsection.removeAllItems();
        jsection.addItem("Select");

        jsection.addItem("Diamond");
        jsection.addItem("Rose");

        jsection.addActionListener(e -> loadProjectsBySection());
    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading sections: " + e.getMessage());
    }
}
    
    private void savesubmission() {
    String studentText = jstudentid.getText().trim();
    String project_title = (String) jproject.getSelectedItem();
    String submission_type = (String) jsubtype.getSelectedItem();
    String date_submitted = jsubdate.getText().trim();
    String status = (String) jstatus.getSelectedItem();
    String remarks = jremarks.getText().trim();
    String selectedSection = (String) jsection.getSelectedItem();
    Object spinnerValue = score.getValue();

    if (studentText.isEmpty() || project_title == null || project_title.equals("Select")) {
        JOptionPane.showMessageDialog(this, "Please complete all required fields.");
        return;
    }

    try {
        int id = Integer.parseInt(studentText); 
        double grade = (spinnerValue != null) ? Double.parseDouble(spinnerValue.toString()) : 0.0;

        try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/db_tracker", "root", "")) {

            String sql = "INSERT INTO submissions (id, section, project_title, submission_type, date_submitted, status, remarks, grade) " +
                         "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";

            PreparedStatement pst = conn.prepareStatement(sql);
            pst.setInt(1, id);
            pst.setString(2, selectedSection);
            pst.setString(3, project_title);
            pst.setString(4, submission_type);
            pst.setString(5, date_submitted);
            pst.setString(6, status);
            pst.setString(7, remarks);
            pst.setDouble(8, grade);

            int rows = pst.executeUpdate();
            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "✅ Submission saved successfully with grade: " + grade);
            } else {
                JOptionPane.showMessageDialog(this, "⚠️ Submission not saved. Please check your database connection.");
            }

            clearfields();

            
            teacherdash dashboard = new teacherdash();
            dashboard.loadPendingCounts();

        }
    } catch (NumberFormatException e) {
        JOptionPane.showMessageDialog(this, "❌ Invalid student ID or grade. Please enter valid numbers.");
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(this, "❌ Error saving submission: " + e.getMessage());
        e.printStackTrace();
    }
}

      
    private void clearfields() {
        jstudentid.setText("");
        jproject.setSelectedIndex(0);
        jsubtype.setSelectedIndex(0);
        jstatus.setSelectedIndex(0);
        jremarks.setText("");
        autoFillDate();
    }

    
    
    
   
    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jstatus = new javax.swing.JComboBox<>();
        jsubtype = new javax.swing.JComboBox<>();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jsavesub = new javax.swing.JButton();
        jback = new javax.swing.JButton();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jstudentid = new javax.swing.JTextField();
        jname = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        jsubdate = new javax.swing.JTextField();
        jclear = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        jremarks = new javax.swing.JTextField();
        jsection = new javax.swing.JComboBox<>();
        jproject = new javax.swing.JComboBox<>();
        score = new javax.swing.JSpinner();
        jLabel10 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jstatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Received", "Pending" }));
        jstatus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jstatusActionPerformed(evt);
            }
        });
        jPanel1.add(jstatus, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 290, 160, -1));

        jsubtype.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Hardcopy", "PDF", "USB" }));
        jsubtype.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jsubtypeActionPerformed(evt);
            }
        });
        jPanel1.add(jsubtype, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 200, 160, -1));

        jLabel2.setText("Name");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 140, -1, -1));

        jLabel3.setText("Submission Date");
        jPanel1.add(jLabel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 250, -1, -1));

        jsavesub.setText("Save Submission");
        jsavesub.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jsavesubActionPerformed(evt);
            }
        });
        jPanel1.add(jsavesub, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 400, -1, -1));

        jback.setText("Back");
        jback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbackActionPerformed(evt);
            }
        });
        jPanel1.add(jback, new org.netbeans.lib.awtextra.AbsoluteConstraints(470, 400, -1, -1));

        jLabel4.setText("Project");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 80, -1, -1));

        jLabel5.setText("Score");
        jPanel1.add(jLabel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 200, -1, -1));

        jLabel6.setText("Section");
        jPanel1.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 70, -1, -1));

        jLabel7.setText("Student ID");
        jPanel1.add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 130, -1, -1));

        jstudentid.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jstudentidActionPerformed(evt);
            }
        });
        jPanel1.add(jstudentid, new org.netbeans.lib.awtextra.AbsoluteConstraints(90, 130, 140, -1));
        jPanel1.add(jname, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 130, 130, -1));

        jLabel8.setText("Remarks");
        jPanel1.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 340, -1, -1));
        jPanel1.add(jsubdate, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 250, 160, -1));

        jclear.setText("Clear");
        jclear.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jclearActionPerformed(evt);
            }
        });
        jPanel1.add(jclear, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 400, -1, -1));

        jLabel1.setText("Submit Project");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 20, -1, -1));

        jLabel9.setText("Status:");
        jPanel1.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(70, 290, -1, -1));
        jPanel1.add(jremarks, new org.netbeans.lib.awtextra.AbsoluteConstraints(130, 340, 160, -1));

        jsection.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select" }));
        jPanel1.add(jsection, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 70, 130, -1));

        jproject.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select" }));
        jPanel1.add(jproject, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 70, 130, -1));
        jPanel1.add(score, new org.netbeans.lib.awtextra.AbsoluteConstraints(350, 200, 100, -1));

        jLabel10.setText("Submission Type:");
        jPanel1.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 200, -1, -1));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 576, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 450, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbackActionPerformed
        teacherdash teacher = new teacherdash();
        teacher.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jbackActionPerformed

    private void jstudentidActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jstudentidActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jstudentidActionPerformed

    private void jsavesubActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jsavesubActionPerformed
        savesubmission();
    }//GEN-LAST:event_jsavesubActionPerformed

    private void jclearActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jclearActionPerformed
        clearfields();
    }//GEN-LAST:event_jclearActionPerformed

    private void jsubtypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jsubtypeActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jsubtypeActionPerformed

    private void jstatusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jstatusActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jstatusActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new submission().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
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
    private javax.swing.JPanel jPanel1;
    private javax.swing.JButton jback;
    private javax.swing.JButton jclear;
    private javax.swing.JTextField jname;
    private javax.swing.JComboBox<String> jproject;
    private javax.swing.JTextField jremarks;
    private javax.swing.JButton jsavesub;
    private javax.swing.JComboBox<String> jsection;
    private javax.swing.JComboBox<String> jstatus;
    private javax.swing.JTextField jstudentid;
    private javax.swing.JTextField jsubdate;
    private javax.swing.JComboBox<String> jsubtype;
    private javax.swing.JSpinner score;
    // End of variables declaration//GEN-END:variables
}
