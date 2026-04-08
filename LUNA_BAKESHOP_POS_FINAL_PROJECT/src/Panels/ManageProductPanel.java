package Panels;

import Model.Product;
import Manager.ProductManager;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.File;

public class ManageProductPanel extends JPanel {
    private ProductManager productManager;
    private JTable table;
    private DefaultTableModel tableModel;
    private String currentImagePath = "";

    private String[] productTypes = {"Cakes", "Muffins", "Pastries", "Bread", "Cookies", "Coffee", "Ice Cream"};

    // Colors
    private final Color DARK_BROWN = new Color(74, 61, 45);//dark muted orange
    private final Color CREAM = new Color(245, 220, 160);//light vivid orange
    private final Color MATCHA_GREEN = new Color(139, 69, 19);//dark orange
    private final Color BEIGE = new Color(248, 230, 182);//light vivid orange
    private final Color LIGHT_CREAM = new Color(255, 248, 225);//very light vivid yellow


    private CashierPanel cashierPanel;

    public ManageProductPanel(ProductManager pm){
        this.productManager = pm;
        setLayout(new BorderLayout());
        setBackground(BEIGE);
        initializeComponents();
    }

    public void setCashierPanel(CashierPanel cashierPanel) {
        this.cashierPanel = cashierPanel;
    }

    private void initializeComponents() {
        // Title
        JLabel title = new JLabel("Product Management");
        title.setFont(new Font("Verdana", Font.BOLD, 18));
        title.setForeground(DARK_BROWN);
        title.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        // Main panel with table and form
        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT);
        splitPane.setDividerLocation(600);
        splitPane.setDividerSize(3);
        splitPane.setBackground(BEIGE);

        // Left - Table
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(BEIGE);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        String[] cols = {"Name", "Price", "Type", "Quantity", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };
        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(30);
        table.getTableHeader().setBackground(DARK_BROWN);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        table.setSelectionBackground(MATCHA_GREEN);
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(new Color(200, 200, 200));
        
