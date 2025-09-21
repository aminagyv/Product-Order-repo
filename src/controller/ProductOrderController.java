package controller;

import exception.DuplicateProductIdException;
import model.ElectronicsProduct;
import controller.ProductOrderController;
import model.Order;
import model.Product;
import service.OrderService;
import service.ProductService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ProductOrderController {



        Scanner sc = new Scanner(System.in);
        ProductService productService = new ProductService();
        OrderService orderService = new OrderService();


        public void menu () {
            boolean start = true;
            while (true) {
                System.out.println("\n==== Menu ====");
                System.out.println("1. Add Product");
                System.out.println("2. List All Products");
                System.out.println("3. Search Product");
                System.out.println("4. Increase Prices by 10%");
                System.out.println("5. Create Order");
                System.out.println("6. List All Orders");
                System.out.println("0. Exit");
                System.out.print("Please enter your choice: ");

                int step = sc.nextInt();
                sc.nextLine();
                switch (step) {
                    case 1:
                        addProduct();
                        break;
                    case 2:
                        getAllProducts();
                        break;
                    case 3:
                        searchProduct();
                        break;
                    case 5:
                        createOrder();
                        break;
                    case 6:
                        getAllAllOrders();
                        break;
                    case 0:
                        System.out.println("Good bye");
                }
            }

        }

        public void addProduct () {
            System.out.print("Enter product type (electronics/clothing): ");
            String type = sc.nextLine();

            System.out.print("Enter product id: ");
            String id = sc.nextLine();

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            if (type.equalsIgnoreCase("electronics")) {
//           Product p=new ElectronicsProduct(name,id,); burada priceni vermek isteyirem ama cixmir
            }


        }

        public void getAllProducts () {
            productService.getAllProducts();
        }
        public void searchProduct () {
            System.out.println("Enter keyword");
            String keyword = sc.nextLine();
            productService.searchByKeyword(keyword);
        }

        public void createOrder () {
            System.out.println("Enter order id:");
            String orderId = sc.nextLine();
            System.out.println("Enter costumer name:");
            String costumerName = sc.nextLine();
            System.out.println("Enter product id:");
            String productsId = sc.nextLine();

            orderService.createOrder(costumerName, orderId, productsId);

        }
        public void getAllAllOrders () {
            orderService.getAllOlders();
        }

    }


