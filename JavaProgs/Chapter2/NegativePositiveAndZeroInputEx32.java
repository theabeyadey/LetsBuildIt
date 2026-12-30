import java.util.Scanner;

public class NegativePositiveAndZeroInputEx32 {
	public static void main(String[] args) {
		Scanner inputNumber = new Scanner(System.in);

		System.out.print("Enter first number: ");
		int numberOne = inputNumber.nextInt();
        System.out.print("Enter second number: ");
		int numberTwo = inputNumber.nextInt();
        System.out.print("Enter third number: ");
		int numberThree = inputNumber.nextInt();
		System.out.print("Enter fourth number: ");
		int numberFour = inputNumber.nextInt();
        System.out.print("Enter fifth number: ");
		int numberFive = inputNumber.nextInt();

		if (numberOne > 0) {
            System.out.printf("%s%d%s%n","The number ", numberOne, " is a positive number.");
        }
        else if (numberOne < 0) {
            System.out.printf("%s%d%s%n","The number ", numberOne, " is a negative number.");
        } else {
            System.out.printf("%s%d%s%n","The number ", numberOne, " is zero.");
        }

        if (numberTwo > 0) {
            System.out.printf("%s%d%s%n","The number ", numberTwo, " is a positive number.");
        }
        else if (numberTwo < 0) {
            System.out.printf("%s%d%s%n","The number ", numberTwo, " is a negative number.");
        } else {
            System.out.printf("%s%d%s%n","The number ", numberTwo, " is zero.");
        }

        if (numberThree > 0) {
            System.out.printf("%s%d%s%n","The number ", numberThree, " is a positive number.");
        }
        else if (numberThree < 0) {
            System.out.printf("%s%d%s%n","The number ", numberThree, " is a negative number.");
        } else {
            System.out.printf("%s%d%s%n","The number ", numberThree, " is zero.");
        }

        if (numberFour > 0) {
            System.out.printf("%s%d%s%n","The number ", numberFour, " is a positive number.");
        }
        else if (numberFour < 0) {
            System.out.printf("%s%d%s%n","The number ", numberFour, " is a negative number.");
        } else {
            System.out.printf("%s%d%s%n","The number ", numberFour, " is zero.");
        }

        if (numberFive > 0) {
            System.out.printf("%s%d%s%n","The number ", numberFive, " is a positive number.");
        }
        else if (numberFive < 0) {
            System.out.printf("%s%d%s%n","The number ", numberFive, " is a negative number.");
        } else {
            System.out.printf("%s%d%s%n","The number ", numberFive, " is zero.");
        }
    
		
	}
}
