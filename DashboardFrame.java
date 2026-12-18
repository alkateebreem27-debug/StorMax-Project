/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.mavenproject19;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
/**
 *
 * @author mac-pc
 */
public class DashboardFrame extends javax.swing.JFrame {
     public DashboardFrame() {
        createDashboard();
    }

    private void createDashboard() {

        setTitle("StorMax - Inventory Management System");
        setSize(1150, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(new Color(245, 248, 252));

        // SIDEBAR
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(210, 0));
        sidebar.setBackground(new Color(20, 45, 85));
        sidebar.setLayout(new GridLayout(9, 1, 5, 5));

        JLabel logo = new JLabel("   StorMax");
        logo.setForeground(Color.WHITE);
        logo.setFont(new Font("Arial", Font.BOLD, 25));
        sidebar.add(logo);
         
        JButton dashboardBtn = createButton("Dashboard");
        JButton productsBtn = createButton("Products & Stock");
      
        
        JButton suppliersBtn = createButton("Suppliers & Orders");
      
        JButton logoutBtn = createButton("Logout");
         JButton stockBtn = createButton("Product Stock");

        sidebar.add(dashboardBtn);
        sidebar.add(productsBtn);
        sidebar.add(suppliersBtn);
       
         sidebar.add(stockBtn);
        sidebar.add(new JLabel(""));
        sidebar.add(new JLabel(""));
        sidebar.add(logoutBtn);

        main.add(sidebar, BorderLayout.WEST);

        // CONTENT
        JPanel content = new JPanel(new BorderLayout(15, 15));
        content.setBackground(new Color(245, 248, 252));
        content.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Dashboard Overview");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(new Color(20, 55, 100));

        content.add(title, BorderLayout.NORTH);

        // STATISTICS
        JPanel statistics = new JPanel(new GridLayout(2, 4, 12, 12));
        statistics.setBackground(new Color(245, 248, 252));

        statistics.add(createCard("Total Products", "250"));
        statistics.add(createCard("Available Stock", "1,250"));
        statistics.add(createCard("Low Stock Items", "12"));
        statistics.add(createCard("Out of Stock", "5"));

        statistics.add(createCard("Total Suppliers", "35"));
        statistics.add(createCard("Pending Orders", "8"));
        statistics.add(createCard("Today's Sales", "45"));
        statistics.add(createCard("Total Revenue", "$15,500"));

        // TABLES
        JPanel tables = new JPanel(new GridLayout(1, 2, 15, 15));
        tables.setBackground(new Color(245, 248, 252));

        String[] salesColumns = {
            "Invoice ID", "Customer", "Amount"
        };

        Object[][] salesData = {
            {"INV001", "Ahmad", "$250"},
            {"INV002", "Sara", "$180"},
            {"INV003", "Omar", "$320"},
            {"INV004", "Lina", "$150"}
        };

        JTable salesTable = new JTable(
            new DefaultTableModel(salesData, salesColumns)
        );

        JPanel salesPanel = new JPanel(new BorderLayout());
        salesPanel.setBackground(Color.WHITE);
        salesPanel.setBorder(
            BorderFactory.createTitledBorder("Recent Sales")
        );
        salesPanel.add(new JScrollPane(salesTable));

        String[] stockColumns = {
            "Product", "Quantity", "Status"
        };

        Object[][] stockData = {
            {"Keyboard", 3, "Low Stock"},
            {"Mouse", 2, "Low Stock"},
            {"Monitor", 0, "Out of Stock"},
            {"Printer", 4, "Low Stock"}
        };

        JTable stockTable = new JTable(
            new DefaultTableModel(stockData, stockColumns)
        );

        JPanel stockPanel = new JPanel(new BorderLayout());
        stockPanel.setBackground(Color.WHITE);
        stockPanel.setBorder(
            BorderFactory.createTitledBorder("Low Stock Alerts")
        );
        stockPanel.add(new JScrollPane(stockTable));

        tables.add(salesPanel);
        tables.add(stockPanel);

        // CENTER AREA
        JPanel center = new JPanel(new BorderLayout(15, 15));
        center.setBackground(new Color(245, 248, 252));
        center.add(statistics, BorderLayout.NORTH);
        center.add(tables, BorderLayout.CENTER);

        content.add(center, BorderLayout.CENTER);

        main.add(content, BorderLayout.CENTER);

        setContentPane(main);

        // NAVIGATION
        productsBtn.addActionListener(e -> {
            new ProductsFrame().setVisible(true);
        });
        stockBtn.addActionListener(e ->{
            new  ProductStockFarme().setVisible(true);
        });


        logoutBtn.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        suppliersBtn.addActionListener(e-> { 
            new SuppliersFram().setVisible(true);
        });
    }

    private JButton createButton(String text) {

        JButton button = new JButton(text);
        button.setForeground(Color.WHITE);
        button.setBackground(new Color(35, 65, 110));
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);

        return button;
    }

    private JPanel createCard(String name, String value) {

        JPanel card = new JPanel(new GridLayout(2, 1, 5, 5));
        card.setBackground(Color.WHITE);
        card.setBorder(
            BorderFactory.createLineBorder(
                new Color(200, 215, 235), 2
            )
        );

        JLabel nameLabel = new JLabel(name, SwingConstants.CENTER);
        nameLabel.setFont(new Font("Arial", Font.BOLD, 15));

        JLabel valueLabel = new JLabel(value, SwingConstants.CENTER);
        valueLabel.setFont(new Font("Arial", Font.BOLD, 24));
        valueLabel.setForeground(new Color(30, 100, 180));

        card.add(nameLabel);
        card.add(valueLabel);

        return card;
    }
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DashboardFrame.class.getName());

    /**
     * Creates new form DashboardFrame
     */

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("Windows")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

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
        java.awt.EventQueue.invokeLater(() -> new DashboardFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
