package dao;

import exception.DuplicateProductIdException;
import model.Product;

import java.util.ArrayList;
import java.util.List;

public class ProductDao {
   private List<Product> products = new ArrayList<>();


   public void addProduct(Product p) throws DuplicateProductIdException {
      for (Product product : products) {
         if (product.getId().equals(p.getId())) {
            throw new DuplicateProductIdException("id is equal");
         }
      }
      products.add(p);
   }


   public List<Product> getAll() {
      return products;
   }

   public Product findById(String id) {
      for (Product product : products) {
         if (product.getId().equals(id)) {
            return product;
         }


      }
 return null;  }

   public List<Product>searchByKeyword(String keyword){
      return products.stream().filter(p->p.getName().toLowerCase().contains(keyword.toLowerCase())).toList();



   }



}