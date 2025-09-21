package model;

import java.util.List;

public class Order {
  private   String orderId;
   private String customerName;
    private List<Product> products;

    public Order(String orderId, String customerName, List<Product> products) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.products = products;
    }

    public String getOrderId() {
        return orderId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<Product> getProducts() {
        return products;
    }

    public String toString(){
        return "OrderId: "+orderId+" CustomerName: "+customerName+" Product: "+products;
    }
}
