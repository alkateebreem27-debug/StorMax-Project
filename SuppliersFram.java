/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.mycompany.mavenproject19;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
public class SuppliersFram extends javax.swing.JFrame {
     private JTextField supplierIdField;
    private JTextField supplierNameField;
    private JTextField phoneField;
    private JTextField emailField;
    private JTextField addressField;

    private JTextField orderIdField;
    private JTextField orderDateField;
    private JTextField productField;
    private JTextField quantityField;
    private JTextField amountField;

    private JTextField searchField;
    private JComboBox<String> statusBox;

    private JTable table;
    private DefaultTableModel model;

    private final Color NAVY = new Color(20, 45, 85);
    private final Color BLUE = new Color(45, 110, 180);
    private final Color LIGHT = new Color(245, 248, 252);

    
   
    private void createScreen() {

        setTitle("StorMax - Suppliers & Purchase Orders");
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel main = new JPanel(new BorderLayout(15, 15));
        main.setBackground(LIGHT);
        main.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // HEADER
        JLabel title = new JLabel("Suppliers & Purchase Orders");
        title.setFont(new Font("Arial", Font.BOLD, 27));
        title.setForeground(NAVY);

        main.add(title, BorderLayout.NORTH);

        // CONTENT
        JPanel content = new JPanel(new BorderLayout(12, 12));
        content.setBackground(LIGHT);

        // SUPPLIER INFORMATION
        JPanel supplierPanel = new JPanel(
            new GridLayout(3, 4, 10, 10)
        );
        supplierPanel.setBackground(Color.WHITE);
        supplierPanel.setBorder(
            BorderFactory.createTitledBorder("Supplier Information")
        );

        supplierIdField = new JTextField();
        supplierNameField = new JTextField();
        phoneField = new JTextField();
        emailField = new JTextField();
        addressField = new JTextField();

        addField(supplierPanel, "Supplier ID:", supplierIdField);
        addField(supplierPanel, "Supplier Name:", supplierNameField);
        addField(supplierPanel, "Phone Number:", phoneField);
        addField(supplierPanel, "Email:", emailField);
        addField(supplierPanel, "Address:", addressField);

        supplierPanel.add(new JLabel(""));
        content.add(supplierPanel, BorderLayout.NORTH);

        // PURCHASE ORDER INFORMATION
        JPanel orderPanel = new JPanel(
            new GridLayout(3, 4, 10, 10)
        );
        orderPanel.setBackground(Color.WHITE);
        orderPanel.setBorder(
            BorderFactory.createTitledBorder("Purchase Order Information")
        );

        orderIdField = new JTextField();
        orderDateField = new JTextField();
        productField = new JTextField();
        quantityField = new JTextField();
        amountField = new JTextField();

        statusBox = new JComboBox<>(new String[] {
            "Pending",
            "Approved",
            "Received",
            "Cancelled"
        });

        addField(orderPanel, "Order ID:", orderIdField);
        addField(orderPanel, "Order Date:", orderDateField);
        addField(orderPanel, "Product Name:", productField);
        addField(orderPanel, "Quantity:", quantityField);
        addField(orderPanel, "Total Amount:", amountField);

        orderPanel.add(new JLabel("Order Status:"));
        orderPanel.add(statusBox);

        // SEARCH
        JPanel searchPanel = new JPanel(
            new FlowLayout(FlowLayout.LEFT)
        );
        searchPanel.setBackground(LIGHT);

        searchField = new JTextField(20);

        JButton searchButton = new JButton("Search");
        JButton showAllButton = new JButton("Show All");

        searchPanel.add(new JLabel("Search:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        // TABLE
        String[] columns = {
            "Supplier ID",
            "Supplier Name",
            "Phone",
            "Email",
            "Address",
            "Order ID",
            "Order Date",
            "Product",
            "Quantity",
            "Amount",
            "Status"
        };

        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        table = new JTable(model);
        table.setRowHeight(27);
        table.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        table.getTableHeader().setBackground(NAVY);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 12)
        );

        JScrollPane scroll = new JScrollPane(table);

        JPanel tablePanel = new JPanel(new BorderLayout(5, 5));
        tablePanel.setBackground(LIGHT);
        tablePanel.add(searchPanel, BorderLayout.NORTH);
        tablePanel.add(scroll, BorderLayout.CENTER);

        // FORM CENTER
        JPanel upperPanel = new JPanel(new GridLayout(2, 1, 10, 10));
        upperPanel.setBackground(LIGHT);
        upperPanel.add(supplierPanel);
        upperPanel.add(orderPanel);

        JPanel center = new JPanel(new BorderLayout(10, 10));
        center.setBackground(LIGHT);
        center.add(upperPanel, BorderLayout.NORTH);
        center.add(tablePanel, BorderLayout.CENTER);

        // BUTTONS
        JPanel buttons = new JPanel(
            new FlowLayout(FlowLayout.CENTER, 12, 10)
        );
        buttons.setBackground(LIGHT);

        JButton addButton = new JButton("Add");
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

        center.add(buttons, BorderLayout.SOUTH);

        content.add(center, BorderLayout.CENTER);
        main.add(content, BorderLayout.CENTER);

        setContentPane(main);

        // ACTIONS
        addButton.addActionListener(e -> addOrder());
        updateButton.addActionListener(e -> updateOrder());
        deleteButton.addActionListener(e -> deleteOrder());
        clearButton.addActionListener(e -> clearFields());

        searchButton.addActionListener(e -> searchOrders());
        showAllButton.addActionListener(e -> showAllOrders());

        table.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                loadSelectedOrder();
            }
        });
    }

    // ADD FIELD
    private void addField(
        JPanel panel, String label, JTextField field
    ) {
        panel.add(new JLabel(label));
        panel.add(field);
    }

    // BUTTON DESIGN
    private void styleButton(JButton button, Color color) {
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setPreferredSize(new Dimension(120, 35));
    }

    // READ AND VALIDATE DATA
    private Object[] getFormData() {

        String supplierId = supplierIdField.getText().trim();
        String supplierName = supplierNameField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String address = addressField.getText().trim();

        String orderId = orderIdField.getText().trim();
        String date = orderDateField.getText().trim();
        String product = productField.getText().trim();
        String quantity = quantityField.getText().trim();
        String amount = amountField.getText().trim();

        String status = statusBox.getSelectedItem().toString();

        if (supplierId.isEmpty() || supplierName.isEmpty()
            || phone.isEmpty() || email.isEmpty()
            || address.isEmpty() || orderId.isEmpty()
            || date.isEmpty() || product.isEmpty()
            || quantity.isEmpty() || amount.isEmpty()) {

            JOptionPane.showMessageDialog(
                this, "Please fill in all fields."
            );
            return null;
        }

        if (!email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$")) {
            JOptionPane.showMessageDialog(
                this, "Please enter a valid email."
            );
            return null;
        }

        try {
            int q = Integer.parseInt(quantity);
            double a = Double.parseDouble(amount);

            if (q <= 0 || a < 0) {
                JOptionPane.showMessageDialog(
                    this,
                    "Quantity must be positive and amount cannot be negative."
                );
                return null;
            }

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(
                this, "Quantity and amount must be valid numbers."
            );
            return null;
        }

        return new Object[] {
            supplierId,
            supplierName,
            phone,
            email,
            address,
            orderId,
            date,
            product,
            quantity,
            amount,
            status
        };
    }

    // ADD ORDER
    private void addOrder() {

        Object[] data = getFormData();

        if (data == null) {
            return;
        }

        for (int i = 0; i < model.getRowCount(); i++) {
            boolean sameOrder = model.getValueAt(i, 5)
                .toString().equalsIgnoreCase(data[5].toString());

            if (sameOrder) {
                JOptionPane.showMessageDialog(
                    this, "Order ID already exists!"
                );
                return;
            }
        }

        model.addRow(data);

        JOptionPane.showMessageDialog(
            this, "Purchase order added successfully!"
        );

        clearFields();
    }

    // UPDATE ORDER
    private void updateOrder() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                this, "Please select an order first."
            );
            return;
        }

        Object[] data = getFormData();

        if (data == null) {
            return;
        }

        for (int i = 0; i < model.getRowCount(); i++) {
            if (i != row &&
                model.getValueAt(i, 5).toString()
                    .equalsIgnoreCase(data[5].toString())) {

                JOptionPane.showMessageDialog(
                    this, "Order ID already exists!"
                );
                return;
            }
        }

        for (int col = 0; col < data.length; col++) {
            model.setValueAt(data[col], row, col);
        }

        JOptionPane.showMessageDialog(
            this, "Order updated successfully!"
        );

        clearFields();
    }

    // DELETE ORDER
    private void deleteOrder() {

        int row = table.getSelectedRow();

        if (row == -1) {
            JOptionPane.showMessageDialog(
                this, "Please select an order first."
            );
            return;
        }

        int choice = JOptionPane.showConfirmDialog(
            this,
            "Are you sure you want to delete this order?",
            "Confirm Delete",
            JOptionPane.YES_NO_OPTION
        );

        if (choice == JOptionPane.YES_OPTION) {
            model.removeRow(row);
            clearFields();

            JOptionPane.showMessageDialog(
                this, "Order deleted successfully!"
            );
        }
    }

    // CLEAR FIELDS
    private void clearFields() {

        supplierIdField.setText("");
        supplierNameField.setText("");
        phoneField.setText("");
        emailField.setText("");
        addressField.setText("");

        orderIdField.setText("");
        orderDateField.setText("");
        productField.setText("");
        quantityField.setText("");
        amountField.setText("");

        statusBox.setSelectedIndex(0);
        table.clearSelection();
    }

    // LOAD SELECTED ORDER
    private void loadSelectedOrder() {

        int row = table.getSelectedRow();

        if (row == -1) {
            return;
        }

        supplierIdField.setText(model.getValueAt(row, 0).toString());
        supplierNameField.setText(model.getValueAt(row, 1).toString());
        phoneField.setText(model.getValueAt(row, 2).toString());
        emailField.setText(model.getValueAt(row, 3).toString());
        addressField.setText(model.getValueAt(row, 4).toString());

        orderIdField.setText(model.getValueAt(row, 5).toString());
        orderDateField.setText(model.getValueAt(row, 6).toString());
        productField.setText(model.getValueAt(row, 7).toString());
        quantityField.setText(model.getValueAt(row, 8).toString());
        amountField.setText(model.getValueAt(row, 9).toString());

        statusBox.setSelectedItem(
            model.getValueAt(row, 10).toString()
        );
    }

    // SEARCH
    private void searchOrders() {

        String search = searchField.getText().trim().toLowerCase();

        if (search.isEmpty()) {
            showAllOrders();
            return;
        }

        table.clearSelection();

        for (int i = 0; i < model.getRowCount(); i++) {
            boolean found = false;

            for (int j = 0; j < model.getColumnCount(); j++) {
                String value = model.getValueAt(i, j)
                    .toString().toLowerCase();

                if (value.contains(search)) {
                    found = true;
                    break;
                }
            }

            if (found) {
                table.setRowSelectionInterval(i, i);
                table.scrollRectToVisible(
                    table.getCellRect(i, 0, true)
                );
                return;
            }
        }

        JOptionPane.showMessageDialog(
            this, "No matching order found."
        );
    }

    // SHOW ALL
    private void showAllOrders() {
        searchField.setText("");
        table.clearSelection();
    }
    public SuppliersFram() {
    createScreen();
    
}

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(SuppliersFram.class.getName());

    /**
     * Creates new form SuppliersFram
   

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("windos")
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
        java.awt.EventQueue.invokeLater(() -> new SuppliersFram().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
