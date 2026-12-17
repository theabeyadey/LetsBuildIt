import java.util.Scanner;

public class Arithmetic216 {
	public static void main(String[] args) {
		Scanner inputNumber = new Scanner(System.in);

		System.out.print("Enter a number: ");
		int number = inputNumber.nextInt();

		int numberSquare = number * number;
		int constantNumber = 100;

		if (number >= constantNumber) {
			System.out.println(number + " is greater than or equal to " + constantNumber);
		}
		else {
				System.out.println(number + " is less than or not equal to " + constantNumber);
		}

		if (numberSquare >= constantNumber) {
			System.out.println(numberSquare + " is greater than or equal to " + constantNumber);
		}
		else {
				System.out.println(numberSquare + " is less than or not equal to " + constantNumber);
		}

	}
}
