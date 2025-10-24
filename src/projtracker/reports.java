/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package projtracker;

import java.sql.*;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class reports extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(reports.class.getName());

    /**
     * Creates new form reports
     */
    public reports() {
        initComponents();
        loadDropdowns();
    
    reportsection.addActionListener(e -> {
    String selectedSection = reportsection.getSelectedItem().toString();
    if (!selectedSection.equals("Section")) {
        loadProjectsBySection(selectedSection);
    } else {
        reportproject.removeAllItems();
        reportproject.addItem("Select");
    }
});
    }

    private void loadDropdowns() {
    reportsection.removeAllItems();
    reportsection.addItem("Section");
    reportsection.addItem("Diamond");
    reportsection.addItem("Rose");
    reportproject.removeAllItems();
    reportproject.addItem("Select");
}

   
private void loadProjectsBySection(String section) {
    try (Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/db_tracker", "root", "")) {
        String tableName = section.equalsIgnoreCase("Diamond") ? "project_diamond" : "project_rose";
        String sql = "SELECT DISTINCT title FROM " + tableName;

        PreparedStatement pst = conn.prepareStatement(sql);
        ResultSet rs = pst.executeQuery();

        reportproject.removeAllItems();
        reportproject.addItem("Select");

        while (rs.next()) {
            reportproject.addItem(rs.getString("title"));
        }

    } catch (Exception e) {
        JOptionPane.showMessageDialog(this, "Error loading projects for " + section + ": " + e.getMessage());
    }
}


    private void loadReportData(String section, String project) {
    if (section == null || section.trim().isEmpty() || project == null || project.trim().isEmpty()) {
        JOptionPane.showMessageDialog(this, "Please select Section and Project first.");
        return;
    }

    try (Connection conn = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/db_tracker", "root", "")) {
        String studentsPk = null;
        DatabaseMetaData md = conn.getMetaData();
        try (ResultSet cols = md.getColumns(null, null, "tbl_students", null)) {
            while (cols.next()) {
                String colName = cols.getString("COLUMN_NAME");
                if ("id".equalsIgnoreCase(colName)) studentsPk = "id";
                if ("student_id".equalsIgnoreCase(colName)) studentsPk = "student_id";
            }
        }
        if (studentsPk == null) studentsPk = "id";
        String sql = "SELECT s." + studentsPk + " AS student_pk, " +
                     "s.id, s.student_name, s.section, sub.project_title, sub.status, sub.grade, sub.remarks " +
                     "FROM tbl_students s " +
                     "LEFT JOIN submissions sub ON sub.id = s." + studentsPk + " AND sub.project_title = ? " +
                     "WHERE s.section = ? " +
                     "ORDER BY s.student_name";

        PreparedStatement pst = conn.prepareStatement(sql);
        pst.setString(1, project);
        pst.setString(2, section);

        ResultSet rs = pst.executeQuery();

        DefaultTableModel model = (DefaultTableModel) jtblreport.getModel();
        model.setRowCount(0);

        int total = 0;
        int submitted = 0;
        int pending = 0;
        double totalGrades = 0.0;

        while (rs.next()) {
            total++;

            String status = rs.getString("status");
            Double grade = (rs.getObject("grade") != null) ? rs.getDouble("grade") : null;
            String remarks = (rs.getString("remarks") != null) ? rs.getString("remarks") : "";

            boolean isSubmitted = status != null && 
                    (status.equalsIgnoreCase("Submitted") || status.equalsIgnoreCase("Received"));
            if (isSubmitted) {
                status = "Received";
                submitted++;
                if (grade != null) totalGrades += grade;
            } else {
                status = "Pending";
                pending++;
            }

            String studentPkValue = rs.getString("student_pk");

            model.addRow(new Object[] {
                studentPkValue,
                rs.getString("student_name"),
                rs.getString("section"),
                (rs.getString("project_title") != null ? rs.getString("project_title") : project),
                status,
                (grade != null) ? String.format("%.2f", grade) : "-",
                remarks
            });
        }

        double average = (submitted > 0) ? (totalGrades / submitted) : 0.0;

        jtotalstudent.setText(String.valueOf(total));
        jsubmitted.setText(String.valueOf(submitted));
        jpending.setText(String.valueOf(pending));
        javegrade.setText(String.format("%.2f", average));
        if (total == 0) {
            JOptionPane.showMessageDialog(this,
                "No records found for section '" + section + "' and project '" + project + "'");
        }

    } catch (SQLException ex) {
        StringBuilder debug = new StringBuilder();
        debug.append("SQL error: ").append(ex.getMessage()).append("\n\n");

        try (Connection conn2 = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/db_tracker", "root", "")) {
            DatabaseMetaData md2 = conn2.getMetaData();
            debug.append("tbl_students columns:\n");
            try (ResultSet c1 = md2.getColumns(null, null, "tbl_students", null)) {
                while (c1.next()) debug.append("  ").append(c1.getString("COLUMN_NAME")).append("\n");
            }
            debug.append("\nsubmissions columns:\n");
            try (ResultSet c2 = md2.getColumns(null, null, "submissions", null)) {
                while (c2.next()) debug.append("  ").append(c2.getString("COLUMN_NAME")).append("\n");
            }
        } catch (Exception metaEx) {
            debug.append("\nAlso failed to fetch metadata: ").append(metaEx.getMessage());
        }

        JOptionPane.showMessageDialog(this, "Error loading report: " + ex.getMessage());
        ex.printStackTrace();
        System.err.println(debug.toString());
    }
}




    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTextField1 = new javax.swing.JTextField();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jback = new javax.swing.JButton();
        jLabel2 = new javax.swing.JLabel();
        genreport = new javax.swing.JButton();
        reportproject = new javax.swing.JComboBox<>();
        reportsection = new javax.swing.JComboBox<>();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtblreport = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        jtotalstudent = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jPanel3 = new javax.swing.JPanel();
        jsubmitted = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jPanel4 = new javax.swing.JPanel();
        jpending = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        jPanel5 = new javax.swing.JPanel();
        javegrade = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();

        jTextField1.setText("jTextField1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel1.setBackground(new java.awt.Color(153, 153, 153));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel1.setText("Students Performance Reports");
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(190, 10, -1, -1));

        jback.setText("Back");
        jback.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbackActionPerformed(evt);
            }
        });
        jPanel1.add(jback, new org.netbeans.lib.awtextra.AbsoluteConstraints(520, 360, -1, -1));

        jLabel2.setText("Section");
        jPanel1.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(230, 60, -1, 20));

        genreport.setText("Generate Report");
        genreport.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                genreportActionPerformed(evt);
            }
        });
        jPanel1.add(genreport, new org.netbeans.lib.awtextra.AbsoluteConstraints(260, 360, -1, -1));

        reportproject.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select", " " }));
        reportproject.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                reportprojectActionPerformed(evt);
            }
        });
        jPanel1.add(reportproject, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 60, -1, -1));

        reportsection.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Section", " " }));
        jPanel1.add(reportsection, new org.netbeans.lib.awtextra.AbsoluteConstraints(290, 60, -1, -1));

        jtblreport.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null}
            },
            new String [] {
                "Student ID", "Name", "Section", "Project Title", "Status", "Total Score", "Remarks"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jtblreport.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(jtblreport);
        if (jtblreport.getColumnModel().getColumnCount() > 0) {
            jtblreport.getColumnModel().getColumn(0).setResizable(false);
            jtblreport.getColumnModel().getColumn(1).setResizable(false);
            jtblreport.getColumnModel().getColumn(2).setResizable(false);
            jtblreport.getColumnModel().getColumn(3).setResizable(false);
            jtblreport.getColumnModel().getColumn(4).setResizable(false);
            jtblreport.getColumnModel().getColumn(5).setResizable(false);
            jtblreport.getColumnModel().getColumn(6).setResizable(false);
        }

        jPanel1.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 240, 630, 110));

        jtotalstudent.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jtotalstudent.setText("0");

        jLabel5.setText("Total Students");

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(44, 44, 44)
                        .addComponent(jtotalstudent, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(21, 21, 21)
                        .addComponent(jLabel5)))
                .addContainerGap(24, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap(20, Short.MAX_VALUE)
                .addComponent(jLabel5, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jtotalstudent)
                .addGap(26, 26, 26))
        );

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 110, 120, 110));

        jsubmitted.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jsubmitted.setText("0");

        jLabel6.setText("Submitted");

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(29, 29, 29)
                        .addComponent(jLabel6))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(43, 43, 43)
                        .addComponent(jsubmitted, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(36, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(24, Short.MAX_VALUE)
                .addComponent(jLabel6)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jsubmitted)
                .addGap(26, 26, 26))
        );

        jPanel1.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 110, 120, 110));

        jpending.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        jpending.setText("0");

        jLabel7.setText("Pending");

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel4Layout.createSequentialGroup()
                .addGap(32, 32, 32)
                .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(jLabel7)
                    .addComponent(jpending, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(44, Short.MAX_VALUE))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel4Layout.createSequentialGroup()
                .addContainerGap(16, Short.MAX_VALUE)
                .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(jpending)
                .addGap(24, 24, 24))
        );

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(330, 110, 120, 110));

        javegrade.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        javegrade.setText("0");

        jLabel3.setText("Average Score");

        javax.swing.GroupLayout jPanel5Layout = new javax.swing.GroupLayout(jPanel5);
        jPanel5.setLayout(jPanel5Layout);
        jPanel5Layout.setHorizontalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(javegrade, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(41, 41, 41))
            .addGroup(jPanel5Layout.createSequentialGroup()
                .addGap(22, 22, 22)
                .addComponent(jLabel3)
                .addContainerGap(23, Short.MAX_VALUE))
        );
        jPanel5Layout.setVerticalGroup(
            jPanel5Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel5Layout.createSequentialGroup()
                .addContainerGap(18, Short.MAX_VALUE)
                .addComponent(jLabel3, javax.swing.GroupLayout.PREFERRED_SIZE, 20, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(javegrade)
                .addGap(22, 22, 22))
        );

        jPanel1.add(jPanel5, new org.netbeans.lib.awtextra.AbsoluteConstraints(480, 110, 120, 110));

        jLabel4.setText("Project");
        jPanel1.add(jLabel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 60, -1, 20));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 654, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 400, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jbackActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbackActionPerformed
        teacherdash teacher = new teacherdash();
        teacher.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_jbackActionPerformed

    private void genreportActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_genreportActionPerformed
        String section = reportsection.getSelectedItem().toString();
        String project = reportproject.getSelectedItem().toString();
        if (section.equals("Section") || project.equals("Select")) {
            JOptionPane.showMessageDialog(this, "Please select both a Section and a Project first.");
            return;
        }
        loadReportData(section, project);
    }//GEN-LAST:event_genreportActionPerformed

    private void reportprojectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_reportprojectActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_reportprojectActionPerformed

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
        java.awt.EventQueue.invokeLater(() -> new reports().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton genreport;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel5;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JLabel javegrade;
    private javax.swing.JButton jback;
    private javax.swing.JLabel jpending;
    private javax.swing.JLabel jsubmitted;
    private javax.swing.JTable jtblreport;
    private javax.swing.JLabel jtotalstudent;
    private javax.swing.JComboBox<String> reportproject;
    private javax.swing.JComboBox<String> reportsection;
    // End of variables declaration//GEN-END:variables
}
