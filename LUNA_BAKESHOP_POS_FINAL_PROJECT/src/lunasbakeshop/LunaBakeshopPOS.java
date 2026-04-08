package lunasbakeshop;

import Manager.ProductManager;
import Manager.TransactionManager;
import Model.Product;
import Panels.CashierPanel;
import Panels.DisplayTransactionPanel;
import Panels.ManageProductPanel;

import javax.swing.*;
import java.awt.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LunaBakeshopPOS extends JFrame {
    Image icon = new ImageIcon(ClassLoader.getSystemResource("Images/cash-register.png")).getImage();//load the img as app icon

    //declares main tab pane and the 3 screens(cashier,product,transactions)
    private JTabbedPane mainTabbedPane;
    private CashierPanel cashierPanel;
    private ManageProductPanel manageProductPanel;
    private DisplayTransactionPanel transactionPanel;

    //WINDOW SETUP
    public LunaBakeshopPOS() {
        setTitle("Luna's Bakeshop POS");
        setSize(1000, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        setIconImage(icon);
        setLayout(new BorderLayout());

        // Initialize managers
        ProductManager productManager = new ProductManager();//stores all products
        TransactionManager transactionManager = new TransactionManager();//stores all sales

        // Add sample products with images(cakes,muffins,pastries)
        initializeSampleProducts(productManager);

        UIManager.put("TabbedPane.selected", new Color(161, 136, 127));// muted orange color of selected tab
        UIManager.put("TabbedPane.contentAreaColor", Color.WHITE);
        UIManager.put("TabbedPane.tabAreaBackground", new Color(245, 245, 220));//very light yellow

        //creates a big tab system
        mainTabbedPane = new JTabbedPane();
        mainTabbedPane.setBackground(new Color(77, 48, 30));//dark orange
        mainTabbedPane.setForeground(new Color(255, 255, 255));//white
        mainTabbedPane.setFont(new Font("Verdana", Font.BOLD, 12));

        // Initialize panels
        cashierPanel = new CashierPanel(productManager, transactionManager);//pick products and save order
        manageProductPanel = new ManageProductPanel(productManager);//manage and edit products
        transactionPanel = new DisplayTransactionPanel(transactionManager);//show history of sales

        // Connect the panels for real-time updates
        manageProductPanel.setCashierPanel(cashierPanel);

        // Add tabs (3 screens)
        mainTabbedPane.addTab("Cashier", cashierPanel);
        mainTabbedPane.addTab("Products", manageProductPanel);
        mainTabbedPane.addTab("Transactions", transactionPanel);
        
        JPanel northPanel = new JPanel(new BorderLayout());
        northPanel.add(mainTabbedPane, BorderLayout.CENTER);

       //DATE AND TIME
       JLabel datee = new JLabel( 
       new SimpleDateFormat("EEEE, MMMM dd yyyy HH:mm a").format(new Date()));
       datee.setHorizontalAlignment(SwingConstants.RIGHT);
       datee.setBorder(BorderFactory.createEmptyBorder(10, 0, 0, 30));
       northPanel.add(datee, BorderLayout.EAST);

       add(northPanel, BorderLayout.NORTH);
       add(mainTabbedPane, BorderLayout.CENTER);

       setVisible(true);
    }

    private void initializeSampleProducts(ProductManager productManager) {
        // Cakes
        productManager.addProduct(new Product("Chocolate Cake", 250.0, "Cakes", 10, "/images/chocolate-cake.jpg"));
        productManager.addProduct(new Product("Vanilla Cake", 260.0, "Cakes", 10, "/images/vanilla-cake.jpg"));
        productManager.addProduct(new Product("Red Velvet", 270.0, "Cakes", 10, "/images/red-velvet.jpg"));
        productManager.addProduct(new Product("Caramel Cheesecake", 280.0, "Cakes", 10, "/images/cheese-cake.jpg"));

        // Muffins
        productManager.addProduct(new Product("Blueberry Muffin", 80.0, "Muffins", 15, "/images/blueberry-muffin.jpg"));
        productManager.addProduct(new Product("Chocolate Muffin", 90.0, "Muffins", 15, "/images/chocolate-muffin.jpg"));
        productManager.addProduct(new Product("Banana Muffin", 85.0, "Muffins", 15, "/images/banana-muffin.jpg"));

        // Pastries
        productManager.addProduct(new Product("Croissant", 60.0, "Pastries", 20, "/images/croissant.jpg"));
        productManager.addProduct(new Product("Cinnamon Roll", 70.0, "Pastries", 20, "/images/roll.jpg"));

        // Coffee
        productManager.addProduct(new Product("Latte", 50.0, "Coffee", 20, "/images/coffee-latte.jpg"));
        productManager.addProduct(new Product("Americano", 50.0, "Coffee", 20, "/images/americano-coffee.jpg"));

        // Ice Cream
        productManager.addProduct(new Product("Vanilla Ice Cream", 60.0, "Ice Cream", 15, "/images/vanilla-icecream.jpg"));
        productManager.addProduct(new Product("Chocolate Ice Cream", 65.0, "Ice Cream", 15, "/images/chocolate-icecream.jpg"));

        //Bread
        productManager.addProduct(new Product("Whole Wheat Bread", 45.0, "Bread", 10, "/images/whole-wheat.jpg"));
        productManager.addProduct(new Product("Garlic Bread", 50.0, "Bread", 10, "/images/garlic-bread.jpg"));
        productManager.addProduct(new Product("Malunggay Pandesal", 10.0, "Bread", 10, "/images/malunggay-pandesal.jpeg"));

    }

    public static void main(String[] args) {
    	//runs app safely in swing thread
        SwingUtilities.invokeLater(() -> {
            try {
                new LunaBakeshopPOS();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null,
                        "Error starting application: " + e.getMessage(),
                        "Startup Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}