package com.mycompany.library_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import javax.swing.table.DefaultTableModel;

public class Search_Books extends javax.swing.JFrame {

    Connection conn;
    private String origin = "admin"; // default origin

    public Search_Books() {
        this("admin");
    }

    public Search_Books(String origin) {
        this.origin = origin;
        initComponents();
        setLocationRelativeTo(null);
        connectDatabase();
        loadBooks(); // Load all books when page opens
    }

    public void connectDatabase() {
        try {

            Class.forName("org.sqlite.JDBC");

            String url = "jdbc:sqlite:D:\\Library_project\\librarydb.db";

            conn = DriverManager.getConnection(url);

            System.out.println("Database Connected");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // LOAD ALL BOOKS
    public void loadBooks() {

        try {

            String sql = "SELECT * FROM Books";

            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery(sql);

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);

            while (rs.next()) {

                Object[] row = {
                        rs.getInt("Book_ID"),
                        rs.getString("Title"),
                        rs.getString("Author"),
                        rs.getString("Category"),
                        rs.getInt("Quantity")
                };

                model.addRow(row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // SEARCH BOOKS
    public void searchBooks() {

        String title = jTextField1.getText();
        String author = jTextField2.getText();

        try {

            String sql = "SELECT * FROM Books WHERE Title LIKE ? OR Author LIKE ?";

            PreparedStatement pst = conn.prepareStatement(sql);

            pst.setString(1, "%" + title + "%");
            pst.setString(2, "%" + author + "%");

            ResultSet rs = pst.executeQuery();

            DefaultTableModel model = (DefaultTableModel) jTable1.getModel();
            model.setRowCount(0);

            while (rs.next()) {

                Object[] row = {
                        rs.getInt("Book_ID"),
                        rs.getString("Title"),
                        rs.getString("Author"),
                        rs.getString("Category"),
                        rs.getInt("Quantity")
                };

                // insertRow(0) → searched result comes on top
                model.insertRow(0, row);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jTextField1 = new javax.swing.JTextField();
        jTextField2 = new javax.swing.JTextField();
        jButton1 = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jButton2 = new javax.swing.JButton();

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        jLabel1.setFont(new java.awt.Font("Segoe UI", 1, 18));
        jLabel1.setText("Search Books");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 3, 18));
        jLabel2.setText("   Title");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 3, 18));
        jLabel3.setText(" Author");

        jTextField1.setFont(new java.awt.Font("Segoe UI", 0, 14));
        jTextField2.setFont(new java.awt.Font("Segoe UI", 0, 14));

        jButton1.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton1.setText("Search");

        jButton1.addActionListener(evt -> searchBooks());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][] {},
                new String[] {
                        "BookID", "Title", "Author", "Category", "Quantity"
                }));
        jScrollPane2.setViewportView(jTable1);

        jButton2.setFont(new java.awt.Font("Segoe UI", 1, 14));
        jButton2.setText("Back");

        jButton2.addActionListener(evt -> goBack());

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);

        layout.setHorizontalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(158)
                                .addComponent(jLabel1))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(115)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jLabel2)
                                        .addComponent(jLabel3))
                                .addGap(74)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                        .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 94,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addComponent(jTextField2, javax.swing.GroupLayout.PREFERRED_SIZE, 94,
                                                javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(180)
                                .addComponent(jButton1))
                        .addGroup(layout.createSequentialGroup()
                                .addGap(27)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 384,
                                        javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addComponent(jButton2)
                                .addGap(189)));

        layout.setVerticalGroup(
                layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addGroup(layout.createSequentialGroup()
                                .addGap(22)
                                .addComponent(jLabel1)
                                .addGap(49)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel2)
                                        .addComponent(jTextField1))
                                .addGap(37)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                        .addComponent(jLabel3)
                                        .addComponent(jTextField2))
                                .addGap(18)
                                .addComponent(jButton1)
                                .addGap(18)
                                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 93,
                                        javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18)
                                .addComponent(jButton2)
                                .addContainerGap(91, Short.MAX_VALUE)));

        pack();
    }

    public void goBack() {

        if ("user".equalsIgnoreCase(origin)) {
            new User_Dashboard().setVisible(true);
        } else {
            new Admin_Dashboard().setVisible(true);
        }

        this.dispose();
    }

    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {
            new Search_Books().setVisible(true);
        });
    }

    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JTable jTable1;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JTextField jTextField2;
}