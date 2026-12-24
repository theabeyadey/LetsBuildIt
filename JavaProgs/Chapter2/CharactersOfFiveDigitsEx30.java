import java.util.Scanner;

public class CharactersOfFiveDigitsEx30 {
	public static void main(String[] args) {

        Scanner inputNumber = new Scanner(System.in);
        
        System.out.print("Enter a 5-digit number: ");
        int enteredNumber = inputNumber.nextInt();

        int numberCounter = 0;

        int numberLength = enteredNumber;        

        while (numberLength != 0) {
            numberLength = numberLength / 10;
            numberCounter++;
        }

        if (numberCounter == 5 && enteredNumber > 0) {

            int pickOffNumber = 0;      

            pickOffNumber = enteredNumber / 10000;
            System.out.printf("%d   ", pickOffNumber);
            enteredNumber = enteredNumber - pickOffNumber * 10000;
    
            pickOffNumber = enteredNumber / 1000;
            System.out.printf("%d   ", pickOffNumber);
            enteredNumber = enteredNumber - pickOffNumber * 1000;

            pickOffNumber = enteredNumber / 100;
            System.out.printf("%d   ", pickOffNumber);
            enteredNumber = enteredNumber - pickOffNumber * 100;

            pickOffNumber = enteredNumber / 10;
            System.out.printf("%d   ", pickOffNumber);
            enteredNumber = enteredNumber - pickOffNumber * 10;

            pickOffNumber = enteredNumber / 1;
            System.out.printf("%d   ", pickOffNumber);

            System.out.println();

        } else {
            System.out.println("Invalid input, try again and enter a 5-digit number");
        }

	}
}
