package Model;

public class Product {
    private String name;//product name
    private double price;//product price
    private String type;//category(cake.muffins,coffee)
    private int quantity;//stocks
    private String imagePath;//image file location

    public Product(String name, double price, String type, int quantity, String imagePath) {
        //class variable gets the value from the parameter
    	this.name = name;
        this.price = price;
        this.type = type;
        this.quantity = quantity;
        this.imagePath = imagePath;
    }

    // Getters & Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public boolean isAvailable() { return quantity > 0; }
}