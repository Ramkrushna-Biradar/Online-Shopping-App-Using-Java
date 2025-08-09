package app;

import entities.*;
import services.*;

import java.util.*;

public class OnlineShoppingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ProductService productService = new ProductService();
        OrderService orderService = new OrderService();
        AdminService adminService = new AdminService(productService, orderService);
        CustomerService customerService = new CustomerService(productService, orderService);

        List<Admin> admins = new ArrayList<>();
        List<Customer> customers = new ArrayList<>();

        while (true) {
            System.out.println("1. Admin Menu");
            System.out.println("2. Customer Menu");
            System.out.println("3. Exit");
            int choice = sc.nextInt();

            if (choice == 1) {
                while (true) {
                    System.out.println("Admin Menu:");
                    System.out.println("1. Add Product");
                    System.out.println("2. Remove Product");
                    System.out.println("3. View Products");
                    System.out.println("4. Create Admin");
                    System.out.println("5. View Admins");
                    System.out.println("6. Update Order Status");
                    System.out.println("7. View Orders");
                    System.out.println("8. Return");

                    int adminChoice = sc.nextInt();
                    if (adminChoice == 1) {
                        System.out.print("Enter Product ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter Product Name: ");
                        String name = sc.next();
                        System.out.print("Enter Product Price: ");
                        double price = sc.nextDouble();
                        System.out.print("Enter Stock Quantity: ");
                        int qty = sc.nextInt();
                        adminService.addProduct(new Product(id, name, price, qty));
                        System.out.println("Product added successfully!");
                    } else if (adminChoice == 2) {
                        System.out.print("Enter Product ID to remove: ");
                        int id = sc.nextInt();
                        adminService.removeProduct(id);
                        System.out.println("Product removed successfully!");
                    } else if (adminChoice == 3) {
                        adminService.viewProducts().forEach(System.out::println);
                    } else if (adminChoice == 4) {
                        System.out.print("Enter Admin ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter Username: ");
                        String uname = sc.nextLine();
                        System.out.print("Enter Email: ");
                        String email = sc.next();
                        admins.add(new Admin(id, uname, email));
                        System.out.println("Admin created successfully!");
                    } else if (adminChoice == 5) {
                        admins.forEach(System.out::println);
                    } else if (adminChoice == 6) {
                        System.out.print("Enter Order ID: ");
                        int oid = sc.nextInt();
                        System.out.print("Enter new status (Completed/Delivered/Cancelled): ");
                        String status = sc.next();
                        adminService.updateOrderStatus(oid, status);
                    } else if (adminChoice == 7) {
                        adminService.viewOrders().forEach(System.out::println);
                    } else if (adminChoice == 8) {
                        break;
                    }
                }
            } else if (choice == 2) {
                while (true) {
                    System.out.println("Customer Menu:");
                    System.out.println("1. Create Customer");
                    System.out.println("2. View Customers");
                    System.out.println("3. Place Order");
                    System.out.println("4. View Orders");
                    System.out.println("5. View Products");
                    System.out.println("6. Return");

                    int custChoice = sc.nextInt();
                    if (custChoice == 1) {
                        System.out.print("Enter User ID: ");
                        int id = sc.nextInt();
                        System.out.print("Enter Username: ");
                        String uname = sc.nextLine();
                        System.out.print("Enter Email: ");
                        String email = sc.next();
                        System.out.print("Enter Address: ");
                        String addr = sc.nextLine();
                        customers.add(new Customer(id, uname, email, addr));
                        System.out.println("Customer created successfully!");
                    } else if (custChoice == 2) {
                        customers.forEach(System.out::println);
                    } else if (custChoice == 3) {
                        System.out.print("Enter Customer ID: ");
                        int cid = sc.nextInt();
                        Customer cust = customers.stream().filter(c -> c.getUserId() == cid).findFirst().orElse(null);
                        if (cust != null) {
                            while (true) {
                                System.out.print("Enter Product ID to add to order (or -1 to complete): ");
                                int pid = sc.nextInt();
                                if (pid == -1) break;
                                Product prod = productService.findProductById(pid);
                                if (prod != null) {
                                    System.out.print("Enter quantity: ");
                                    int qty = sc.nextInt();
                                    cust.getShoppingCart().addProduct(prod, qty);
                                }
                            }
                            customerService.placeOrder(cust);
                        } else {
                            System.out.println("Customer not found!");
                        }
                    } else if (custChoice == 4) {
                        System.out.print("Enter Customer ID: ");
                        int cid = sc.nextInt();
                        Customer cust = customers.stream().filter(c -> c.getUserId() == cid).findFirst().orElse(null);
                        if (cust != null) {
                            customerService.getOrdersByCustomer(cust).forEach(System.out::println);
                        }
                    } else if (custChoice == 5) {
                        customerService.browseProducts().forEach(System.out::println);
                    } else if (custChoice == 6) {
                        break;
                    }
                }
            } else if (choice == 3) {
                System.out.println("Exiting...");
                break;
            }
        }
    }
}
