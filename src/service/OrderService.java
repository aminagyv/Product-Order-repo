package service;

import dao.OrderDao;
import dao.ProductDao;
import exception.ProductNotFoundException;
import model.Order;
import model.Product;

import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private OrderDao orderDao;
    private ProductDao productDao;
    List<Product> products = new ArrayList<>();

    public OrderService(OrderDao orderDao, ProductDao productDao) {
        this.orderDao = orderDao;
        this.productDao = productDao;
    }

    public OrderService() {

    }

    public void createOrder (String orderId, String customerName, List<String> productsId)throws ProductNotFoundException {

        for (String id:productsId){
            Product product=productDao.findById(id);
            if (product==null){
                throw new ProductNotFoundException("Product not found");
            }
            products.add(product);
        }

     }

     public List<Order> getAllOlders(){
return orderDao.getAllOrder();
     }

     public void searchByKeyword(String keyword){

        productDao.getAll().stream().filter(s->s.getName().toLowerCase().contains(keyword.toLowerCase())).toList();


     }

     public void increasePricesBy10(){
//        List<Product>p=productDao.getAll().stream().map();

     }


    public void createOrder(String costumerName, String orderId, String productsId) {
    }
}

