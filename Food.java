import java.util.*;

public class Food {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int totalPrice = 0;

        System.out.println("Welcome to the Food Menu!");
        System.out.println("1. juice\n2. ice cream\n3. biriyani\n4. burger");
        System.out.print("Enter the food item: ");
        String foodItem = sc.nextLine().toLowerCase();

        switch (foodItem) {

            case "juice":
                System.out.println("Available Juices:");
                System.out.println("1. Orange Juice - Rs.100");
                System.out.println("2. Mango Juice - Rs.120");
                System.out.println("3. Apple Juice - Rs.110");

                System.out.print("Enter quantity: ");
                int juiceQty = sc.nextInt();

                totalPrice = 100 * juiceQty;  
                System.out.println("Details: Freshly made juices.");
                break;

            case "ice cream":
                System.out.println("Available Ice Creams:");
                System.out.println("1. Vanilla Ice Cream - Rs.50");
                System.out.println("2. Chocolate Ice Cream - Rs.70");
                System.out.println("3. Strawberry Ice Cream - Rs.60");

                System.out.print("Enter quantity: ");
                int iceQty = sc.nextInt();

                totalPrice = 50 * iceQty;     
                System.out.println("Details: Creamy and delicious ice creams.");
                break;

            case "biriyani":
                System.out.println("Available Biriyanis:");
                System.out.println("1. Chicken Biriyani - Rs.250");
                System.out.println("2. Mutton Biriyani - Rs.350");
                System.out.println("3. Egg Biriyani - Rs.180");
                System.out.println("4. Veg Biriyani - Rs.150");

                System.out.print("Enter quantity: ");
                int biriyaniQty = sc.nextInt();

                totalPrice = 250 * biriyaniQty;  
                System.out.println("Details: Authentic and spicy biriyanis.");
                break;

            case "burger":
                System.out.println("Available Burgers:");
                System.out.println("1. Cheese Burger - Rs.200");
                System.out.println("2. Chicken Burger - Rs.250");
                System.out.println("3. Veg Burger - Rs.150");
                System.out.println("4. Double Patty Burger - Rs.350");

                System.out.print("Enter quantity: ");
                int burgerQty = sc.nextInt();

                totalPrice = 200 * burgerQty;   
                System.out.println("Details: Fully loaded and tasty burgers.");
                break;

            default:
                System.out.println("Sorry, we do not have that food item.");
        }

        if (totalPrice > 0) {
            System.out.println("Total Price: Rs. " + totalPrice);
        }

        
    }
}