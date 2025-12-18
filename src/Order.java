import java.util.ArrayList;
import java.util.List;

public class Order {
    private int orderId;
    private Customer customer;
    private List<MenuItem> dishes = new ArrayList<>();
    private double totalPrice;

    // Getters and Setters
    public int getOrderId() {
        return orderId;
    }

    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public List<MenuItem> getDishes() {
        return dishes;
    }

    public void setDishes(List<MenuItem> dishes) {
        this.dishes = dishes;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    // שיטה להוסיף מנה להזמנה
    public void addDish(MenuItem dish) {
        this.dishes.add(dish);  // מוסיפים את המנה להזמנה
    }

    // חשב מחיר כולל, החלת הנחה אם VIP
    public void calculateTotal() {
        double total = 0;
        for (MenuItem item : dishes) {
            total += item.getPrice();
        }
        if (customer.isVIP()) {
            total *= 0.9; // VIP discount
        }
        this.totalPrice = total;
    }

    // Print order details
    public void printOrderDetails() {
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getName());
        System.out.println("Total Price: " + totalPrice);
        dishes.forEach(dish -> dish.printDetails());  // Print each dish's details
    }
}
