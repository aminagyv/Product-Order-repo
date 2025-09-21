package dao;

import model.Order;

import java.util.ArrayList;
import java.util.List;

public class OrderDao {
    private List<Order>orders=new ArrayList<>();

    public void addOrder(Order o){
        orders.add(o);

    }

    public List<Order>getAllOrder(){
        return orders;
    }

}
