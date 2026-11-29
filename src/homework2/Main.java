/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package homework2;

/**
 *
 * @author HP951
 */


import adapter.ExternalPayPalLib;
import adapter.PayPalAdapter;
import decorator.BasicOrderService;
import decorator.CachingOrderServiceDecorator;
import decorator.LoggingOrderServiceDecorator;
import decorator.OrderService;
import facade.CheckoutFacade;
import java.util.Scanner;
import model.Order;
import strategy.CardPayment;
import strategy.CashOnDeliveryPayment;
import strategy.PaymentStrategy;

public class Main {
    private static int nextOrderId = 1;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Decorate BasicOrderService with Logging and Caching without modifying the original class
        OrderService orderService = new CachingOrderServiceDecorator(
                new LoggingOrderServiceDecorator(
                        new BasicOrderService()
                )
        );

        CheckoutFacade checkoutFacade = new CheckoutFacade();
        Order currentOrder = null;

        while (true) {
            printMenu();
            System.out.print("Choose an option: ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    System.out.print("Enter item name: ");
                    String itemName = scanner.nextLine().trim();
                    if (itemName.isEmpty()) {
                        itemName = "Laptop";
                    }
                    System.out.print("Enter order amount: ");
                    double amount = readDouble(scanner, 150.0);

                    PaymentStrategy defaultStrategy = new CardPayment("****-****-****-1234");
                    currentOrder = new Order(nextOrderId++, itemName, amount, defaultStrategy);
                    orderService.saveOrder(currentOrder);
                    System.out.println("Order created: " + currentOrder);
                    break;

                case "2":
                    if (!ensureOrderExists(currentOrder)) break;
                    System.out.println("Select payment method:");
                    System.out.println("  a) Card Payment");
                    System.out.println("  b) Cash On Delivery");
                    System.out.println("  c) PayPal (via Adapter)");
                    System.out.print("Your choice: ");
                    String payChoice = scanner.nextLine().trim().toLowerCase();

                    if ("b".equals(payChoice)) {
                        currentOrder.setPaymentStrategy(new CashOnDeliveryPayment("Latakia - Main Street"));
                    } else if ("c".equals(payChoice)) {
                        currentOrder.setPaymentStrategy(new PayPalAdapter(new ExternalPayPalLib(), "USD"));
                    } else {
                        currentOrder.setPaymentStrategy(new CardPayment("****-****-****-9876"));
                    }
                    orderService.saveOrder(currentOrder);
                    break;

                case "3":
                    if (!ensureOrderExists(currentOrder)) break;
                    // Execute full checkout via Facade (includes payment and state update)
                    checkoutFacade.placeOrder(currentOrder);
                    orderService.saveOrder(currentOrder);
                    break;

                case "4":
                    if (!ensureOrderExists(currentOrder)) break;
                    currentOrder.ship();
                    orderService.saveOrder(currentOrder);
                    break;

                case "5":
                    if (!ensureOrderExists(currentOrder)) break;
                    currentOrder.deliver();
                    orderService.saveOrder(currentOrder);
                    break;

                case "6":
                    if (!ensureOrderExists(currentOrder)) break;
                    currentOrder.cancel();
                    orderService.saveOrder(currentOrder);
                    break;

                case "7":
                    if (!ensureOrderExists(currentOrder)) break;
                    Order fetched = orderService.findOrderById(currentOrder.getOrderId());
                    System.out.println("Order status: " + fetched);
                    break;

                case "8":
                    System.out.println("Goodbye!");
                    scanner.close();
                    return;

                case "9":
                    runFullDemoScenarios(checkoutFacade, orderService);
                    break;

                default:
                    System.out.println("Invalid choice, please try again.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n================ Order Management System ================");
        System.out.println("(1) Create Order");
        System.out.println("(2) Choose Payment Method");
        System.out.println("(3) Pay (Checkout via Facade)");
        System.out.println("(4) Ship");
        System.out.println("(5) Deliver");
        System.out.println("(6) Cancel");
        System.out.println("(7) Show Status");
        System.out.println("(8) Exit");
        System.out.println("(9) Run Full Demo Scenarios (For Testing & Screenshots)");
        System.out.println("=========================================================");
    }

    private static boolean ensureOrderExists(Order order) {
        if (order == null) {
            System.out.println("No active order found. Please select (1) to create an order first.");
            return false;
        }
        return true;
    }

    private static double readDouble(Scanner scanner, double fallback) {
        try {
            String line = scanner.nextLine().trim();
            return Double.parseDouble(line);
        } catch (NumberFormatException e) {
            return fallback;
        }
    }

    private static void runFullDemoScenarios(CheckoutFacade facade, OrderService orderService) {
        System.out.println("\n================ Scenario 1: Card Payment + Valid & Invalid Transitions ================");
        Order o1 = new Order(nextOrderId++, "Keyboard", 75.0, new CardPayment("****-1111"));
        orderService.saveOrder(o1);
        facade.placeOrder(o1);
        o1.ship();
        o1.deliver();
        // Attempt invalid transitions after Delivered
        o1.ship();
        o1.cancel();
        orderService.findOrderById(o1.getOrderId()); // Cache Hit

        System.out.println("\n================ Scenario 2: Cash On Delivery + Cancel Before Shipping ================");
        Order o2 = new Order(nextOrderId++, "Mouse", 30.0, new CashOnDeliveryPayment("Latakia"));
        orderService.saveOrder(o2);
        facade.placeOrder(o2);
        o2.cancel();
        o2.ship(); // Attempt shipping a cancelled order

        System.out.println("\n================ Scenario 3: PayPal via Adapter + Runtime Strategy Switch ================");
        Order o3 = new Order(nextOrderId++, "Monitor", 250.0, new CardPayment("****-2222"));
        o3.setPaymentStrategy(new PayPalAdapter(new ExternalPayPalLib(), "USD"));
        orderService.saveOrder(o3);
        facade.placeOrder(o3);
        o3.ship();
        o3.deliver();
    }
}