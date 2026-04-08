package Panels;

import Model.Product;
import Model.Transaction;
import Manager.TransactionManager;

import javax.swing.*;
import javax.swing.border.LineBorder;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.ArrayList;

public class DisplayTransactionPanel extends JPanel {
	// Panel to view and manage sales transactions
	private TransactionManager transactionManager;
    private JTable table;
    private DefaultTableModel tableModel;
    private JLabel totalLabel;
    private JLabel countLabel;
    private boolean isFirstLoad = true;

    // Colors
    private final Color DARK_BROWN = new Color(74, 61, 45);//dark muted orange
    private final Color CREAM = new Color(245, 220, 160);//light vivid orange
    private final Color MATCHA_GREEN = new Color(139, 69, 19);//dark orange
    private final Color BEIGE = new Color(248, 230, 182);//light vivid orange
    private final Color LIGHT_CREAM = new Color(255, 248, 225);//very light vivid yellow

    public DisplayTransactionPanel(TransactionManager tm) {
        this.transactionManager = tm;
        setLayout(new BorderLayout());
        setBackground(BEIGE);
        initializeComponents();
    }

    private void initializeComponents() {
        // Title
        JLabel title = new JLabel("Transaction History");
        title.setFont(new Font("Verdana", Font.BOLD, 18));
        title.setForeground(DARK_BROWN);
        title.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        title.setHorizontalAlignment(SwingConstants.CENTER);
        add(title, BorderLayout.NORTH);

        // Search panel
        JPanel searchPanel = new JPanel(new GridBagLayout());
        searchPanel.setBackground(LIGHT_CREAM);
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DARK_BROWN, 2),
                BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(5, 5, 5, 5);

        // Date Label
        JLabel dateLabel = new JLabel("Select Date:");
        dateLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        dateLabel.setForeground(DARK_BROWN);
        gbc.gridx = 0;
        gbc.gridy = 0;
        searchPanel.add(dateLabel, gbc);

        // Date Field
        JTextField dateField = new JTextField(LocalDate.now().toString(), 12);
        dateField.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        dateField.setPreferredSize(new Dimension(120, 30));
        gbc.gridx = 1;
        gbc.gridy = 0;
        searchPanel.add(dateField, gbc);

        // Search Button
        JButton searchBtn = createButton("Search", MATCHA_GREEN);
        gbc.gridx = 2;
        gbc.gridy = 0;
        searchPanel.add(searchBtn, gbc);

        // Today Button
        JButton todayBtn = createButton("Today", DARK_BROWN);
        gbc.gridx = 3;
        gbc.gridy = 0;
        searchPanel.add(todayBtn, gbc);

