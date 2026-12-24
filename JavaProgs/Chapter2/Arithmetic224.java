import java.util.Scanner;

public class Arithmetic224 {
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


		int largestNumber = numberOne;

        if (numberTwo > largestNumber) {
            largestNumber = numberTwo;
        }
        if (numberThree > largestNumber) {
            largestNumber = numberThree;
        }
        if (numberFour > largestNumber) {
            largestNumber = numberFour;
        }
        if (numberFive > largestNumber) {
            largestNumber = numberFive;
        }


        int smallestNumber = numberOne;

        if (numberTwo < smallestNumber) {
            smallestNumber = numberTwo;
        }
        if (numberThree < smallestNumber) {
            smallestNumber = numberThree;
        }
        if (numberFour < smallestNumber) {
            smallestNumber = numberFour;
        }
        if (numberFive < smallestNumber) {
            smallestNumber = numberFive;
        }
        

        System.out.println("Largest Number: " + largestNumber);
        System.out.println("Smallest Number: " + smallestNumber);

	}
}
