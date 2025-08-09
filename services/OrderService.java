package services;

import entities.Customer;
import entities.Order;
import entities.ShoppingCart;
import entities.Product;
import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private List<Order> orders = new ArrayList<>();

    public void createOrder(Customer customer) {
        ShoppingCart cart = customer.getShoppingCart();
        Order order = new Order(customer);
        for (var entry : cart.getItems().entrySet()) {
            order.addProduct(entry.getKey(), entry.getValue());
            entry.getKey().setStockQuantity(entry.getKey().getStockQuantity() - entry.getValue());
        }
        orders.add(order);
        customer.getOrders().add(order);
        cart.getItems().clear();
        System.out.println("Order placed successfully!");
    }

    public void updateOrderStatus(int orderId, String status) {
        for (Order order : orders) {
            if (order.getOrderId() == orderId) {
                order.setStatus(status);
                break;
            }
        }
    }

    public List<Order> getAllOrders() {
        return orders;
    }

    public List<Order> getOrdersByCustomer(Customer customer) {
        List<Order> customerOrders = new ArrayList<>();
        for (Order order : orders) {
            if (order.getCustomer().equals(customer)) {
                customerOrders.add(order);
            }
        }
        return customerOrders;
    }
}