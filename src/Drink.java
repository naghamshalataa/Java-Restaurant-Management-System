public class Drink extends MenuItem {//יורשת ממחלקה -MenuItem
    private String drinkType; // ניתן להשתמש ב-Enum עבור סוגים: SOFT_DRINK, ALCOHOLIC, HOT_DRINK
    private int volume;

    // Getters and Setters
    public String getDrinkType() {
        return drinkType;
    }

    public void setDrinkType(String drinkType) {
        this.drinkType = drinkType;
    }

    public int getVolume() {
        return volume;
    }

    public void setVolume(int volume) {
        this.volume = volume;
    }

    // עוקף את ההדפסהפרטים כדי לכלול פרטי משקה ספציפיים
    @Override
    public void printDetails() {
        super.printDetails();  // Call the parent class printDetails
        System.out.println("Drink Type: " + drinkType);
        System.out.println("Volume: " + volume + " ml");
    }
}
