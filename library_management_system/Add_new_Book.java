package com.mycompany.library_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class Add_new_Book extends javax.swing.JFrame {

        public Add_new_Book() {
                initComponents();
                setLocationRelativeTo(null);

                jButton1.addActionListener(e -> addBook());
                jButton2.addActionListener(e -> goBack());
        }

        private Connection connectDatabase() throws SQLException, ClassNotFoundException {
                Class.forName("org.sqlite.JDBC");
                String url = "jdbc:sqlite:D:\\Library_project\\librarydb.db?busy_timeout=5000&journal_mode=WAL";
                Connection conn = DriverManager.getConnection(url);
                return conn;
        }

        public void addBook() {

                String title = jTextField1.getText();
                String author = jTextField2.getText();
                String category = jTextField3.getText();
                String quantity = jTextField4.getText();

                if (title.isEmpty() || author.isEmpty() || category.isEmpty() || quantity.isEmpty()) {
                        JOptionPane.showMessageDialog(this, "Please fill all book fields.");
                        return;
                }

                try (Connection conn = connectDatabase()) {

                        String sql = "INSERT INTO Books (Title, Author, Category, Quantity) VALUES (?, ?, ?, ?)";

                        boolean inserted = false;
                        int attempts = 0;

                        while (!inserted && attempts < 5) {
                                try (PreparedStatement pst = conn.prepareStatement(sql)) {
                                        pst.setString(1, title);
                                        pst.setString(2, author);
                                        pst.setString(3, category);
                                        pst.setInt(4, Integer.parseInt(quantity));

                                        pst.executeUpdate();
                                        inserted = true;
                                } catch (Exception e) {
                                        if (e.getMessage() != null && e.getMessage().contains("database is locked")) {
                                                attempts++;
                                                Thread.sleep(150);
                                        } else {
                                                throw e;
                                        }
                                }
                        }

                        if (!inserted) {
                                throw new RuntimeException("Could not add book because database remains locked.");
                        }

                        JOptionPane.showMessageDialog(this, "Book Added Successfully");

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
                jLabel1.setText("Add Book");

                jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 14));
                jLabel2.setText("Title");

                jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 14));
                jLabel3.setText("Author");

                jLabel4.setFont(new java.awt.Font("Segoe UI", 3, 14));
                jLabel4.setText("Category");

                jLabel5.setFont(new java.awt.Font("Segoe UI", 3, 14));
                jLabel5.setText("Quantity");

                jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14));
                jButton1.setText("Add Book");

                jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14));
                jButton2.setText("Back");

                javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
                getContentPane().setLayout(layout);

                layout.setHorizontalGroup(
                                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(layout.createSequentialGroup()
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addGap(107, 107, 107)
                                                                                                .addComponent(jButton1)
                                                                                                .addPreferredGap(
                                                                                                                javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                                                                .addComponent(jButton2))
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addGap(152, 152, 152)
                                                                                                .addComponent(jLabel1))
                                                                                .addGroup(layout.createSequentialGroup()
                                                                                                .addGap(97, 97, 97)
                                                                                                .addGroup(layout
                                                                                                                .createParallelGroup(
                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING)
                                                                                                                .addComponent(jLabel2)
                                                                                                                .addComponent(jLabel3)
                                                                                                                .addComponent(jLabel4)
                                                                                                                .addComponent(jLabel5))
                                                                                                .addGap(71, 71, 71)
                                                                                                .addGroup(layout
                                                                                                                .createParallelGroup(
                                                                                                                                javax.swing.GroupLayout.Alignment.LEADING,
                                                                                                                                false)
                                                                                                                .addComponent(jTextField1,
                                                                                                                                javax.swing.GroupLayout.DEFAULT_SIZE,
                                                                                                                                86,
                                                                                                                                Short.MAX_VALUE)
                                                                                                                .addComponent(jTextField2)
                                                                                                                .addComponent(jTextField3)
                                                                                                                .addComponent(jTextField4))))
                                                                .addContainerGap(84, Short.MAX_VALUE)));

                layout.setVerticalGroup(
                                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                                .addGroup(layout.createSequentialGroup()
                                                                .addGap(27, 27, 27)
                                                                .addComponent(jLabel1)
                                                                .addGap(18, 18, 18)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                .addComponent(jLabel2)
                                                                                .addComponent(jTextField1))
                                                                .addGap(25, 25, 25)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                .addComponent(jLabel3)
                                                                                .addComponent(jTextField2))
                                                                .addGap(24, 24, 24)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                .addComponent(jLabel4)
                                                                                .addComponent(jTextField3))
                                                                .addGap(25, 25, 25)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                .addComponent(jLabel5)
                                                                                .addComponent(jTextField4))
                                                                .addGap(29, 29, 29)
                                                                .addGroup(layout.createParallelGroup(
                                                                                javax.swing.GroupLayout.Alignment.BASELINE)
                                                                                .addComponent(jButton1)
                                                                                .addComponent(jButton2))
                                                                .addContainerGap(33, Short.MAX_VALUE)));

                pack();
        }

        public static void main(String args[]) {

                java.awt.EventQueue.invokeLater(() -> {
                        new Add_new_Book().setVisible(true);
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