package com.mycompany.library_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class User_Dashboard extends javax.swing.JFrame {

    private int userId;

    public User_Dashboard() {
        this(0);
    }

    public User_Dashboard(int userId) {
        this.userId = userId;
        initComponents();
        setLocationRelativeTo(null);
        updateFineStatus();
    }

    // DATABASE CONNECTION
    Connection connect() throws SQLException, ClassNotFoundException {

        Class.forName("org.sqlite.JDBC");
        Connection conn = DriverManager
                .getConnection("jdbc:sqlite:D:\\Library_project\\librarydb.db?busy_timeout=5000&journal_mode=WAL");

        return conn;

    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();

        jLabel1.setText("jLabel1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel2.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel2.setText("User Dashboard");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jLabel3.setText("Fine status: ");

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jButton1.setText("Search Books");
        jButton1.addActionListener(evt -> searchBooks());

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jButton2.setText("View Books");
        jButton2.addActionListener(evt -> viewBooks());

        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jButton3.setText("Return Book");
        jButton3.addActionListener(evt -> returnBook());

        jButton4.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jButton4.setText("Pay Fine");
        jButton4.addActionListener(evt -> payFine());

        jButton5.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton5.setText("Logout");
        jButton5.addActionListener(evt -> logout());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(137)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel2)
                                        .addComponent(jLabel3)))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(54)
                                .addGroup(layout.createParallelGroup()
                                        .addComponent(jButton1)
                                        .addComponent(jButton3))
                                .addGap(30)
                                .addGroup(layout.createParallelGroup()
                                        .addComponent(jButton2)
                                        .addComponent(jButton4)))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(169)
                                .addComponent(jButton5)));

        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addGap(34)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel3)
                        .addGap(41)
                        .addGroup(layout.createParallelGroup()
                                .addComponent(jButton1)
                                .addComponent(jButton2))
                        .addGap(37)
                        .addGroup(layout.createParallelGroup()
                                .addComponent(jButton3)
                                .addComponent(jButton4))
                        .addGap(38)
                        .addComponent(jButton5));

        pack();
    }

    // VIEW BOOKS
    void viewBooks() {

        String sql = "SELECT * FROM Books";
        StringBuilder result = new StringBuilder();

        try (Connection conn = connect();
                PreparedStatement pst = conn.prepareStatement(sql);
                ResultSet rs = pst.executeQuery()) {

            while (rs.next()) {
                result.append("Book_ID: ")
                        .append(rs.getInt("Book_ID"))
                        .append("  Title: ")
                        .append(rs.getString("Title"))
                        .append("  Author: ")
                        .append(rs.getString("Author"))
                        .append("\n");
            }

            JOptionPane.showMessageDialog(this, result.toString());

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }

    }

    // SEARCH BOOKS
    void searchBooks() {

        // Open the Search_Books form page from User Dashboard
        new Search_Books("user").setVisible(true);
        this.dispose();

    }

    // RETURN BOOK
    void returnBook() {

        // Open the Return_Book form page from User Dashboard
        new Return_Book().setVisible(true);
        this.dispose();

    }

    // PAY FINE
    void payFine() {

        if (userId <= 0) {
            JOptionPane.showMessageDialog(this, "Unable to determine your user ID. Please relogin.");
            return;
        }

        new Fine_History("user", String.valueOf(userId)).setVisible(true);
        this.dispose();

    }

    // UPDATE FINE STATUS DISPLAY
    void updateFineStatus() {
        if (userId <= 0) {
            if (jLabel3 != null) {
                jLabel3.setText("");
            }
            return;
        }

        try (Connection conn = connect();
                PreparedStatement pst = conn.prepareStatement(
                        "SELECT COUNT(*) FROM Fine_Table WHERE User_ID = ? AND Status = 'Pending'")) {

            pst.setInt(1, userId);

            try (ResultSet rs = pst.executeQuery()) {
                if (rs.next()) {
                    int pending = rs.getInt(1);
                    if (pending > 0) {
                        jLabel3.setText("Pending fines: " + pending + " (please pay)");
                    } else {
                        jLabel3.setText("No pending fines.");
                    }
                }
            }

        } catch (Exception e) {
            if (jLabel3 != null) {
                jLabel3.setText("Unable to load fine status.");
            }
        }
    }

    // LOGOUT
    void logout() {

        new LoginPage().setVisible(true);
        this.dispose();

    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {

            new User_Dashboard().setVisible(true);

        });
    }

    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
}