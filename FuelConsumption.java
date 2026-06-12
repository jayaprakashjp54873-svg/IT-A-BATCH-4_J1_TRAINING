mport java.util.Scanner;
public class FuelConsumption {
  public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);

      System.out.println("Enter the no of liters to fill the tank");
      double liters = sc.nextDouble();

      if (liters <= 0) {
          System.out.println((int)liters + " is an Invalid Input");
          return;
      }

      System.out.println("Enter the distance covered");
      double distance = sc.nextDouble();

      if (distance <= 0) {
          System.out.println((int)distance + " is an Invalid Input");
          return;
      }

      double litersPer100Km = (liters / distance) * 100;

      double miles = distance * 0.6214;
      double gallons = liters * 0.2642;
      double milesPerGallon = miles / gallons;

      System.out.printf("Liters/100KM\n%.2f\n", litersPer100Km);
      System.out.printf("Miles/gallons\n%.2f", milesPerGallon);

      sc.close();
  }
}