import java.util.Scanner;

public class shipcostCalculator
{
    public static void main(String[] args)
    {
        Scanner in = new Scanner(System.in);
        double itemPrice = 0;
        double shipCost = 0;
        String trash = "";

        System.out.println("Enter the item price: ");

        if (in.hasNextDouble()) { //checks if user types in valid #
            double price = in.nextDouble(); //reads input and stores it

            double shippingCost;
            if (price <= 100) {
                shippingCost = 0;
            } else
            {
                shippingCost = price * 0.02;
            }
            double totalPrice = price + shippingCost;

            System.out.println("Shipping cost: $" + shippingCost);
            System.out.println("Total Price: $" + totalPrice);
        }
        else
        {
            System.out.println("Invalid input. Please enter a number.");
        }
    }
}