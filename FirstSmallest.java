import java.util.Scanner;

public class FirstSmallest {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Declare variables
        int number1, number2, number3;

        // User input
        System.out.print("Enter first number: ");
        number1 = input.nextInt();

        System.out.print("Enter second number: ");
        number2 = input.nextInt();

        System.out.print("Enter third number: ");
        number3 = input.nextInt();

        // Check condition
        boolean isFirstSmallest = (number1 < number2 && number1 < number3);

        // Output
        System.out.println("Is the first number the smallest? " + isFirstSmallest);
    }
}