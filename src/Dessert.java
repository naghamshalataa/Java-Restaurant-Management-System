public class Dessert extends MenuItem {//יורשת ממחלקה -MenuItem
    private int calories;
    private boolean containsSugar;

    // Getters and Setters
    public int getCalories() {
        return calories;
    }

    public void setCalories(int calories) {
        this.calories = calories;
    }

    public boolean isContainsSugar() {
        return containsSugar;
    }

    public void setContainsSugar(boolean containsSugar) {
        this.containsSugar = containsSugar;
    }

    // עוקף את פרטי ההדפסה כדי לכלול פרטי קינוח ספציפיים
    @Override
    public void printDetails() {
        super.printDetails();  // Call the parent class printDetails
        System.out.println("Calories: " + calories);
        System.out.println("Contains Sugar: " + containsSugar);
    }
}
