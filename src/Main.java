import java.util.ArrayList;
import java.util.List;

public class Main {

    // שיטה להדפסת פרטים של פריט תפריט (Dish, Drink, Dessert)
    public static void printDishDetails(MenuItem dish) {
        System.out.println("Dish Details:");
        dish.printDetails();
        System.out.println();
    }

    // שיטה להדפסת פרטים של לקוח
    public static void printCustomerDetails(Customer customer) {
        System.out.println("Customer Details:");
        customer.printDetails();
        System.out.println();
    }

    // שיטה להדפסת פרטים של הזמנה
    public static void printOrderDetails(Order order) {
        System.out.println("Order Details:");
        order.printOrderDetails();
        System.out.println();
    }

    public static void main(String[] args) {
        // לִיצוֹר MenuItems (Dish, Dessert, Drink)
        Dish dish1 = new Dish();
        dish1.setDishId(1);
        dish1.setName("Steak");
        dish1.setPrice(30.00);
        dish1.setVegan(false);
        dish1.setPrepTime(15);
        dish1.addAvailableSide("Fries");
        dish1.addAvailableSide("Salad");

        Dessert dessert1 = new Dessert();
        dessert1.setDishId(2);
        dessert1.setName("Chocolate Cake");
        dessert1.setPrice(7.50);
        dessert1.setVegan(false);
        dessert1.setCalories(350);
        dessert1.setContainsSugar(true);

        Drink drink1 = new Drink();
        drink1.setDishId(3);
        drink1.setName("Coke");
        drink1.setPrice(5.00);
        drink1.setVegan(true);
        drink1.setDrinkType("SOFT_DRINK");
        drink1.setVolume(500);

        // Customer
        Customer customer1 = new Customer();
        customer1.setCustomerId(101);
        customer1.setName("John Doe");
        customer1.setPhone("123456789");
        customer1.setVIP(true);

        // Order
        Order order1 = new Order();
        order1.setOrderId(201);
        order1.setCustomer(customer1);
        order1.addDish(dish1);
        order1.addDish(dessert1);
        order1.addDish(drink1);
        order1.calculateTotal();  // חשב את המחיר הכולל של ההזמנה

        // הדפס פרטים של items, customer, and order
        printDishDetails(dish1);
        printDishDetails(dessert1);
        printDishDetails(drink1);
        printCustomerDetails(customer1);
        printOrderDetails(order1);
    }
}
