import java.util.*;
public class FoodItem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the Food Menu! ");
        System.out.println("1. juice\n2. ice cream\n3. biriyani\n4. burger");
        System.out.println("Enter the food item : ");
        String foodItem = sc.nextLine().toLowerCase();
        
        switch (foodItem) {
            case "juice":
                System.out.println("Price: Rs. 100");
                System.out.println("Details: FresLY made orange juice.");
                break;
            case "ice cream":
                System.out.println("Price: Rs.50");
                System.out.println("Details: creamy pure ice cream.");
                break;
            case "biriyani":
                System.out.println("Price: Rs. 250");
                System.out.println("Details: juicy chicken biriyani.");
                break;
            case "burger":
                System.out.println("Price: Rs. 350");
                System.out.println("Details: fully loaded cheese burger.");
                break;
            default:
                System.out.println("Sorry, we do not have that food item.");
        }
    }
}
