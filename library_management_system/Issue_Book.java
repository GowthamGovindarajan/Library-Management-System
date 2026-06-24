package com.mycompany.library_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Issue_Book extends javax.swing.JFrame {

    public Issue_Book() {
        initComponents();
        setLocationRelativeTo(null);

        jButton1.addActionListener(e -> issueBook());
        jButton2.addActionListener(e -> goBack());
    }

    private Connection connectDatabase() throws SQLException, ClassNotFoundException {
        Class.forName("org.sqlite.JDBC");
        String url = "jdbc:sqlite:D:\\Library_project\\librarydb.db?busy_timeout=5000&journal_mode=WAL";
        Connection conn = DriverManager.getConnection(url);
        return conn;
    }

    public void issueBook() {

        String userId = jTextField1.getText();
        String bookId = jTextField2.getText();
        String issueDate = jTextField3.getText();
        String dueDate = jTextField4.getText();

        if (userId.isEmpty() || bookId.isEmpty() || issueDate.isEmpty() || dueDate.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
            return;
        }

        String sql = "INSERT INTO Issue_Book (User_ID, Book_ID, Issue_Date, Due_Date) VALUES (?, ?, ?, ?)";

        try (Connection conn = connectDatabase()) {

            boolean issued = false;
            int attempts = 0;

            while (!issued && attempts < 5) {
                try (PreparedStatement pst = conn.prepareStatement(sql)) {
                    pst.setInt(1, Integer.parseInt(userId));
                    pst.setInt(2, Integer.parseInt(bookId));
                    pst.setString(3, issueDate);
                    pst.setString(4, dueDate);

                    pst.executeUpdate();
                    issued = true;
                } catch (Exception e) {
                    if (e.getMessage() != null && e.getMessage().contains("database is locked")) {
                        attempts++;
                        Thread.sleep(150);
                    } else {
                        throw e;
                    }
                }
            }

            if (!issued) {
                throw new RuntimeException("Could not issue book because database remains locked.");
            }

            JOptionPane.showMessageDialog(this, "Book Issued Successfully");

            jTextField1.setText("");
            jTextField2.setText("");
            jTextField3.setText("");
            jTextField4.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, e);
        }

    }

    public void goBack() {

        Admin_Dashboard admin = new Admin_Dashboard();
        admin.setVisible(true);

        this.dispose();

    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jTextField3 = new javax.swing.JTextField();
        jTextField4 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel1.setText("Issue Book");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 14));
        jLabel2.setText("User ID");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 14));
        jLabel3.setText("Book ID");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 14));
        jLabel4.setText("Issue Date");

        jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 14));
        jLabel5.setText("Due Date");

        jTextField4.addActionListener(evt -> {
        });

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton1.setText("Issue Book");

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton2.setText("Back");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(93)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                        .addComponent(jLabel4)
                                        .addComponent(jLabel5)
                                        .addComponent(jLabel3)
                                        .addComponent(jLabel2))
                                .addGap(57)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 82,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 82,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jTextField3, javax.swing.GroupLayout.PREFERRED_SIZE, 82,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jTextField4, javax.swing.GroupLayout.PREFERRED_SIZE, 82,
                                                javax.swing.GroupLayout.PREFERRED_SIZE))
                                .addGap(98))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(101)
                                .addComponent(jButton1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jButton2))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(148)
                                .addComponent(jLabel1)));

        layout.setVerticalGroup(
                layout.createSequentialGroup()
                        .addGap(32)
                        .addComponent(jLabel1)
                        .addGap(30)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel2)
                                .addComponent(jTextField1))
                        .addGap(25)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel3)
                                .addComponent(jTextField2))
                        .addGap(26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel4)
                                .addComponent(jTextField3))
                        .addGap(26)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jLabel5)
                                .addComponent(jTextField4))
                        .addGap(23)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                .addComponent(jButton1)
                                .addComponent(jButton2))
                        .addGap(21));

        pack();
    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new Issue_Book().setVisible(true);
        });

    }

    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
    private javax.swing.JTextField jTextField3;
    private javax.swing.JTextField jTextField4;
}