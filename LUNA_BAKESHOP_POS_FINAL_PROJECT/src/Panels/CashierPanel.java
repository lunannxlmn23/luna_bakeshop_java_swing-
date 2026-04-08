package Panels;

import Model.Product;
import Manager.ProductManager;
import Model.Transaction;
import Manager.TransactionManager;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.File;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.List;

//cashier screen that extends panel
public class CashierPanel extends JPanel {
	//stores references to product / transaction data and product category tabs
    private ProductManager productManager;
    private TransactionManager transactionManager;
    private JTabbedPane productTabs;

    //shopping cart table,its data model,total display model,total amount
    private JTable cartTable;
    private DefaultTableModel cartTableModel;
    private JLabel totalLabel;
    private double currentTotal;

    // Colors
    private final Color DARK_BROWN = new Color(74, 61, 45);//dark muted orange
    private final Color CREAM = new Color(245, 220, 160);//light vivid orange
    private final Color MATCHA_GREEN = new Color(139, 69, 19);//dark orange
    private final Color BEIGE = new Color(248, 230, 182);//light vivid orange

    //receives product and transaction managers
    public CashierPanel(ProductManager pm, TransactionManager tm) {
        this.productManager = pm; //store product manager
        this.transactionManager = tm;//store transaction manager
        this.currentTotal = 0.0;

        setLayout(null);
        setBackground(BEIGE);
        initializeComponents();//build UI
    }

    //reload products (called from other panels)
    public void refreshProducts() {
        createProductTabs();//recreate product tabs
    }

