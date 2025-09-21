package service;

import dao.ProductDao;
import dao.ProductDao;
import exception.DuplicateProductIdException;
import exception.ProductNotFoundException;
import model.Product;

import java.util.List;

public class ProductService {
    ProductDao productDao=new ProductDao();


    public  void addProduct(Product p)throws DuplicateProductIdException {
        productDao.addProduct(p);
    }

    public List<Product>getAllProducts(){
        return productDao.getAll();
    }

    public void findProductById(String id)throws ProductNotFoundException{
      var p=  productDao.findById(id);
        if (p==null){
            throw new ProductNotFoundException("no such id found");
        }
}

public List<Product>searchByKeyword(String keyword){
       return productDao.searchByKeyword(keyword);
}
}