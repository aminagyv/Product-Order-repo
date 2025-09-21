package model;

public class ClothingProduct extends Product{
    String size;
    public ClothingProduct(String name, String id, double prince,String size) {
        super(name, id, prince);
        this.size=size;
    }

    public String getSize() {
        return size;
    }
}
