package com.mycompany.library_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Admin_Dashboard extends javax.swing.JFrame {

    Connection conn;

    public Admin_Dashboard() {
        initComponents();
        setLocationRelativeTo(null); // Center window
        connectDatabase();

        // Button actions
        jButton2.addActionListener(e -> addBooks());
        jButton3.addActionListener(e -> issueBooks());
        jButton4.addActionListener(e -> viewRecords());
        jButton5.addActionListener(e -> fineHistory());
        jButton6.addActionListener(e -> logout());
    }

    // DATABASE CONNECTION
    public void connectDatabase() {

        try {

            Class.forName("org.sqlite.JDBC");

            String url = "jdbc:sqlite:D:\\Library_project\\librarydb.db?busy_timeout=5000&journal_mode=WAL";

            conn = DriverManager.getConnection(url);

            System.out.println("Database Connected Successfully");

        } catch (ClassNotFoundException e) {

            System.out.println("SQLite Driver not found");
            e.printStackTrace();

        } catch (SQLException e) {

            System.out.println("Connection Failed");
            e.printStackTrace();
        }
    }

    // BUTTON FUNCTIONS

    private void addBooks() {

        Add_new_Book book = new Add_new_Book();
        book.setVisible(true);
        this.dispose();

    }

    private void issueBooks() {

        Issue_Book issue = new Issue_Book();
        issue.setVisible(true);
        this.dispose();

    }

    private void viewRecords() {

        Search_Books records = new Search_Books("admin");
        records.setVisible(true);
        this.dispose();

    }

    private void fineHistory() {

        Fine_History fine = new Fine_History("admin");
        fine.setVisible(true);
        this.dispose();

    }

    private void logout() {

        JOptionPane.showMessageDialog(this, "Logging Out");

        new LoginPage().setVisible(true);

        this.dispose();
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jButton1 = new javax.swing.JButton();
        jLabel1 = new javax.swing.JLabel();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();

        jButton1.setText("jButton1");

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel1.setText("Admin Dashboard");

        jButton2.setFont(new java.awt.Font("Segoe UI", 3, 14));
        jButton2.setText("Add Books");

        jButton3.setFont(new java.awt.Font("Segoe UI", 3, 14));
        jButton3.setText("Issue Books");

        jButton4.setFont(new java.awt.Font("Segoe UI", 3, 14));
        jButton4.setText("View Records");

        jButton5.setFont(new java.awt.Font("Segoe UI", 3, 14));
        jButton5.setText("Fine History");

        jButton6.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton6.setText("Logout");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jLabel1)
                                .addGap(120, 120, 120))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(61, 61, 61)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jButton2)
                                        .addComponent(jButton4))
                                .addGap(55, 55, 55)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jButton3)
                                        .addComponent(jButton5))
                                .addContainerGap(53, Short.MAX_VALUE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jButton6)
                                .addGap(153, 153, 153)));

        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(21, 21, 21)
                                .addComponent(jLabel1)
                                .addGap(30, 30, 30)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jButton2)
                                        .addComponent(jButton3))
                                .addGap(51, 51, 51)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jButton4)
                                        .addComponent(jButton5))
                                .addGap(27, 27, 27)
                                .addComponent(jButton6)
                                .addContainerGap(65, Short.MAX_VALUE)));

        pack();
    }

    public static void main(String args[]) {

        try {

            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {

                if ("Nimbus".equals(info.getName())) {

                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }

        } catch (Exception ex) {

            java.util.logging.Logger.getLogger(Admin_Dashboard.class.getName()).log(java.util.logging.Level.SEVERE,
                    null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> {
            new Admin_Dashboard().setVisible(true);
        });
    }

    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JLabel jLabel1;
}