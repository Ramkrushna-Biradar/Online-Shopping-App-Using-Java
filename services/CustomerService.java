package services;

import entities.Product;
import entities.Customer;
import entities.Order;
import java.util.List;

public class CustomerService {
    private ProductService productService;
    private OrderService orderService;

    public CustomerService(ProductService productService, OrderService orderService) {
        this.productService = productService;
        this.orderService = orderService;
    }

    public List<Product> browseProducts() {
        return productService.getAllProducts();
    }

    public void placeOrder(Customer customer) {
        orderService.createOrder(customer);
    }

    public List<Order> getOrdersByCustomer(Customer customer) {
        return orderService.getOrdersByCustomer(customer);
    }
}