    //build all UI components
    private void initializeComponents() {
        // Products section - Left side
        JLabel productsTitle = new JLabel("Available Products");
        productsTitle.setFont(new Font("Verdana", Font.BOLD, 16));
        productsTitle.setForeground(DARK_BROWN);
        productsTitle.setBounds(20, 10, 200, 30);
        add(productsTitle);//add to panel

//        JButton refreshBtn = createSmallButton("Refresh", DARK_BROWN);
//        refreshBtn.setBounds(580, 15, 80, 25);
//        refreshBtn.addActionListener(e -> createProductTabs());
//        add(refreshBtn);

        // Product category tabs
        productTabs = new JTabbedPane();
        productTabs.setBounds(20, 50, 640, 400);//position below title
        productTabs.setFont(new Font("Verdana", Font.BOLD, 12));
        productTabs.setBackground(DARK_BROWN);
        productTabs.setForeground(new Color(246,246,246));
        createProductTabs();//fill tabs with products
        add(productTabs);//add tabs to panel

        // Cart section - Right side
        JPanel cartPanel = new JPanel(null);
        cartPanel.setBackground(CREAM);
        cartPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DARK_BROWN, 2),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)//inner padding
        ));
        cartPanel.setBounds(680, 20, 280, 500);//right side position
        add(cartPanel);//add cart panel to main panel

        JLabel cartTitle = new JLabel("Shopping Cart");
        cartTitle.setFont(new Font("Verdana", Font.BOLD, 16));
        cartTitle.setForeground(DARK_BROWN);
        cartTitle.setBounds(10, 10, 200, 25);
        cartPanel.add(cartTitle);//add to cart panel

        // Cart table
        String[] cartCols = {"Product", "Price", "Qty", "Subtotal"};//COLUMN HEADERS
        cartTableModel = new DefaultTableModel(cartCols, 0) {//empty table initially
            public boolean isCellEditable(int row, int col) { return false; }//make read only
        };
        cartTable = new JTable(cartTableModel);//create table with model
        cartTable.setFont(new Font("Tahoma", Font.PLAIN, 12));
        cartTable.setRowHeight(25);
        cartTable.getTableHeader().setBackground(DARK_BROWN);//brown header
        cartTable.getTableHeader().setForeground(Color.WHITE);//text color
        cartTable.getTableHeader().setFont(new Font("Tahoma", Font.BOLD, 12));

        JScrollPane cartScroll = new JScrollPane(cartTable);//add scroll bars
        cartScroll.setBounds(10, 45, 260, 300);
        cartPanel.add(cartScroll);// add scrollable table to cart panel

        // Total label
        totalLabel = new JLabel("Total: ₱0.00");
        totalLabel.setFont(new Font("Verdana", Font.BOLD, 18));
        totalLabel.setForeground(MATCHA_GREEN);
        totalLabel.setBounds(10, 360, 200, 30);//below cart table
        cartPanel.add(totalLabel);//add to cart panel

        // Buttons
        JButton removeBtn = createButton("Remove", DARK_BROWN);
        removeBtn.setBounds(10, 400, 80, 35);
        removeBtn.addActionListener(e -> removeSelectedItem());//click handle
        cartPanel.add(removeBtn);

        JButton clearBtn = createButton("Clear", DARK_BROWN);
        clearBtn.setBounds(100, 400, 80, 35);//next to remove button
        clearBtn.addActionListener(e -> clearCart());//click handler
        cartPanel.add(clearBtn);

        JButton checkoutBtn = createButton("Checkout", MATCHA_GREEN);
        checkoutBtn.setBounds(190, 400, 80, 35);//next to clear button
        checkoutBtn.addActionListener(e -> checkout());//click handler
        cartPanel.add(checkoutBtn);
    }

    private void createProductTabs() {
        productTabs.removeAll();//clear existing tabs

        //Group products by type(cakes,bread, muffins)
        //   key     value
        Map<String,List<Product>> productsByType = new HashMap<>();

        //organize all products by their type
        for (Product p : productManager.getProducts()) {
            productsByType.computeIfAbsent(p.getType(), k -> new ArrayList<>()).add(p);
        }

        //create a tab for each product type
        for (String type : productsByType.keySet()) {
            JPanel panel = new JPanel(null);//panel for this product type
            panel.setBackground(BEIGE);

            ArrayList<Product> products = (ArrayList<Product>) productsByType.get(type);
            int buttonWidth = 120;//product button width
            int buttonHeight = 120; // Increased height for image
            int columns = 4;//4 buttons per row
            int spacing = 10;//space between buttons

            int x = spacing;
            int y = spacing;
            int count = 0;//button counter

            //create a button for each product
            for (Product p : products) {
                JButton productBtn = createProductButton(p);//create product button
                productBtn.setBounds(x, y, buttonWidth, buttonHeight);
                panel.add(productBtn);//add button to panel

                count++;
                x += buttonWidth + spacing;//move to next column

                // Move to next row after 4 columns
                if (count % columns == 0) {
                    x = spacing;//reset to first column
                    y += buttonHeight + spacing;//move down one row
                }
            }

            // Set preferred size for scrolling
            panel.setPreferredSize(new Dimension(640, y + buttonHeight + spacing));

            JScrollPane scrollPane = new JScrollPane(panel);//make panel scrollable
            scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
            scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
            productTabs.addTab(type + " (" + products.size() + ")", scrollPane);//add tab with count
        }
        
        //show message if no products exist
        if (productsByType.isEmpty()) {
            JPanel emptyPanel = new JPanel(new BorderLayout());
            emptyPanel.setBackground(BEIGE);
            JLabel emptyLabel = new JLabel("No products available. Add products in Products tab.",
                    SwingConstants.CENTER);
            emptyLabel.setFont(new Font("Verdana", Font.BOLD, 14));
            emptyLabel.setForeground(DARK_BROWN);
            emptyPanel.add(emptyLabel, BorderLayout.CENTER);
            productTabs.addTab("No Products", emptyPanel);
        }
    }

    private JButton createProductButton(Product p) {
    	//create button for a single product
        JButton btn = new JButton("<html><center>" + p.getName() + "<br>₱" +
                String.format("%.2f", p.getPrice()) + "<br>Stock: " + p.getQuantity() + "</center></html>");//html format for multi-line text: name price,stock

        // Set button properties for image display
        btn.setBackground(p.isAvailable() ? CREAM : new Color(255, 200, 200));
        btn.setForeground(DARK_BROWN);
        btn.setFont(new Font("Verdana", Font.PLAIN, 10));
        btn.setBorder(BorderFactory.createLineBorder(DARK_BROWN, 1));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));//hand cursor on hover
        btn.setVerticalTextPosition(SwingConstants.BOTTOM);//text below image
        btn.setHorizontalTextPosition(SwingConstants.CENTER);
        btn.setFocusPainted(false);//no focus rectangle

        // Load and set product image
        setProductImage(btn, p);

        //hover effects
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                if (p.isAvailable()) {
                    btn.setBackground(DARK_BROWN);// dark on hover
                    btn.setForeground(CREAM);//light text on hover
                }
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(p.isAvailable() ? CREAM : new Color(255, 200, 200));
                btn.setForeground(DARK_BROWN);//restore original colors
            }
        });

        //click action: add to cart
        btn.addActionListener(e -> {
            if (p.isAvailable()) {
                addProductToCart(p);// Add to cart if in stock
            } else {
                JOptionPane.showMessageDialog(this, p.getName() + " is out of stock!",
                        "Stock", JOptionPane.WARNING_MESSAGE);
            }
        });
        return btn;// Return the created button
    }

    private void setProductImage(JButton btn, Product p) {
        try {
            ImageIcon icon = null;

            // Try to load image from resources first
            if (p.getImagePath() != null && !p.getImagePath().isEmpty()) {
                if (p.getImagePath().startsWith("/")) {
                    // Load from resources
                    java.net.URL imgURL = getClass().getResource(p.getImagePath());
                    if (imgURL != null) {
                        icon = new ImageIcon(imgURL);
                    }
                } else {
                    // Load from file system
                    File imgFile = new File(p.getImagePath());
                    if (imgFile.exists()) {
                        icon = new ImageIcon(p.getImagePath());// Load from file
                    }
                }
            }

            if (icon != null && icon.getImage() != null) {
                // Scale image to fit button
                Image scaledImage = icon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);
                btn.setIcon(new ImageIcon(scaledImage));// Set scaled image
            } else {
                // Create placeholder image
                createPlaceholderImage(btn);
            }
        } catch (Exception e) {
            // Create placeholder if image loading fails
            createPlaceholderImage(btn);
        }
    }

    private void createPlaceholderImage(JButton btn) {
    	// Create a placeholder image when no product image exists
        BufferedImage placeholder = new BufferedImage(60, 60, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = placeholder.createGraphics();// Graphics for drawing

        // Create gradient background
        GradientPaint gradient = new GradientPaint(0, 0, CREAM, 60, 60, DARK_BROWN);
        g2d.setPaint(gradient);
        g2d.fillRect(0, 0, 60, 60);// Fill with gradient

        // Add text "No Image"
        g2d.setColor(DARK_BROWN);
        g2d.setFont(new Font("Verdana", Font.BOLD, 8));
        g2d.drawString("No Image", 15, 30);// Draw text in center

        g2d.dispose();// Clean up graphics
        btn.setIcon(new ImageIcon(placeholder));// Set as button icon
    }

    private JButton createButton(String text, Color color) {
    	// Factory method for creating styled buttons
    	JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Verdana", Font.BOLD, 12));
        btn.setFocusPainted(false);// No focus rectangle
        btn.setBorder(new LineBorder(DARK_BROWN));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        // Hover effects
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(CREAM);// Light on hover
                btn.setForeground(color);// Original color as text
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(color);// Restore original color
                btn.setForeground(Color.WHITE);// White text
            }
        });
        return btn;// Return created button
    }

    private JButton createSmallButton(String text, Color color) {
    	// Factory method for smaller buttons (same as createButton but smaller)
    	JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Verdana", Font.BOLD, 10));
        btn.setFocusPainted(false);
        btn.setBorder(new LineBorder(DARK_BROWN));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(CREAM);
                btn.setForeground(color);
            }
            public void mouseExited(MouseEvent e) {
                btn.setBackground(color);
                btn.setForeground(Color.WHITE);
            }
        });
        return btn;// Return small button
    }

    private void addProductToCart(Product p) {
    	// Add a product to shopping cart
        String qtyStr = JOptionPane.showInputDialog(this,
                "Enter quantity for " + p.getName() + ":\n(Available: " + p.getQuantity() + ")", "1");// Show dialog asking for quantity, default value "1"

        if (qtyStr == null) return;// User clicked cancel
    
        try {
            double hqnty = Double.parseDouble(qtyStr.trim());// Parse as double
            int qty = (int) hqnty;// Convert to integer
         // Validate quantity
            if (qty <= 0 ||  hqnty % 1 != 0) {
                JOptionPane.showMessageDialog(this, "Quantity must be positive and whole number!", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (qtyStr.toLowerCase().contains("d") || qtyStr.toLowerCase().contains("f")) {
                JOptionPane.showMessageDialog(this, "Please enter a valid quantity", "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }
            if (qty > p.getQuantity()) {
                JOptionPane.showMessageDialog(this, "Not enough stock! Available: " + p.getQuantity(), "Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Check if product already in cart
            for (int i = 0; i < cartTableModel.getRowCount(); i++) {
                if (cartTableModel.getValueAt(i, 0).equals(p.getName())) {// Found existing product
                    int currentQty = (int) cartTableModel.getValueAt(i, 2);// Current quantity in cart
                    int newQty = currentQty + qty; // Add new quantity

                    if (newQty > p.getQuantity()) {// Check total doesn't exceed stock
                        JOptionPane.showMessageDialog(this, "Total quantity exceeds available stock!", "Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }

                    // Update existing row
                    cartTableModel.setValueAt(newQty, i, 2);// Update quantity
                    double newSubtotal = p.getPrice() * newQty;// Calculate new subtotal
                    cartTableModel.setValueAt(String.format("₱%.2f", newSubtotal), i, 3); // Update subtotal
                    updateTotal();// Recalculate total
                    
                    return;// Exit method
                }
            }

            // Add new item (product not already in cart)
            double subtotal = p.getPrice() * qty;// Calculate subtotal
            cartTableModel.addRow(new Object[]{ // Add new row to cart table
                    p.getName(), // Product name
                    String.format("₱%.2f", p.getPrice()),// Formatted price
                    qty,// Quantity
                    String.format("₱%.2f", subtotal)// Formatted subtotal
            });
            updateTotal();// Recalculate total

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Please enter a valid number!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void removeSelectedItem() {
        int selectedRow = cartTable.getSelectedRow();// Get selected row
        if (selectedRow != -1) {// If a row is selected
            cartTableModel.removeRow(selectedRow);// Remove from cart
            updateTotal();// Recalculate total
        } else {
            JOptionPane.showMessageDialog(this, "Please select an item to remove!", "Selection", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void clearCart() {
        if (cartTableModel.getRowCount() > 0) { // Check if cart has items
            int confirm = JOptionPane.showConfirmDialog(this,
                    "Clear all items from cart?", "Confirm Clear", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {// User confirmed
                cartTableModel.setRowCount(0);// Clear all rows
                currentTotal = 0.0; // Reset total
                totalLabel.setText("Total: ₱0.00");// Update display
            }
        }else {
        	JOptionPane.showMessageDialog(null,"Cart is already empty!");
        }
    }

    private void updateTotal() {
        currentTotal = 0.0;// Start from zero
        for (int i = 0; i < cartTableModel.getRowCount(); i++) {// Loop through cart items
            String subtotalStr = cartTableModel.getValueAt(i, 3).toString();// Get subtotal string
            double subtotal = Double.parseDouble(subtotalStr.replace("₱", "").trim());// Remove ₱ and parse
            currentTotal += subtotal;// Add to running total
        }
        totalLabel.setText(String.format("Total: ₱%.2f", currentTotal));// Update label with formatted total
    }

    private void checkout() {
        if (cartTableModel.getRowCount() == 0) {// Check if cart is empty
            JOptionPane.showMessageDialog(this, "Cart is empty!", "Checkout", JOptionPane.WARNING_MESSAGE);
            return;// Can't checkout empty cart
        }

        // Get payment from user
        String paymentStr = JOptionPane.showInputDialog(this,
                "Total: ₱" + String.format("%.2f", currentTotal) + "\nEnter payment amount:");

        if (paymentStr == null) return;// User clicked cancel

        try {
            double payment = Double.parseDouble(paymentStr);
         // Validate payment input
            if(paymentStr.toLowerCase().contains("f") || paymentStr.toLowerCase().contains("d")) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid amount!",
                        "Payment", JOptionPane.WARNING_MESSAGE);
                return;
            }
            if (payment < currentTotal) {
                JOptionPane.showMessageDialog(this,
                        "Insufficient payment! Need: ₱" + String.format("%.2f", currentTotal - payment),
                        "Payment", JOptionPane.WARNING_MESSAGE);
                return;
            }
            
            

            double change = payment - currentTotal;

            // Create transaction
            String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));
            Transaction transaction = new Transaction(date); // Create new transaction

            // Update stock and create transaction
            for (int i = 0; i < cartTableModel.getRowCount(); i++) {
                String productName = cartTableModel.getValueAt(i, 0).toString();
                int qty = (int) cartTableModel.getValueAt(i, 2); // Quantity

             // Find product and update stock
                for (Product p : productManager.getProducts()) {
                    if (p.getName().equals(productName)) {// Found matching product
                        transaction.addItem(p, qty);// Add to transaction
                        p.setQuantity(p.getQuantity() - qty); // Update stock here
                        break;
                    }
                }
            }

            transactionManager.addTransaction(transaction);// Save transaction

            // Show success message with receipt options
            showReceiptOptions(transaction, payment, change);

            // Clear cart and refresh products to show updated quantities
            if (cartTableModel.getRowCount() > 0) {
                 
               
                    cartTableModel.setRowCount(0);// Clear cart table
                    currentTotal = 0.0; // Reset total
                    totalLabel.setText("Total: ₱0.00");// Update display
                
            }
            createProductTabs();// Refresh products to show updated stock

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid payment amount!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void showReceiptOptions(Transaction transaction, double payment, double change) {
    	// Show checkout success with receipt options
    	Object[] options = { "View Receipt", "Skip"}; // Button choices
        int choice = JOptionPane.showOptionDialog(this,
                "Checkout successful!\nTransaction #" + transaction.getId() +
                        "\nTotal: ₱" + String.format("%.2f", currentTotal) +
                        "\nPayment: ₱" + String.format("%.2f", payment) +
                        "\nChange: ₱" + String.format("%.2f", change) +
                        "\n\nWould you like to generate a receipt?",
                "Checkout Success",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);// Default to first option

        switch (choice) {
            case 0: // Show Receipt
                showReceipt(transaction, payment, change);// Show receipt
                break;
                // No action for Skip (case 1)
        }
    }

    private void showReceipt(Transaction transaction, double payment, double change) {
        String receiptText = generateReceiptText(transaction, payment, change);// Generate receipt text

        JTextArea receiptArea = new JTextArea(receiptText);
        receiptArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        receiptArea.setEditable(false);// Read-only

        JScrollPane scrollPane = new JScrollPane(receiptArea);
        scrollPane.setPreferredSize(new Dimension(400, 500));

        Object[] options = { "Print Receipt", "Ok"};// Button choices
        int choice = JOptionPane.showOptionDialog(this, scrollPane,
                "Receipt - Transaction #" + transaction.getId(),
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                options,
                options[0]);// Show receipt dialog

        switch(choice){
            case 0:
                printReceipt(transaction,payment,change); // Print receipt
                break;
             // Ok button does nothing, just closes
        }

    }

    private void printReceipt(Transaction transaction, double payment, double change) {
        try {
            PrinterJob job = PrinterJob.getPrinterJob();
            job.setJobName("Luna's Bakeshop Receipt");

            Printable printable = (graphics, pageFormat, pageIndex) -> {
                if (pageIndex > 0) {
                    return Printable.NO_SUCH_PAGE; // Only one page
                }

                Graphics2D g2d = (Graphics2D) graphics;// Graphics for printing
                g2d.translate(pageFormat.getImageableX(), pageFormat.getImageableY());// Move to printable area

                // Draw receipt
                drawReceipt(g2d, transaction, payment, change);// Draw receipt content

                return Printable.PAGE_EXISTS;// Page is ready
            };

            job.setPrintable(printable);// Set the printable content

            if (job.printDialog()) {// Show print dialog
                job.print();// Start printing
                JOptionPane.showMessageDialog(this, "Receipt printed successfully!",
                        "Print Success", JOptionPane.INFORMATION_MESSAGE);
            }
        } catch (PrinterException ex) {
            JOptionPane.showMessageDialog(this,
                    "Failed to print receipt: " + ex.getMessage(),
                    "Print Error", JOptionPane.ERROR_MESSAGE);
        }
    }

//    private void saveReceiptAsText(Transaction transaction, double payment, double change) {
//        JFileChooser fileChooser = new JFileChooser();
//        fileChooser.setDialogTitle("Save Receipt As");
//        fileChooser.setSelectedFile(new File("receipt_" + transaction.getId() + ".txt"));
//
//        int userSelection = fileChooser.showSaveDialog(this);
//        if (userSelection == JFileChooser.APPROVE_OPTION) {
//            File fileToSave = fileChooser.getSelectedFile();
//            try (FileWriter writer = new FileWriter(fileToSave)) {
//                writer.write(generateReceiptText(transaction, payment, change));
//                JOptionPane.showMessageDialog(this,
//                        "Receipt saved successfully to:\n" + fileToSave.getAbsolutePath(),
//                        "Save Success", JOptionPane.INFORMATION_MESSAGE);
//            } catch (IOException ex) {
//                JOptionPane.showMessageDialog(this,
//                        "Failed to save receipt: " + ex.getMessage(),
//                        "Save Error", JOptionPane.ERROR_MESSAGE);
//            }
//        }
//    }

    private String generateReceiptText(Transaction transaction, double payment, double change) {
        StringBuilder receipt = new StringBuilder();

        receipt.append("\t========================================\n");
        receipt.append("\t           LUNA'S BAKESHOP\n");
        receipt.append("\t        Your Sweet Escape\n");
        receipt.append("\t========================================\n");
        receipt.append("\tTransaction #: ").append(transaction.getId()).append("\n");
        receipt.append("\tDate: ").append(LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"))).append("\n");
        receipt.append("\t----------------------------------------\n");
        receipt.append(	String.format("\t%-20s %6s %10s\n", "ITEM", "QTY", "AMOUNT"));
        receipt.append("\t----------------------------------------\n");

        for (int i = 0; i < cartTableModel.getRowCount(); i++) {
            String product = cartTableModel.getValueAt(i, 0).toString();
            int qty = (int) cartTableModel.getValueAt(i, 2);
            String subtotal = cartTableModel.getValueAt(i, 3).toString();

            receipt.append(String.format("\t%-20s %6d %10s\n",
                    truncateProductName(product), qty, subtotal));
        }

        receipt.append("\t----------------------------------------\n");
        receipt.append(String.format("\t%-28s ₱%9.2f\n", "TOTAL:", currentTotal));
        receipt.append(String.format("\t%-28s ₱%9.2f\n", "PAYMENT:", payment));
        receipt.append(String.format("\t%-28s ₱%9.2f\n", "CHANGE:", change));
        receipt.append("\t========================================\n");
        receipt.append("\t      THANK YOU FOR YOUR ORDER!\n");
        receipt.append("\t        Please come again!\n");
        receipt.append("\t========================================\n");

        return receipt.toString();
    }

    private void drawReceipt(Graphics2D g2d, Transaction transaction, double payment, double change) {
        int y = 50;
        int centerX = 150;

        g2d.setFont(new Font("Monospaced", Font.BOLD, 14));

        // Header
        drawCenteredString(g2d, "LUNA'S BAKESHOP", centerX, y);
        y += 20;
        drawCenteredString(g2d, "Your Sweet Escape", centerX, y);
        y += 30;

        g2d.setFont(new Font("Monospaced", Font.PLAIN, 10));
        drawCenteredString(g2d, "Transaction #: " + transaction.getId(), centerX, y);
        y += 15;
        drawCenteredString(g2d, "Date: " + LocalDateTime.now().format(
                DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")), centerX, y);
        y += 20;

        // Items
        g2d.drawString("ITEM", 10, y);
        g2d.drawString("QTY", 180, y);
        g2d.drawString("AMOUNT", 230, y);
        y += 15;
        g2d.drawLine(10, y, 290, y);
        y += 10;

        for (int i = 0; i < cartTableModel.getRowCount(); i++) {
            String product = cartTableModel.getValueAt(i, 0).toString();// Product name
            int qty = (int) cartTableModel.getValueAt(i, 2);
            String subtotal = cartTableModel.getValueAt(i, 3).toString();

            g2d.drawString(truncateProductName(product), 10, y);
            g2d.drawString(String.valueOf(qty), 180, y);
            g2d.drawString(subtotal, 230, y);
            y += 15;
        }

        y += 10;
        g2d.drawLine(10, y, 290, y);
        y += 20;

        // Totals
        g2d.drawString(String.format("TOTAL:    ₱%9.2f", currentTotal), 150, y);
        y += 15;
        g2d.drawString(String.format("PAYMENT:  ₱%9.2f", payment), 150, y);
        y += 15;
        g2d.drawString(String.format("CHANGE:   ₱%9.2f", change), 150, y);
        y += 30;

        // Footer
        g2d.setFont(new Font("Monospaced", Font.BOLD, 12));
        drawCenteredString(g2d, "THANK YOU FOR YOUR ORDER!", centerX, y);
        y += 15;
        drawCenteredString(g2d, "Please come again!", centerX, y);
    }

    private void drawCenteredString(Graphics2D g2d, String text, int centerX, int y) {
        int textWidth = g2d.getFontMetrics().stringWidth(text);
        g2d.drawString(text, centerX - textWidth / 2, y);
    }

    private String truncateProductName(String productName) {
        if (productName.length() > 18) {
            return productName.substring(0, 15) + "...";
        }
        return productName;
    }
}