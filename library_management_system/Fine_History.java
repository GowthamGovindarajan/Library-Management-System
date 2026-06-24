package com.mycompany.library_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;

public class Fine_History extends javax.swing.JFrame {

    private String origin = "admin";
    private boolean isUserMode = false;
    private int currentUserId = 0;
    private String filteredUserId = "";

    public Fine_History() {
        this("admin", "");
    }

    public Fine_History(String origin) {
        this(origin, "");
    }

    public Fine_History(String origin, String userId) {
        this.origin = origin;
        this.isUserMode = "user".equalsIgnoreCase(origin);

        if (userId != null && !userId.isEmpty()) {
            this.filteredUserId = userId;
            try {
                this.currentUserId = Integer.parseInt(userId);
            } catch (NumberFormatException ex) {
                this.currentUserId = 0;
            }
        }

        initComponents();
        setLocationRelativeTo(null);
        loadFineHistory();
    }

    private Connection connect() throws SQLException, ClassNotFoundException {
        Class.forName("org.sqlite.JDBC");
        String url = "jdbc:sqlite:D:/Library_project/librarydb.db?busy_timeout=5000&journal_mode=WAL";
        Connection conn = DriverManager.getConnection(url);

        return conn;
    }

    public void loadFineHistory() {
        loadFineHistory(filteredUserId);
    }

    public void loadFineHistory(String userId) {
        filteredUserId = userId;
        if (jTextFieldUserID != null) {
            jTextFieldUserID.setText(userId != null ? userId : "");
        }

        try (Connection conn = connect()) {
            String sql;
            boolean filterByUser = userId != null && !userId.isEmpty();

            if (filterByUser) {
                sql = "SELECT User_ID, Book_ID, Fine_Amount, Fine_Date, Status FROM Fine_Table WHERE User_ID = ?";
            } else {
                sql = "SELECT User_ID, Book_ID, Fine_Amount, Fine_Date, Status FROM Fine_Table";
            }

            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                if (filterByUser) {
                    pst.setInt(1, Integer.parseInt(userId));
                }

                try (ResultSet rs = pst.executeQuery()) {
                    DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
                    model.setRowCount(0);

                    int pendingCount = 0;
                    while (rs.next()) {
                        String status = rs.getString("Status");
                        if ("Pending".equalsIgnoreCase(status)) {
                            pendingCount++;
                        }
                        model.addRow(new Object[] {
                                rs.getInt("User_ID"),
                                rs.getInt("Book_ID"),
                                rs.getDouble("Fine_Amount"),
                                rs.getString("Fine_Date"),
                                status
                        });
                    }

                    if (jLabelStatus != null) {
                        if (filterByUser) {
                            jLabelStatus.setText("Pending fines: " + pendingCount);
                        } else {
                            jLabelStatus.setText("Pending fines (all users): " + pendingCount);
                        }
                    }
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

    }

    public void goBack() {

        if (isUserMode) {
            new User_Dashboard(currentUserId).setVisible(true);
        } else {
            new Admin_Dashboard().setVisible(true);
        }

        this.dispose();
    }

    public void paySelectedFine() {
        if (isUserMode) {
            payAllPendingFines();
            return;
        }

        int selectedRow = jTable1.getSelectedRow();

        if (selectedRow == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Select a fine record first.");
            return;
        }

        String status = (String) jTable1.getValueAt(selectedRow, 4);
        if (!"Pending".equalsIgnoreCase(status)) {
            javax.swing.JOptionPane.showMessageDialog(this, "Only pending fines can be paid.");
            return;
        }

        int userId = (Integer) jTable1.getValueAt(selectedRow, 0);
        int bookId = (Integer) jTable1.getValueAt(selectedRow, 1);

        try (Connection conn = connect()) {
            String sql = "UPDATE Fine_Table SET Status='Paid' WHERE User_ID = ? AND Book_ID = ?";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, userId);
                pst.setInt(2, bookId);
                int updated = pst.executeUpdate();

                if (updated > 0) {
                    javax.swing.JOptionPane.showMessageDialog(this, "Fine marked as Paid.");
                    loadFineHistory(filteredUserId);
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "No matching pending fine found.");
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this, e);
        }
    }

