package model;

public class ElectronicsProduct extends Product{

   int warrantyPeriod;

    public ElectronicsProduct(String name, String id, double price,int warrantyPeriod) {
        super(name, id, price);
        this.warrantyPeriod=warrantyPeriod;
    }

    public int getWarrantyPeriod() {
        return warrantyPeriod;
    }
}
