package model;
import model.Product;

public abstract class Product {
   private String name;
   private String id;
   private double price;

    public Product(String name, String id, double prince) {
        this.name = name;
        this.id = id;
        this.price = prince;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getPrince() {
        return price;
    }

    public void setPrince(double prince) {
        this.price= prince;
    }
}
