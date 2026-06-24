package com.mycompany.library_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class LoginPage extends javax.swing.JFrame {

    public LoginPage() {
        initComponents();

        // Login button action
        jButton1.addActionListener(e -> login());

        // Register button action
        jButton2.addActionListener(e -> openRegister());

        // Close button action
        jButton3.addActionListener(e -> System.exit(0));
    }

    // SQLite connection
    Connection connect() throws SQLException, ClassNotFoundException {

        Class.forName("org.sqlite.JDBC");
        Connection conn = DriverManager.getConnection("jdbc:sqlite:D:\\Library_project\\librarydb.db");

        try (PreparedStatement pragma = conn.prepareStatement("PRAGMA busy_timeout=5000")) {
            pragma.execute();
        }
        try (PreparedStatement pragma = conn.prepareStatement("PRAGMA journal_mode=WAL")) {
            pragma.execute();
        }

        return conn;

    }

    // LOGIN FUNCTION
    void login() {

        String username = jTextField1.getText();
        String password = new String(jPasswordField1.getPassword());

        int attempts = 0;
        boolean success = false;

        while (attempts < 5 && !success) {
            try (Connection conn = connect()) {

                // ---------------- ADMIN LOGIN ----------------
                String adminSQL = "SELECT * FROM admin WHERE username=? AND password=?";
                try (PreparedStatement adminPst = conn.prepareStatement(adminSQL)) {
                    adminPst.setString(1, username);
                    adminPst.setString(2, password);

                    try (ResultSet adminRs = adminPst.executeQuery()) {
                        if (adminRs.next()) {
                            JOptionPane.showMessageDialog(this, "Admin Login Successful");
                            new Admin_Dashboard().setVisible(true);
                            this.dispose();
                            success = true;
                            return;
                        }
                    }
                }

                // ---------------- USER LOGIN ----------------
                String userSQL = "SELECT * FROM user WHERE username=? AND password=?";
                try (PreparedStatement userPst = conn.prepareStatement(userSQL)) {
                    userPst.setString(1, username);
                    userPst.setString(2, password);

                    try (ResultSet userRs = userPst.executeQuery()) {
                        if (userRs.next()) {
                            int userId = userRs.getInt("User_ID");
                            JOptionPane.showMessageDialog(this, "User Login Successful");
                            new User_Dashboard(userId).setVisible(true);
                            this.dispose();
                            success = true;
                            return;
                        }
                    }
                }

                JOptionPane.showMessageDialog(this, "Invalid Username or Password");
                success = true; // No error, just invalid credentials

            } catch (Exception e) {
                if (e instanceof SQLException && ((SQLException) e).getErrorCode() == 5) { // SQLITE_BUSY
                    attempts++;
                    try {
                        Thread.sleep(150);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                    }
                } else {
                    JOptionPane.showMessageDialog(this, e);
                    return;
                }
            }
        }

        if (!success) {
            JOptionPane.showMessageDialog(this, "Database is busy. Please try again later.");
        }

    }

    // OPEN REGISTER PAGE
    void openRegister() {

        RegisterPage reg = new RegisterPage();
        reg.setVisible(true);

        this.dispose();

    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel2 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jPasswordField1 = new javax.swing.JPasswordField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();

        jLabel2.setText("jLabel2");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setBackground(new java.awt.Color(255, 255, 255));
        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel1.setText("Library Management System");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 14));
        jLabel3.setText("UserName");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 14));
        jLabel4.setText("Password");

        jPasswordField1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jPasswordField1ActionPerformed(evt);
            }
        });

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton1.setText("Login");

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton2.setText("Register");

        jButton3.setFont(new java.awt.Font("Segoe UI", 1, 12));
        jButton3.setText("Close");

        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(87, 87, 87)
                                                .addComponent(jButton1)
                                                .addGap(30, 30, 30)
                                                .addComponent(jButton2)
                                                .addGap(0, 9, Short.MAX_VALUE))
                                        .addGroup(layout.createSequentialGroup()
                                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                                .addComponent(jLabel1)))
                                .addGap(75, 75, 75))
                        .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(61, 61, 61)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                        .addComponent(jLabel3)
                                                        .addComponent(jLabel4))
                                                .addGap(40, 40, 40)
                                                .addGroup(layout
                                                        .createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING,
                                                                false)
                                                        .addComponent(jTextField1, javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                94, Short.MAX_VALUE)
                                                        .addComponent(jPasswordField1)))
                                        .addGroup(layout.createSequentialGroup()
                                                .addGap(141, 141, 141)
                                                .addComponent(jButton3)))
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)));

        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(35, 35, 35)
                                .addComponent(jLabel1)
                                .addGap(41, 41, 41)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel3)
                                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(24, 24, 24)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel4)
                                        .addComponent(jPasswordField1, javax.swing.GroupLayout.PREFERRED_SIZE,
                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(28, 28, 28)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jButton1)
                                        .addComponent(jButton2))
                                .addGap(18, 18, 18)
                                .addComponent(jButton3)
                                .addContainerGap(35, Short.MAX_VALUE)));

        pack();
    }

    private void jPasswordField1ActionPerformed(java.awt.event.ActionEvent evt) {
    }

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {
    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new LoginPage().setVisible(true);
            }
        });

    }

    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JPasswordField jPasswordField1;
    private javax.swing.JTextField jTextField1;
}
