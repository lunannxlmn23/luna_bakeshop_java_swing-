package Manager;

import Model.Product;

import java.util.ArrayList;

//manage lists of products
public class ProductManager {
    private ArrayList<Product> products;//hold product objects

    //creates new empty array list and stores it in products
    public ProductManager() {
        products = new ArrayList<>();
    }
    
    //add product object
    public void addProduct(Product p) {
        products.add(p);//puts product at the end of list
    }

    //remove products by name
    public void removeProduct(String name) {
    	//check each product if it is true that product is removed
        products.removeIf(p -> p.getName().equals(name));
    }

    //returns whole product list(other class can call this to read the list)
    public ArrayList<Product> getProducts() {
        return products;
    }

    public ArrayList<Product> searchProducts(String keyword) {//finds products whose name contains the keyword 
        ArrayList<Product> result = new ArrayList<>();//creates empty result list
        for(Product p : products) {
            if(p.getName().toLowerCase().contains(keyword.toLowerCase()))//checks if the product name contains the keyword, case-insensitive
                result.add(p);//if match add p to result
        }
        return result;//return result list
    }
}