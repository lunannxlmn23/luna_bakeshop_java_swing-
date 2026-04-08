package Model;

import java.util.ArrayList;

public class Transaction {
	//static counter to auto_create unique IDs
    private static int counter = 1;
    
    private int id;
    private String date;
    private ArrayList<Product> items = new ArrayList<>();
    private ArrayList<Integer> quantities = new ArrayList<>();
    private double totalAmount;

    //constructor creates a transaction with unique ID
    public Transaction(String date) {
        this.id = counter++;
        this.date = date;
        this.totalAmount = 0.0;
    }

    //GETTERS
    public int getId() { return id; }
    public String getDate() { return date; }
    public double getTotalAmount() { return totalAmount; }

    //add product + quantity to this transaction
    public void addItem(Product p, int qty){
        items.add(p);
        quantities.add(qty);
        totalAmount += p.getPrice() * qty;//update total
    }

    //getter for product list
    public ArrayList<Product> getItems() { return items; }
    //getter for quantity list
    public ArrayList<Integer> getQuantities() { return quantities; }
}