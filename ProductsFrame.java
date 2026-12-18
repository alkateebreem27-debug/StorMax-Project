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
public class ProductsFrame extends javax.swing.JFrame {
    
    
   


    private JTextField idField, nameField, barcodeField;
    private JTextField categoryField, brandField, quantityField;
    private JTextField minStockField, priceField, costField;
    private JTextField supplierField, locationField, expiryField;
    private JTextField searchField;

    private JTextArea descriptionArea;
    private JComboBox<String> statusBox;

    private JTable productsTable;
    private DefaultTableModel model;

    public ProductsFrame() {
        createProductsScreen();
    }

    private void createProductsScreen() {

        setTitle("StorMax - Products & Stock");
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(10, 10));
        main.setBackground(new Color(245, 248, 252));
        main.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel title = new JLabel("Products & Stock Management");
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(20, 55, 100));

        main.add(title, BorderLayout.NORTH);

        // PRODUCT INFORMATION
        JPanel form = new JPanel(new GridLayout(0, 4, 8, 8));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createTitledBorder(
                "Product Information"));

        idField = new JTextField();
        nameField = new JTextField();
        barcodeField = new JTextField();
        categoryField = new JTextField();
        brandField = new JTextField();
        quantityField = new JTextField();
        minStockField = new JTextField();
        priceField = new JTextField();
        costField = new JTextField();
        supplierField = new JTextField();
        locationField = new JTextField();
        expiryField = new JTextField();

        descriptionArea = new JTextArea(2, 15);
        statusBox = new JComboBox<>(new String[]{
            "Available", "Discontinued", "Out of Stock"
        });

        addField(form, "Product ID:", idField);
        addField(form, "Product Name:", nameField);
        addField(form, "Barcode:", barcodeField);
        addField(form, "Category:", categoryField);
        addField(form, "Brand:", brandField);
        addField(form, "Quantity:", quantityField);
        addField(form, "Minimum Stock:", minStockField);
        addField(form, "Unit Price:", priceField);
        addField(form, "Cost Price:", costField);
        addField(form, "Supplier:", supplierField);
        addField(form, "Warehouse Location:", locationField);
        addField(form, "Expiry Date:", expiryField);
        addField(form, "Product Status:", statusBox);

        form.add(new JLabel("Description:"));
        form.add(new JScrollPane(descriptionArea));
        form.add(new JLabel(""));
        form.add(new JLabel(""));

        // BUTTONS
        JPanel buttons = new JPanel(new FlowLayout());
        buttons.setBackground(new Color(245, 248, 252));

        JButton addButton = new JButton("Add Product");
        JButton updateButton = new JButton("Update");
        JButton deleteButton = new JButton("Delete");
        JButton clearButton = new JButton("Clear");
        JButton searchButton = new JButton("Search");
        JButton refreshButton = new JButton("Refresh");

        buttons.add(addButton);
        buttons.add(updateButton);
        buttons.add(deleteButton);
        buttons.add(clearButton);
        buttons.add(searchButton);
        buttons.add(refreshButton);

        // SEARCH
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        searchPanel.setBackground(new Color(245, 248, 252));

        searchField = new JTextField(20);
        searchPanel.add(new JLabel("Search Product:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);

        // TABLE
        String[] columns = {
            "Product ID", "Product Name", "Barcode",
            "Category", "Brand", "Quantity",
            "Min Stock", "Unit Price", "Cost Price",
            "Supplier", "Location", "Expiry Date", "Status"
        };

        model = new DefaultTableModel(columns, 0);
        productsTable = new JTable(model);
        productsTable.setRowHeight(25);

        JScrollPane tableScroll = new JScrollPane(productsTable);
        tableScroll.setBorder(BorderFactory.createTitledBorder(
                "Products List"));

        // CENTER
        JPanel top = new JPanel(new BorderLayout(8, 8));
        top.setBackground(new Color(245, 248, 252));
        top.add(form, BorderLayout.CENTER);
        top.add(buttons, BorderLayout.SOUTH);

        JPanel center = new JPanel(new BorderLayout(8, 8));
        center.setBackground(new Color(245, 248, 252));
        center.add(top, BorderLayout.NORTH);
        center.add(searchPanel, BorderLayout.CENTER);
        center.add(tableScroll, BorderLayout.SOUTH);

        main.add(center, BorderLayout.CENTER);

        setContentPane(main);

        // ADD PRODUCT
        addButton.addActionListener(e -> addProduct());

        // UPDATE PRODUCT
        updateButton.addActionListener(e -> updateProduct());

        // DELETE PRODUCT
        deleteButton.addActionListener(e -> deleteProduct());

        // CLEAR FIELDS
        clearButton.addActionListener(e -> clearFields());

        // SEARCH PRODUCT
        searchButton.addActionListener(e -> searchProduct());

        // REFRESH TABLE
        refreshButton.addActionListener(e -> {
            searchField.setText("");
            productsTable.clearSelection();
            model.setRowCount(0);
        });

        // SELECT TABLE ROW
        productsTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()
                    && productsTable.getSelectedRow() != -1) {
                fillFields(productsTable.getSelectedRow());
            }
        });
    }

    private void addField(JPanel panel, String label, Component field) {
        panel.add(new JLabel(label));
        panel.add(field);
    }

    private void addProduct() {

        if (idField.getText().trim().isEmpty()
                || nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Product ID and Product Name are required.");
            return;
        }

        if (findProduct(idField.getText().trim()) != -1) {
            JOptionPane.showMessageDialog(this,
                    "Product ID already exists.");
            return;
        }

        if (!validNumbers()) {
            return;
        }

        Object[] row = getProductData();
        model.addRow(row);

        JOptionPane.showMessageDialog(this,
                "Product added successfully.");

        clearFields();
    }

    private Object[] getProductData() {

        return new Object[]{
            idField.getText(),
            nameField.getText(),
            barcodeField.getText(),
            categoryField.getText(),
            brandField.getText(),
            quantityField.getText(),
            minStockField.getText(),
            priceField.getText(),
            costField.getText(),
            supplierField.getText(),
            locationField.getText(),
            expiryField.getText(),
            statusBox.getSelectedItem()
        };
    }

    private boolean validNumbers() {

        try {
            int quantity = Integer.parseInt(quantityField.getText());
            int minimum = Integer.parseInt(minStockField.getText());
            double price = Double.parseDouble(priceField.getText());
            double cost = Double.parseDouble(costField.getText());

            if (quantity < 0 || minimum < 0 || price < 0 || cost < 0) {
                throw new NumberFormatException();
            }

            return true;

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this,
                    "Enter valid non-negative numbers for quantity and prices.");
            return false;
        }
    }

    private int findProduct(String id) {

        for (int i = 0; i < model.getRowCount(); i++) {
            if (model.getValueAt(i, 0).toString().equalsIgnoreCase(id)) {
                return i;
            }
        }

        return -1;
    }

    private void updateProduct() {

        int row = productsTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a product first.");
            return;
        }

        if (idField.getText().trim().isEmpty()
                || nameField.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Product ID and Product Name are required.");
            return;
        }

        int existing = findProduct(idField.getText().trim());

        if (existing != -1 && existing != row) {
            JOptionPane.showMessageDialog(this,
                    "Product ID already exists.");
            return;
        }

        if (!validNumbers()) {
            return;
        }

        Object[] data = getProductData();

        for (int i = 0; i < data.length; i++) {
            model.setValueAt(data[i], row, i);
        }

        JOptionPane.showMessageDialog(this,
                "Product updated successfully.");

        clearFields();
    }

    private void deleteProduct() {

        int row = productsTable.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a product.");
            return;
        }

        model.removeRow(row);
        clearFields();

        JOptionPane.showMessageDialog(this,
                "Product deleted successfully.");
    }

    private void searchProduct() {

        String search = searchField.getText().trim();

        if (search.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Enter Product ID or Product Name.");
            return;
        }

        for (int i = 0; i < model.getRowCount(); i++) {

            String id = model.getValueAt(i, 0).toString();
            String name = model.getValueAt(i, 1).toString();

            if (id.equalsIgnoreCase(search)
                    || name.toLowerCase().contains(search.toLowerCase())) {

                productsTable.setRowSelectionInterval(i, i);
                productsTable.scrollRectToVisible(
                        productsTable.getCellRect(i, 0, true));
                return;
            }
        }

        JOptionPane.showMessageDialog(this,
                "Product not found.");
    }

    private void fillFields(int row) {

        idField.setText(model.getValueAt(row, 0).toString());
        nameField.setText(model.getValueAt(row, 1).toString());
        barcodeField.setText(model.getValueAt(row, 2).toString());
        categoryField.setText(model.getValueAt(row, 3).toString());
        brandField.setText(model.getValueAt(row, 4).toString());
        quantityField.setText(model.getValueAt(row, 5).toString());
        minStockField.setText(model.getValueAt(row, 6).toString());
        priceField.setText(model.getValueAt(row, 7).toString());
        costField.setText(model.getValueAt(row, 8).toString());
        supplierField.setText(model.getValueAt(row, 9).toString());
        locationField.setText(model.getValueAt(row, 10).toString());
        expiryField.setText(model.getValueAt(row, 11).toString());
        statusBox.setSelectedItem(model.getValueAt(row, 12));
    }

    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        barcodeField.setText("");
        categoryField.setText("");
        brandField.setText("");
        quantityField.setText("");
        minStockField.setText("");
        priceField.setText("");
        costField.setText("");
        supplierField.setText("");
        locationField.setText("");
        expiryField.setText("");
        descriptionArea.setText("");
        statusBox.setSelectedIndex(0);

        productsTable.clearSelection();
    }

        
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(ProductsFrame.class.getName());

    /**
     * Creates new form ProductsFrame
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
        java.awt.EventQueue.invokeLater(() -> new ProductsFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
