package services;

import entities.Product;
import entities.Order;
import java.util.List;

public class AdminService {
    private ProductService productService;
    private OrderService orderService;

    public AdminService(ProductService productService, OrderService orderService) {
        this.productService = productService;
        this.orderService = orderService;
    }

    public void addProduct(Product product) {
        productService.addProduct(product);
    }

    public void removeProduct(int productId) {
        productService.removeProduct(productId);
    }

    public List<Product> viewProducts() {
        return productService.getAllProducts();
    }

    public void updateOrderStatus(int orderId, String status) {
        orderService.updateOrderStatus(orderId, status);
    }

    public List<Order> viewOrders() {
        return orderService.getAllOrders();
    }
}