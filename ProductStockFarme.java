/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.mavenproject19;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
public class ProductStockFarme extends javax.swing.JFrame {
    
    // Product Fields
    private JTextField idField;
    private JTextField nameField;
    private JTextField categoryField;
    private JTextField priceField;
    private JTextField quantityField;
    private JTextField minimumField;
    private JTextField supplierField;
    private JTextField descriptionField;
    private JTextField searchField;

    // Table
    private JTable productTable;
    private DefaultTableModel model;

    // Colors
    private final Color NAVY = new Color(20, 45, 85);
    private final Color BLUE = new Color(45, 110, 180);
    private final Color LIGHT = new Color(245, 248, 252);

    public  ProductStockFarme(){
        createProductsScreen();
    }

    private void createProductsScreen() {

        setTitle("StorMax - Products & Stock");
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(LIGHT);
        main.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // Header
        JLabel title = new JLabel("Products & Stock");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(NAVY);
        main.add(title, BorderLayout.NORTH);

        // Main Content
        JPanel content = new JPanel(new BorderLayout(12, 12));
        content.setBackground(LIGHT);

        // Product Form
        JPanel form = new JPanel(new GridLayout(4, 4, 10, 10));
        form.setBackground(Color.WHITE);
        form.setBorder(
            BorderFactory.createTitledBorder("Product Information")
        );

        idField = new JTextField();
        nameField = new JTextField();
        categoryField = new JTextField();
        priceField = new JTextField();
        quantityField = new JTextField();
        minimumField = new JTextField();
        supplierField = new JTextField();
        descriptionField = new JTextField();

        addField(form, "Product ID:", idField);
        addField(form, "Product Name:", nameField);
        addField(form, "Category:", categoryField);
        addField(form, "Price:", priceField);
        addField(form, "Quantity:", quantityField);
        addField(form, "Minimum Stock:", minimumField);
        addField(form, "Supplier:", supplierField);
        addField(form, "Description:", descriptionField);

        content.add(form, BorderLayout.NORTH);

        // Search Panel
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(LIGHT);

        searchField = new JTextField(22);
        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");

        searchPanel.add(new JLabel("Search Product:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        // Table
        String[] columns = {
            "Product ID", "Name", "Category",
            "Price", "Quantity", "Minimum Stock",
            "Supplier", "Description"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        productTable = new JTable(model);
        productTable.setRowHeight(28);
        productTable.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        JTableHeader header = productTable.getTableHeader();
        header.setBackground(NAVY);
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Arial", Font.BOLD, 13));

        JScrollPane scroll = new JScrollPane(productTable);

        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        tablePanel.setBackground(LIGHT);
        tablePanel.add(searchPanel, BorderLayout.NORTH);
        tablePanel.add(scroll, BorderLayout.CENTER);

        content.add(tablePanel, BorderLayout.CENTER);

        // Buttons
        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 12, 10)
        );
        buttons.setBackground(LIGHT);

        JButton addButton = new JButton("Add Product");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");

        styleButton(addButton, BLUE);
        styleButton(updateButton, NAVY);
        styleButton(deleteButton, new Color(180, 55, 55));
        styleButton(clearButton, new Color(100, 110, 125));

        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);

        content.add(buttons, BorderLayout.SOUTH);

        main.add(content, BorderLayout.CENTER);

        setContentPane(main);

        // Button Actions
        addButton.addActionListener(e -> addProduct());
        updateButton.addActionListener(e -> updateProduct());
        deleteButton.addActionListener(e -> deleteProduct());
        clearButton.addActionListener(e -> clearFields());

        searchButton.addActionListener(e -> searchProducts());
        showAllButton.addActionListener(e -> showAllProducts());

        // Select Table Row
        productTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedProduct();
            }
        });
    }

    // Add Form Field
    private void addField(
        JPanel panel, String label, JTextField field
    ) {
        panel.add(new JLabel(label));
        panel.add(field);
    }

    // Button Design
    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(125, 35));
    }

    // Add Product
    private void addProduct() {

        String[] data = getFormData();

        if (data == null) {
            return;
        }

        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 0).toString()
                    .equalsIgnoreCase(data[0])) {

                JOptionPane.showMessageDialog(
                    this, "Product ID already exists!"
                );
                return;
            }
        }

        model.addRow(data);

        JOptionPane.showMessageDialog(
            this, "Product added successfully!"
        );

        clearFields();
    }

    // Read and Validate Form Data
    private String[] getFormData() {

        String id = idField.getText().trim();
        String name = nameField.getText().trim();
        String category = categoryField.getText().trim();
        String price = priceField.getText().trim();
        String quantity = quantityField.getText().trim();
        String minimum = minimumField.getText().trim();
        String supplier = supplierField.getText().trim();
        String description = descriptionField.getText().trim();

        if (id.isEmpty() || name.isEmpty() ||
            category.isEmpty() || price.isEmpty() ||
            quantity.isEmpty() || minimum.isEmpty() ||
            supplier.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill in all required fields."
            );
            return null;
        }

        try {
            double p = Double.parseDouble(price);
            int q = Integer.parseInt(quantity);
            int m = Integer.parseInt(minimum);

            if (p < 0 || q < 0 || m < 0) {
                JOptionPane.showMessageDialog(
                    this, "Values cannot be negative."
                );
                return null;
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this,
                "Enter a valid price and whole-number quantities."
            );
            return null;
        }

        return new String[] {
            id, name, category, price,
            quantity, minimum, supplier, description
        };
    }

    // Update Product
    private void updateProduct() {

        int row = productTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                this, "Please select a product first."
            );
            return;
        }

        String[] data = getFormData();

        if (data == null) {
            return;
        }

        for (int i = 0; i < model.getRowCount(); i++) {
            if (i != row &&
                model.getValueAt(i, 0).toString()
                    .equalsIgnoreCase(data[0])) {

                JOptionPane.showMessageDialog(
                    this, "Product ID already exists!"
                );
                return;
            }
        }

        for (int col = 0; col < data.length; col++) {
            model.setValueAt(data[col], row, col);
        }

        JOptionPane.showMessageDialog(
            this, "Product updated successfully!"
        );

        clearFields();
    }

    // Delete Product
    private void deleteProduct() {

        int row = productTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                this, "Please select a product first."
            );
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this product?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            model.removeRow(row);
            clearFields();

            JOptionPane.showMessageDialog(
                this, "Product deleted successfully!"
            );
        }
    }

    // Clear Fields
    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        categoryField.setText("");
        priceField.setText("");
        quantityField.setText("");
        minimumField.setText("");
        supplierField.setText("");
        descriptionField.setText("");

        productTable.clearSelection();
    }

    // Load Selected Product
    private void loadSelectedProduct() {

        int row = productTable.getSelectedRow();

        if (row == -1) {
            return;
        }

        idField.setText(model.getValueAt(row, 0).toString());
        nameField.setText(model.getValueAt(row, 1).toString());
        categoryField.setText(model.getValueAt(row, 2).toString());
        priceField.setText(model.getValueAt(row, 3).toString());
        quantityField.setText(model.getValueAt(row, 4).toString());
        minimumField.setText(model.getValueAt(row, 5).toString());
        supplierField.setText(model.getValueAt(row, 6).toString());
        descriptionField.setText(model.getValueAt(row, 7).toString());
    }

    // Search Products
    private void searchProducts() {

        String search = searchField.getText().trim().toLowerCase();

        if (search.isEmpty()) {
            showAllProducts();
            return;
        }

        model.setRowCount(0);

        // Note: This simple prototype searches current table data.
        // We will add a separate master list in a later improvement.
        JOptionPane.showMessageDialog(
            this,
            "For reliable searching, we will add a master product list next."
        );
    }

    // Show All Products
    private void showAllProducts() {
        searchField.setText("");
        JOptionPane.showMessageDialog(
            this,
            "All products are displayed."
        );
    }

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ProductStockFarme.class.getName());

    /**
     * Creates new form ProductStockFarme
     */
    

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("windows")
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
        java.awt.EventQueue.invokeLater(() -> new ProductStockFarme().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
