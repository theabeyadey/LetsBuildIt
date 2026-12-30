import java.util.Scanner;

public class Arithmetic217 {
	public static void main(String[] args) {
		Scanner inputNumber = new Scanner(System.in);

		System.out.print("Enter first number: ");
		int numberOne = inputNumber.nextInt();
        System.out.print("Enter second number: ");
		int numberTwo = inputNumber.nextInt();
        System.out.print("Enter third number: ");
		int numberThree = inputNumber.nextInt();

        int sum = numberOne + numberTwo + numberThree;
		int average = (int)sum / 3;
		int product = numberOne * numberTwo * numberThree;

		int largestNumber = numberOne;

        if (numberTwo > largestNumber) {
            largestNumber = numberTwo;
        }
        else if (numberThree > largestNumber) {
            largestNumber = numberThree;
        }

        int smallestNumber = numberOne;

        if (numberTwo < smallestNumber) {
            smallestNumber = numberTwo;
        }
        else if (numberThree < smallestNumber) {
            smallestNumber = numberThree;
        }

        System.out.println("Sum of Numbers: " + sum);
        System.out.println("Average of Numbers: " + average);
        System.out.println("Product of Numbers: " + product);
        System.out.println("Largest Number: " + largestNumber);
        System.out.println("Smallest Number: " + smallestNumber);

	}
}
