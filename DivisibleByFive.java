import java.util.Scanner;

public class DivisibleByFive {

    public static void main(String[] args) {

        // Create scanner object for user input
        Scanner input = new Scanner(System.in);

        // Declare variable for number
        int number;

        // Ask user to enter number
        System.out.print("Enter a number: ");
        number = input.nextInt();

        // Check divisibility
        boolean isDivisible = (number % 5 == 0);

        // Display result
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);
    }
}