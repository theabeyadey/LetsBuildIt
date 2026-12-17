import java.util.Scanner;
public class Arithmetic215 {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.print("Enter first integer: ");
		int number1 = input.nextInt();
		System.out.print("Enter second integer: ");
		int number2 = input.nextInt();

		int square1 = number1 * number1;
		int square2 = number2 * number2;

		System.out.println("Square of first number: " + square1);
		System.out.println("Square of second number: " + square2);
		System.out.println("Sum of squares: " + (square1 + square2));
		System.out.println("Difference of squares: " + (square1 - square2));
	}
}
