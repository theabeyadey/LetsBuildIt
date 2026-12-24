import java.util.Scanner;

public class DivisibleByThreeEx25 {
    public static void main(String[] args) {
        
        Scanner inputInteger = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int enteredNumber = inputInteger.nextInt();

        if (enteredNumber % 3 == 0) {
            System.out.println("The number: " + enteredNumber + " you entered is divisible by 3");
        } else {
            System.out.println("Invalid input, please enter a number divisible by 3");
        }

    }
}