        setupTableRowRenderer();

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(DARK_BROWN, 1));
        tablePanel.add(scroll, BorderLayout.CENTER);
        splitPane.setLeftComponent(tablePanel);

        // Right - Form Panel
        JPanel formContainer = new JPanel(new BorderLayout());
        formContainer.setBackground(BEIGE);
        formContainer.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBackground(LIGHT_CREAM);
        formPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DARK_BROWN, 2),
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(8, 8, 8, 8);

        // Form Title
        JLabel formTitle = new JLabel("Add New Product");
        formTitle.setFont(new Font("Verdana", Font.BOLD, 16));
        formTitle.setForeground(DARK_BROWN);
        formTitle.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 20, 0);
        formPanel.add(formTitle, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(8, 8, 8, 8);

        // Product Name
        JLabel nameLabel = new JLabel("Product Name:");
        nameLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        nameLabel.setForeground(DARK_BROWN);
        gbc.gridx = 0;
        gbc.gridy = 1;
        formPanel.add(nameLabel, gbc);
        
       
        JTextField nameField = new JTextField();
        nameField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        nameField.setPreferredSize(new Dimension(200, 30));
        gbc.gridx = 1;
        gbc.gridy = 1;
        formPanel.add(nameField, gbc);

        // Price
        JLabel priceLabel = new JLabel("Price (₱):");
        priceLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        priceLabel.setForeground(DARK_BROWN);
        gbc.gridx = 0;
        gbc.gridy = 2;
        formPanel.add(priceLabel, gbc);

        JTextField priceField = new JTextField();
        priceField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        priceField.setPreferredSize(new Dimension(200, 30));
        gbc.gridx = 1;
        gbc.gridy = 2;
        formPanel.add(priceField, gbc);

        // Type
        JLabel typeLabel = new JLabel("Type:");
        typeLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        typeLabel.setForeground(DARK_BROWN);
        gbc.gridx = 0;
        gbc.gridy = 3;
        formPanel.add(typeLabel, gbc);

        JComboBox<String> typeCombo = new JComboBox<>(productTypes);
        typeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        typeCombo.setBackground(Color.WHITE);
        typeCombo.setPreferredSize(new Dimension(200, 30));
        gbc.gridx = 1;
        gbc.gridy = 3;
        formPanel.add(typeCombo, gbc);

        // Quantity
        JLabel qtyLabel = new JLabel("Stock Quantity:");
        qtyLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        qtyLabel.setForeground(DARK_BROWN);
        gbc.gridx = 0;
        gbc.gridy = 4;
        formPanel.add(qtyLabel, gbc);

        JTextField qtyField = new JTextField();
        qtyField.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        qtyField.setPreferredSize(new Dimension(200, 30));
        gbc.gridx = 1;
        gbc.gridy = 4;
        formPanel.add(qtyField, gbc);

        // Image
        JLabel imageLabel = new JLabel("Product Image:");
        imageLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        imageLabel.setForeground(DARK_BROWN);
        gbc.gridx = 0;
        gbc.gridy = 5;
        formPanel.add(imageLabel, gbc);

        JPanel imagePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        imagePanel.setBackground(LIGHT_CREAM);
        JButton browseBtn = createSmallButton("Browse", DARK_BROWN);
        JLabel imageNameLabel = new JLabel("No image selected");
        imageNameLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        imageNameLabel.setForeground(DARK_BROWN);
        imagePanel.add(browseBtn);
        imagePanel.add(imageNameLabel);
        gbc.gridx = 1;
        gbc.gridy = 5;
        formPanel.add(imagePanel, gbc);

        // Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        buttonPanel.setBackground(LIGHT_CREAM);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        JButton addBtn = createFormButton("Add Product", MATCHA_GREEN);
        JButton clearBtn = createFormButton("Clear", DARK_BROWN);

        buttonPanel.add(addBtn);
        buttonPanel.add(clearBtn);


        gbc.gridx = 0;
        gbc.gridy = 6;
        gbc.gridwidth = 2;
        formPanel.add(buttonPanel, gbc);

        // Browse button action
        browseBtn.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Select Product Image");
            fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                    "Image Files", "jpg", "jpeg", "png", "gif", "bmp"));

            if (fileChooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION) {
                currentImagePath = fileChooser.getSelectedFile().getAbsolutePath();
                String fileName = fileChooser.getSelectedFile().getName();
                imageNameLabel.setText(fileName.length() > 20 ? fileName.substring(0, 17) + "..." : fileName);
                imageNameLabel.setToolTipText(currentImagePath);
            }
        });

        // Add button action
        addBtn.addActionListener(e -> {
            try {
                String name = nameField.getText().trim();
                double price = Double.parseDouble(priceField.getText());
                String type = typeCombo.getSelectedItem().toString();
                double hqty = Double.parseDouble(qtyField.getText());
                int quantity = (int) hqty;

                if (name.isEmpty() || price <= 0 || quantity < 0 || qtyField.getText().toLowerCase().contains("f") || qtyField.getText().toLowerCase().contains("f") || hqty % 1 != 0) {
                    JOptionPane.showMessageDialog(this, "Please check your inputs!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                Product newProduct = new Product(name, price, type, quantity, currentImagePath);
                productManager.addProduct(newProduct);
                refreshTable();
                clearForm(nameField, priceField, qtyField);
                imageNameLabel.setText("No image selected");
                currentImagePath = "";

                // Refresh cashier panel
                if (cashierPanel != null) {
                    cashierPanel.refreshProducts();
                }

                JOptionPane.showMessageDialog(this, "Product added successfully!\nIt will appear in the Cashier tab.", "Success", JOptionPane.INFORMATION_MESSAGE);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Please check your inputs!\nPrice and Quantity must be valid numbers.", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        clearBtn.addActionListener(e -> {
        	if(nameField.getText().isEmpty() 
        			&& priceField.getText().isEmpty() 
        			&& qtyField.getText().isEmpty() 
        			&& imageNameLabel.getText().equals("No image selected")) {
        		JOptionPane.showMessageDialog(null,"Field is empty!");
        		return;
        	}
            clearForm(nameField, priceField, qtyField);
            imageNameLabel.setText("No image selected");
            currentImagePath = "";
        });

        JButton editBtn = createActionButton("Edit Selected", new Color(139, 69, 19));
        editBtn.addActionListener(e -> editSelectedProduct());

        formContainer.add(formPanel, BorderLayout.NORTH);
        splitPane.setRightComponent(formContainer);
        add(splitPane, BorderLayout.CENTER);

        // Bottom Buttons panel
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        bottomPanel.setBackground(BEIGE);
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));

        JButton deleteBtn = createActionButton("Delete Selected", new Color(204, 0, 0));

        deleteBtn.addActionListener(e -> deleteProduct());
        JButton refreshBtn = createActionButton("Refresh List", DARK_BROWN);
        refreshBtn.addActionListener(e -> refreshTable());
        bottomPanel.add(editBtn);
        bottomPanel.add(deleteBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        bottomPanel.add(refreshBtn);

        refreshTable();
    }

    private JButton createFormButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setPreferredSize(new Dimension(100, 35));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DARK_BROWN, 1),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(lightenColor(color, 20));
                btn.setForeground(Color.WHITE);
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(color);
                btn.setForeground(Color.WHITE);
            }
        });
        return btn;
    }

    private JButton createActionButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setPreferredSize(new Dimension(150, 40));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DARK_BROWN, 1),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(lightenColor(color, 20));
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(color);
            }
        });
        return btn;
    }

    private JButton createSmallButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 10));
        btn.setPreferredSize(new Dimension(80, 25));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DARK_BROWN, 1),
                BorderFactory.createEmptyBorder(3, 8, 3, 8)
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(lightenColor(color, 20));
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(color);
            }
        });
        return btn;
    }

    private Color lightenColor(Color color, int amount) {
        int red = Math.min(255, color.getRed() + amount);
        int green = Math.min(255, color.getGreen() + amount);
        int blue = Math.min(255, color.getBlue() + amount);
        return new Color(red, green, blue);
    }

    private void refreshTable(){
        tableModel.setRowCount(0);
        for(Product p: productManager.getProducts()) {
            String status = p.isAvailable() ? "In Stock" : "Out of Stock";
            tableModel.addRow(new Object[]{
                    p.getName(),
                    String.format("₱%.2f", p.getPrice()),
                    p.getType(),
                    p.getQuantity(),
                    status
                  
            });
        }
    }
    private void setupTableRowRenderer() {
        final Color MATCHA_GREEN = new Color(120, 153, 87);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable table, Object value,
                                                           boolean isSelected, boolean hasFocus, int row, int column) {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);

                String status = table.getValueAt(row, 4).toString(); // Column 4 = Status

                if (isSelected) {
                    c.setBackground(MATCHA_GREEN);
                    c.setForeground(Color.WHITE);
                } else if (status.equals("Out of Stock")) {
                    c.setBackground(new Color(244,3,3,140));
                    c.setForeground(Color.WHITE);
                    c.setForeground(Color.BLACK);
                } else {
                    c.setBackground(Color.WHITE);
                    c.setForeground(Color.BLACK);
                }

                return c;
            }
        });
    }

    

    private void clearForm(JTextField... fields) {
        for (JTextField field : fields) {
            field.setText("");
        }
    }

    private void deleteProduct(){
        int sel = table.getSelectedRow();
        if(sel == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product!", "Delete", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Product p = productManager.getProducts().get(sel);
        int confirm = JOptionPane.showConfirmDialog(this,
                "Delete " + p.getName() + "?", "Confirm Delete", JOptionPane.YES_NO_OPTION);

        if(confirm == JOptionPane.YES_OPTION) {
            productManager.removeProduct(p.getName());
            refreshTable();

            // Refresh cashier panel
            if (cashierPanel != null) {
                cashierPanel.refreshProducts();
            }
        }
    }

    private void editSelectedProduct() {
        int sel = table.getSelectedRow();
        if (sel == -1) {
            JOptionPane.showMessageDialog(this, "Please select a product to edit!", "Edit", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Product selectedProduct = productManager.getProducts().get(sel);
        showEditDialog(selectedProduct);
    }

    private void showEditDialog(Product product) {
        // Create edit dialog
        JDialog editDialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Edit Product - " + product.getName(), true);
        editDialog.setLayout(new BorderLayout());
        editDialog.setSize(500, 550); // Reduced height since we'll use scroll pane
        editDialog.setLocationRelativeTo(this);
        editDialog.getContentPane().setBackground(BEIGE);

        // Create scroll pane for main content
        JScrollPane scrollPane = new JScrollPane();
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        // Main panel
        JPanel mainPanel = new JPanel(new GridBagLayout());
        mainPanel.setBackground(LIGHT_CREAM);
        mainPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DARK_BROWN, 2),
                BorderFactory.createEmptyBorder(25, 25, 25, 25)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        // Dialog Title
        JLabel dialogTitle = new JLabel("Edit Product");
        dialogTitle.setFont(new Font("Verdana", Font.BOLD, 18));
        dialogTitle.setForeground(DARK_BROWN);
        dialogTitle.setHorizontalAlignment(SwingConstants.CENTER);
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(0, 0, 20, 0);
        mainPanel.add(dialogTitle, gbc);

        gbc.gridwidth = 1;
        gbc.insets = new Insets(10, 10, 10, 10);

        // Current values section
        JLabel currentSection = new JLabel("Current Values");
        currentSection.setFont(new Font("Segoe UI", Font.BOLD, 14));
        currentSection.setForeground(DARK_BROWN);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 2;
        mainPanel.add(currentSection, gbc);

        // Current Name
        addFormRow(mainPanel, gbc, 2, "Name:", product.getName(), null);
        // Current Price
        addFormRow(mainPanel, gbc, 3, "Price:", String.format("₱%.2f", product.getPrice()), null);
        // Current Type
        addFormRow(mainPanel, gbc, 4, "Type:", product.getType(), null);
        // Current Quantity
        addFormRow(mainPanel, gbc, 5, "Quantity:", String.valueOf(product.getQuantity()), null);
        // Current Image
        addFormRow(mainPanel, gbc, 6, "Image:",
                product.getImagePath() != null ? new File(product.getImagePath()).getName() : "No image", null);

        // Edit section
        JLabel editSection = new JLabel("Edit Values (leave blank to keep current)");
        editSection.setFont(new Font("Segoe UI", Font.BOLD, 14));
        editSection.setForeground(MATCHA_GREEN);
        gbc.gridx = 0;
        gbc.gridy = 7;
        gbc.gridwidth = 2;
        gbc.insets = new Insets(20, 10, 10, 10);
        mainPanel.add(editSection, gbc);

        gbc.insets = new Insets(10, 10, 10, 10);

        // Edit Name
        JTextField editNameField = new JTextField(product.getName());
        editNameField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        addFormRow(mainPanel, gbc, 8, "New Name:", "", editNameField);

        // Edit Price
        JTextField editPriceField = new JTextField(String.valueOf(product.getPrice()));
        editPriceField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        addFormRow(mainPanel, gbc, 9, "New Price:", "", editPriceField);

        // Edit Type
        JComboBox<String> editTypeCombo = new JComboBox<>(productTypes);
        editTypeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        editTypeCombo.setBackground(Color.WHITE);
        editTypeCombo.setSelectedItem(product.getType());
        addFormRow(mainPanel, gbc, 10, "New Type:", "", editTypeCombo);

        // Edit Quantity
        JTextField editQtyField = new JTextField(String.valueOf(product.getQuantity()));
        editQtyField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        addFormRow(mainPanel, gbc, 11, "New Quantity:", "", editQtyField);

        // Edit Image
        JPanel imageEditPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
        imageEditPanel.setBackground(LIGHT_CREAM);
        JButton editBrowseBtn = createSmallButton("Change Image", DARK_BROWN);
        JLabel currentImageLabel = new JLabel(product.getImagePath() != null ?
                new File(product.getImagePath()).getName() : "No image");
        currentImageLabel.setFont(new Font("Segoe UI", Font.ITALIC, 11));
        currentImageLabel.setForeground(DARK_BROWN);
        imageEditPanel.add(editBrowseBtn);
        imageEditPanel.add(currentImageLabel);

        String[] originalImagePath = {product.getImagePath()};

        editBrowseBtn.addActionListener(e -> {
            JFileChooser fileChooser = new JFileChooser();
            fileChooser.setDialogTitle("Select New Product Image");
            fileChooser.setFileFilter(new javax.swing.filechooser.FileNameExtensionFilter(
                    "Image Files", "jpg", "jpeg", "png", "gif", "bmp"));

            if (fileChooser.showOpenDialog(editDialog) == JFileChooser.APPROVE_OPTION) {
                originalImagePath[0] = fileChooser.getSelectedFile().getAbsolutePath();
                String fileName = fileChooser.getSelectedFile().getName();
                currentImageLabel.setText(fileName.length() > 25 ? fileName.substring(0, 22) + "..." : fileName);
                currentImageLabel.setToolTipText(originalImagePath[0]);
            }
        });

        addFormRow(mainPanel, gbc, 12, "New Image:", "", imageEditPanel);

        // Set the main panel to scroll pane
        scrollPane.setViewportView(mainPanel);

        // Buttons panel
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        buttonPanel.setBackground(BEIGE);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(20, 10, 10, 10));

        JButton saveBtn = createActionButton("Save Changes", MATCHA_GREEN);
        JButton cancelBtn = createActionButton("Cancel", DARK_BROWN);

        saveBtn.addActionListener(e -> {
            try {
                boolean changed = false;
                String originalName = product.getName();

                // Check name
                String newName = editNameField.getText().trim();
                if (!newName.isEmpty() && !newName.equals(product.getName())) {
                    // Check if new name already exists (excluding current product)
                    boolean nameExists = productManager.getProducts().stream()
                            .filter(p -> !p.getName().equals(originalName)) // Exclude current product
                            .anyMatch(p -> p.getName().equalsIgnoreCase(newName));

                    if (nameExists) {
                        JOptionPane.showMessageDialog(editDialog,
                                "Product name '" + newName + "' already exists!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    product.setName(newName);
                    changed = true;
                }

                // Check price
                String priceText = editPriceField.getText().trim();
                if (!priceText.isEmpty()) {
                    double newPrice = Double.parseDouble(priceText);
                    if (newPrice > 0 && newPrice != product.getPrice()) {
                        product.setPrice(newPrice);
                        changed = true;
                    }
                }

                // Check type
                String newType = editTypeCombo.getSelectedItem().toString();
                if (!newType.equals(product.getType())) {
                    product.setType(newType);
                    changed = true;
                }

                // Check quantity
                String qtyText = editQtyField.getText().trim();
                if (!qtyText.isEmpty()) {
                    int newQty = Integer.parseInt(qtyText);
                    if (newQty >= 0 && newQty != product.getQuantity()) {
                        product.setQuantity(newQty);
                        changed = true;
                    }
                }

                // Check image
                if (originalImagePath[0] != null && !originalImagePath[0].equals(product.getImagePath())) {
                    product.setImagePath(originalImagePath[0]);
                    changed = true;
                }

                if (changed) {
                    // FIXED: No need to remove and re-add the product when only name changes
                    // The product is already in the manager, we just update its properties
                    // This prevents duplication

                    refreshTable();

                    // Refresh cashier panel
                    if (cashierPanel != null) {
                        cashierPanel.refreshProducts();
                    }

                    editDialog.dispose();
                    JOptionPane.showMessageDialog(this, "Product updated successfully!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(editDialog, "No changes were made.", "Info", JOptionPane.INFORMATION_MESSAGE);
                }

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(editDialog,
                        "Please enter valid numbers for price and quantity!", "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(editDialog,
                        "Error updating product: " + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        cancelBtn.addActionListener(e -> editDialog.dispose());

        buttonPanel.add(saveBtn);
        buttonPanel.add(cancelBtn);

        editDialog.add(scrollPane, BorderLayout.CENTER);
        editDialog.add(buttonPanel, BorderLayout.SOUTH);
        editDialog.setVisible(true);
    }

    private void addFormRow(JPanel panel, GridBagConstraints gbc, int row, String label, String value, JComponent field) {
        // Label
        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lbl.setForeground(DARK_BROWN);
        gbc.gridx = 0;
        gbc.gridy = row;
        gbc.gridwidth = 1;
        panel.add(lbl, gbc);

        // Value or Field
        if (field == null) {
            JLabel valueLabel = new JLabel(value);
            valueLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            valueLabel.setForeground(DARK_BROWN);
            gbc.gridx = 1;
            panel.add(valueLabel, gbc);
        } else {
            gbc.gridx = 1;
            panel.add(field, gbc);
        }
    }
}