    private void payAllPendingFines() {
        if (currentUserId <= 0) {
            javax.swing.JOptionPane.showMessageDialog(this, "Unable to determine your user ID.");
            return;
        }

        try (Connection conn = connect()) {
            String sql = "UPDATE Fine_Table SET Status='Paid' WHERE User_ID = ? AND Status = 'Pending'";
            try (PreparedStatement pst = conn.prepareStatement(sql)) {
                pst.setInt(1, currentUserId);
                int updated = pst.executeUpdate();

                if (updated > 0) {
                    javax.swing.JOptionPane.showMessageDialog(this, "All pending fines have been marked as Paid.");
                } else {
                    javax.swing.JOptionPane.showMessageDialog(this, "No pending fines to pay.");
                }
            }

            loadFineHistory(filteredUserId);
        } catch (Exception e) {
            e.printStackTrace();
            javax.swing.JOptionPane.showMessageDialog(this, e);
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jTextFieldUserID = new javax.swing.JTextField();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel1.setText("Fine History");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabel2.setText("User ID:");

        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton3.setText("Load User Fines");
        jButton3.addActionListener(evt -> loadFineHistory(jTextFieldUserID.getText().trim()));

        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton4.setText(isUserMode ? "Pay Pending" : "Pay Selected");
        jButton4.addActionListener(evt -> paySelectedFine());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[] {
                        "User ID", "Book ID", "Fine Amount", "Date", "Status"
                }));
        jScrollPane1.setViewportView(jTable1);

        jLabelStatus = new javax.swing.JLabel();
        jLabelStatus.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jLabelStatus.setText("Pending fines: ");

        jButtonPayNow = new javax.swing.JButton();
        jButtonPayNow.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButtonPayNow.setText("Pay Now");
        jButtonPayNow.addActionListener(evt -> payAllPendingFines());
        jButtonPayNow.setVisible(false);

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton1.setText("Refresh");
        jButton1.addActionListener(evt -> loadFineHistory());

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton2.setText("Back");
        jButton2.addActionListener(evt -> goBack());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(140)
                                .addComponent(jLabel1))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(16)
                                .addComponent(jLabel2)
                                .addGap(8)
                                .addComponent(jTextFieldUserID, javax.swing.GroupLayout.PREFERRED_SIZE, 80,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(15)
                                .addComponent(jButton3)
                                .addGap(10)
                                .addComponent(jButton4))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(16)
                                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375,
                                        javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(20)
                                .addComponent(jLabelStatus)
                                .addGap(10)
                                .addComponent(jButtonPayNow))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(120)
                                .addComponent(jButton1)
                                .addGap(20)
                                .addComponent(jButton2)));

        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addGap(20)
                        .addComponent(jLabel1)
                        .addGap(18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel2)
                                .addComponent(jTextFieldUserID, javax.swing.GroupLayout.PREFERRED_SIZE,
                                        javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addComponent(jButton3)
                                .addComponent(jButton4))
                        .addGap(20)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 184,
                                javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(12)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabelStatus)
                                .addComponent(jButtonPayNow))
                        .addGap(20)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jButton1)
                                .addComponent(jButton2))
                        .addGap(40));

        pack();

        // If opened as a normal user, hide the user-id search controls and lock the
        // current user.
        if (isUserMode) {
            jTextFieldUserID.setText(currentUserId > 0 ? String.valueOf(currentUserId) : "");
            jTextFieldUserID.setVisible(false);
            jLabel2.setVisible(false);
            jButton3.setVisible(false); // hide "Load User Fines" button
            jButton4.setVisible(false); // hide pay-selected button
            jButtonPayNow.setVisible(true);
            jLabel1.setText("Fine History (Your Account)");
        }
    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new Fine_History().setVisible(true);
        });
    }

    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButtonPayNow;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabelStatus;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextField jTextFieldUserID;
}