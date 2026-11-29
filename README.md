# Homework2 - Order Management System (Design Patterns)

## 1. How to Run
1. Open the `Homework2` folder inside an IDE (such as **NetBeans IDE** or IntelliJ IDEA) or open a terminal / Command Prompt inside the `Homework2` directory.
2. Ensure the project encoding is set to `UTF-8`, then compile and run `Main.java`:
   - **Using NetBeans IDE:** Right-click the project -> **Clean and Build**, then click **Run** (`F6`).
   - **Using Command Line (CMD / Terminal):**
     ```bash
     mkdir out
     javac -encoding UTF-8 -d out src/state/*.java src/strategy/*.java src/adapter/*.java src/facade/*.java src/decorator/*.java src/model/*.java src/Main.java
     java -cp out Main
     ```
3. In the console menu, choose options `1` to `8` to test operations interactively, or enter `9` to run the full automated test scenarios.

---

## 2. Design Patterns Table

| Pattern Name | Participating Classes & Interfaces | File Location (File Name) | Problem Solved |
| :--- | :--- | :--- | :--- |
| **State** | `OrderState`, `PendingState`, `PaidState`, `ShippedState`, `DeliveredState`, `CancelledState`, `Order` | `src/state/OrderState.java`<br>`src/state/PendingState.java`<br>`src/state/PaidState.java`<br>`src/state/ShippedState.java`<br>`src/state/DeliveredState.java`<br>`src/state/CancelledState.java`<br>`src/model/Order.java` | Changes order behavior dynamically based on its internal state (`Pending`, `Paid`, `Shipped`, `Delivered`, `Cancelled`) and blocks invalid state transitions without cluttering `Order` with `if/else` chains. |
| **Strategy** | `PaymentStrategy`, `CardPayment`, `CashOnDeliveryPayment`, `PayPalAdapter`, `Order` | `src/strategy/PaymentStrategy.java`<br>`src/strategy/CardPayment.java`<br>`src/strategy/CashOnDeliveryPayment.java`<br>`src/model/Order.java` | Enables selecting and switching payment methods at runtime and adding future payment methods without `if/else` or `switch` statements inside the payment execution logic. |
| **Adapter** | `PaymentStrategy`, `PayPalAdapter`, `ExternalPayPalLib` | `src/adapter/PayPalAdapter.java`<br>`src/adapter/ExternalPayPalLib.java` | Adapts the incompatible external library interface `makeTransaction(double value, String currency)` to the system's expected `pay(double amount)` interface without modifying the external library. |
| **Facade** | `CheckoutFacade`, `InventoryService`, `ShippingService`, `NotificationService`, `Order` | `src/facade/CheckoutFacade.java`<br>`src/facade/InventoryService.java`<br>`src/facade/ShippingService.java`<br>`src/facade/NotificationService.java` | Provides a single unified `placeOrder(Order)` method that coordinates inventory check, payment, shipping, notification, and order state update so `Main` calls it once without subsystem complexity. |
| **Decorator** | `OrderService`, `BasicOrderService`, `OrderServiceDecorator`, `LoggingOrderServiceDecorator`, `CachingOrderServiceDecorator` | `src/decorator/OrderService.java`<br>`src/decorator/BasicOrderService.java`<br>`src/decorator/OrderServiceDecorator.java`<br>`src/decorator/LoggingOrderServiceDecorator.java`<br>`src/decorator/CachingOrderServiceDecorator.java` | Dynamically adds **Logging** and **Caching** responsibilities around `BasicOrderService` without modifying the original service class. |

---

## 3. UML Diagram

![UML Class Diagram](uml_diagram.png)

**Design Patterns Annotated on the UML Diagram:**
* **State Pattern:** `Order` (Context) aggregates `OrderState`, implemented by `PendingState`, `PaidState`, `ShippedState`, `DeliveredState`, and `CancelledState`.
* **Strategy Pattern:** `Order` holds a `PaymentStrategy` reference implemented by `CardPayment`, `CashOnDeliveryPayment`, and `PayPalAdapter`.
* **Adapter Pattern:** `PayPalAdapter` implements `PaymentStrategy` and wraps `ExternalPayPalLib`.
* **Facade Pattern:** `CheckoutFacade` coordinates `InventoryService`, `ShippingService`, and `NotificationService` via `placeOrder(Order)`.
* **Decorator Pattern:** `OrderServiceDecorator` implements and wraps `OrderService`, extended by `LoggingOrderServiceDecorator` and `CachingOrderServiceDecorator`.

---

## 4. Execution Example

![Card Payment Scenario](screenshots/card_scenario-1.png)
![Card Payment Scenario](screenshots/card_scenario-2.png)
![Card Payment Scenario](screenshots/card_scenario-3.png)
![Cash On Delivery Scenario](screenshots/CashOnDelivery-1.png)
![Cash On Delivery Scenario](screenshots/CashOnDelivery-2.png)
![Cash On Delivery Scenario](screenshots/CashOnDelivery-3.png)
![Cash On Delivery Scenario](screenshots/CashOnDelivery-4.png)
![PayPal Adapter Scenario](screenshots/paypal_scenario-1.png)
![PayPal Adapter Scenario](screenshots/paypal_scenario-2.png)
![PayPal Adapter Scenario](screenshots/paypal_scenario-3.png)
![PayPal Adapter Scenario](screenshots/paypal_scenario-4.png)

## 5. Group Information (Group Number, Student Names & IDs)

* **Group Number:** `[INSERT GROUP NUMBER HERE]`

| # | Student Name | Student ID | Assigned Design Pattern |
| :--- | :--- | :--- | :--- |
| 1 | **Ola Mohsen Fazaa** (علا محسن فزع) | `1717054548` | **State Pattern** |
| 2 | **Shaha Ismail Jawish** (شاها اسماعيل جاويش) | `1722197913` | **Strategy Pattern** |
| 3 | **Mohammad Fahd Jumaa** (محمد فهد جمعة) | `1723241978` | **Adapter Pattern** |
| 4 | **Batool Imad Al-Din Zalaqat** (بتول عماد الدين زلقط) | `1720055476` | **Facade Pattern** |
| 5 | **Firdous Mohammad Hadiya** (فردوس محمد هديه) | `1722198037` | **Decorator Pattern** |