        // Stats Panel
        JPanel statsPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 0));
        statsPanel.setBackground(LIGHT_CREAM);

        totalLabel = new JLabel("Total Sales: ₱0.00");
        totalLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        totalLabel.setForeground(MATCHA_GREEN);
        totalLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        countLabel = new JLabel("Transactions: 0");
        countLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        countLabel.setForeground(DARK_BROWN);
        countLabel.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));

        statsPanel.add(totalLabel);
        statsPanel.add(countLabel);

        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.gridwidth = 4;
        gbc.insets = new Insets(15, 5, 5, 5);
        searchPanel.add(statsPanel, gbc);

        add(searchPanel, BorderLayout.NORTH);

        // Table Panel
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(BEIGE);
        tablePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Table
        String[] cols = {"ID", "Date", "Time", "Product", "Qty", "Price", "Subtotal"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int row, int col) { return false; }
        };

        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        table.setRowHeight(25);
        table.getTableHeader().setBackground(DARK_BROWN);
        table.getTableHeader().setForeground(Color.WHITE);
        table.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 12));
        table.setSelectionBackground(MATCHA_GREEN);
        table.setSelectionForeground(Color.WHITE);
        table.setGridColor(new Color(200, 200, 200));

        // Set column widths
        table.getColumnModel().getColumn(0).setPreferredWidth(60);  // ID
        table.getColumnModel().getColumn(1).setPreferredWidth(100); // Date
        table.getColumnModel().getColumn(2).setPreferredWidth(80);  // Time
        table.getColumnModel().getColumn(3).setPreferredWidth(150); // Product
        table.getColumnModel().getColumn(4).setPreferredWidth(50);  // Qty
        table.getColumnModel().getColumn(5).setPreferredWidth(80);  // Price
        table.getColumnModel().getColumn(6).setPreferredWidth(90);  // Subtotal

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(DARK_BROWN, 1));
        tablePanel.add(scroll, BorderLayout.CENTER);

        // Action Buttons Panel
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        actionPanel.setBackground(BEIGE);
        actionPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton deleteBtn = createActionButton("Delete Selected", new Color(204, 0, 0));
        JButton clearDayBtn = createActionButton("Clear Day's Transactions", DARK_BROWN);

        deleteBtn.addActionListener(e -> deleteSelectedTransaction());
        clearDayBtn.addActionListener(e -> clearDaysTransactions(dateField.getText()));

        actionPanel.add(deleteBtn);
        actionPanel.add(clearDayBtn);

        tablePanel.add(actionPanel, BorderLayout.SOUTH);
        add(tablePanel, BorderLayout.CENTER);

        // Button actions
        searchBtn.addActionListener(e -> {
            isFirstLoad = false;
            searchByDate(dateField.getText());
        });
        todayBtn.addActionListener(e -> {
            isFirstLoad = false;
            dateField.setText(LocalDate.now().toString());
            searchByDate(LocalDate.now().toString());
        });

        // Load today's transactions (silent first load)
        searchByDate(LocalDate.now().toString());
        isFirstLoad = false;
    }

    private JButton createButton(String text, Color color) {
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

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(lightenColor(color, 20));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(color);
            }
        });
        return btn;
    }

    private JButton createActionButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setPreferredSize(new Dimension(200, 40));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
                new LineBorder(DARK_BROWN, 1),
                BorderFactory.createEmptyBorder(8, 15, 8, 15)
        ));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(lightenColor(color, 20));
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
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

    private void searchByDate(String date) {
        try {
            ArrayList<Transaction> transactions = transactionManager.searchByDate(date);
            tableModel.setRowCount(0);

            double grandTotal = 0;
            int transactionCount = 0;

            for (Transaction t : transactions) {
                ArrayList<Product> items = t.getItems();
                ArrayList<Integer> quantities = t.getQuantities();

                // Extract time from date string (assuming format "yyyy-MM-dd HH:mm")
                String[] dateTimeParts = t.getDate().split(" ");
                String displayDate = dateTimeParts[0];
                String displayTime = dateTimeParts.length > 1 ? dateTimeParts[1] : "00:00";

                for (int i = 0; i < items.size(); i++) {
                    Product p = items.get(i);
                    int qty = quantities.get(i);
                    double subtotal = p.getPrice() * qty;
                    grandTotal += subtotal;

                    tableModel.addRow(new Object[]{
                            t.getId(),
                            displayDate,
                            displayTime,
                            p.getName(),
                            qty,
                            String.format("₱%.2f", p.getPrice()),
                            String.format("₱%.2f", subtotal)
                    });
                }
                transactionCount++;
            }

            totalLabel.setText(String.format("Total Sales: ₱%.2f", grandTotal));
            countLabel.setText(String.format("Transactions: %d", transactionCount));

            // Only show "no transactions" message if it's not the first load and user actively searched
            if (transactions.isEmpty() && !isFirstLoad) {
                JOptionPane.showMessageDialog(this,
                        "No transactions found for " + date,
                        "No Data",
                        JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Invalid date format! Please use YYYY-MM-DD format.",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void deleteSelectedTransaction() {
        int selectedRow = table.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this,
                    "Please select a transaction to delete!",
                    "Selection Required",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            // Get transaction ID from selected row
            int transactionId = (int) tableModel.getValueAt(selectedRow, 0);
            String productName = tableModel.getValueAt(selectedRow, 3).toString();
            String date = tableModel.getValueAt(selectedRow, 1).toString();

            int confirm = JOptionPane.showConfirmDialog(this,
                    "Delete transaction #" + transactionId + " - " + productName + "?\nThis action cannot be undone.",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE);

            if (confirm == JOptionPane.YES_OPTION) {
                boolean success = transactionManager.removeTransaction(transactionId);
                if (success) {
                    JOptionPane.showMessageDialog(this,
                            "Transaction deleted successfully!",
                            "Success",
                            JOptionPane.INFORMATION_MESSAGE);
                    // Refresh the table
                    searchByDate(date);
                } else {
                    JOptionPane.showMessageDialog(this,
                            "Failed to delete transaction. Transaction not found.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                }
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Error deleting transaction: " + ex.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void clearDaysTransactions(String date) {
        if (tableModel.getRowCount() == 0) {
            JOptionPane.showMessageDialog(this,
                    "No transactions to clear for " + date,
                    "No Data",
                    JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this,
                "Clear ALL transactions for " + date + "?\nThis action cannot be undone!",
                "Confirm Clear All",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE);

        if (confirm == JOptionPane.YES_OPTION) {
            try {
                int count = transactionManager.removeTransactionsByDate(date);

                JOptionPane.showMessageDialog(this,
                        "Successfully cleared " + count + " transactions for " + date,
                        "Clear Complete",
                        JOptionPane.INFORMATION_MESSAGE);

                // Refresh table
                searchByDate(date);

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this,
                        "Error clearing transactions: " + ex.getMessage(),
                        "Error",
                        JOptionPane.ERROR_MESSAGE);
            }
        }
    }
}