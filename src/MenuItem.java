public class MenuItem {
    private int dishId;
    private String name;
    private double price;
    private boolean isVegan;

    // Getter and Setter methods for private
    public int getDishId() {
        return dishId;
    }

    public void setDishId(int dishId) {
        this.dishId = dishId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isVegan() {
        return isVegan;
    }

    public void setVegan(boolean isVegan) {
        this.isVegan = isVegan;
    }

    //מדפיס את פרטי המנה, כולל מזהה, שם, מחיר ומידע על האם המנה טבעונית
    public void printDetails() {
        System.out.println("Dish ID: " + dishId);
        System.out.println("Name: " + name);
        System.out.println("Price: " + price);
        System.out.println("Vegan: " + isVegan);
    }
}
