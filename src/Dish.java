//נגם שלאעטה 325219012
//מרח סח 214295677
import java.util.ArrayList;
import java.util.List;

public class Dish extends MenuItem {//יורשת ממחלקה -MenuItem
    private List<String> availableSides = new ArrayList<>();
    private int prepTime;

    // Getters and Setters
    public List<String> getAvailableSides() {
        return availableSides;
    }

    public void setAvailableSides(List<String> availableSides) {
        this.availableSides = availableSides;
    }

    public int getPrepTime() {
        return prepTime;
    }

    public void setPrepTime(int prepTime) {
        this.prepTime = prepTime;
    }

    // הוסף צד למנה
    public void addAvailableSide(String side) {
        this.availableSides.add(side);  // הוסף את הצד לרשימת הצדדים הזמינים
    }

    // דחוף את פרטי ההדפסה כדי לכלול פרטי מנה ספציפיים
    @Override
    public void printDetails() {
        super.printDetails();  // Call the parent class printDetails
        System.out.println("Available Sides: " + availableSides);
        System.out.println("Preparation Time: " + prepTime + " minutes");
    }
}
