import java.util.Scanner;

public class CubeDivisibleBySquareEx26 {
    public static void main(String[] args) {
        
        Scanner inputInteger = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int NumberOne = inputInteger.nextInt();
        System.out.print("Enter second number: ");
        int NumberTwo = inputInteger.nextInt();

		int firstNumberCube = NumberOne * NumberOne * NumberOne;
        int secondNumberSquare = NumberTwo * NumberTwo;
        int resultOfDivision = firstNumberCube / secondNumberSquare;

        if (firstNumberCube % secondNumberSquare == 0) {
            System.out.println("The square of " + NumberTwo + " is a multiple of the cube of " + NumberOne + " with the result: " + resultOfDivision);
        } else {
            System.out.println("Try again: The square of " + NumberTwo + " is not a multiple of the cube of " + NumberOne);
        }

    }
}
