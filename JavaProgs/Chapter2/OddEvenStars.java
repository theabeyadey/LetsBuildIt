import java.util.Scanner;

public class OddEvenStars {
    public static void main(String[] args) {
        
        Scanner inputNumber = new Scanner(System.in);

        System.out.print("Enter number of rows: ");
        int numberOfRow = inputNumber.nextInt();
        System.out.print("Enter number of columns: ");
        int numberOfColumn = inputNumber.nextInt();
        
        for (int rowCount = 1; rowCount <= numberOfRow; rowCount++) {
            for (int columnCount = 1; columnCount <= numberOfColumn; columnCount++) {
                if (rowCount % 2 != 0) {
                    System.out.print("*  ");
                } else {
                    System.out.print("  *");
                }                
            }
            System.out.println();
        }

    }
}
