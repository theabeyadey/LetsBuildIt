import java.util.Scanner;

public class CircleDiameterCircumferenceAreaCalculatorEx28 {
    public static void main(String[] args) {
        
        Scanner inputRadius = new Scanner(System.in);
        
        System.out.print("Enter the circle radius: ");
        float enteredRadius = inputRadius.nextFloat();

        System.out.printf("%s%f%n%s%f%n%s%f%n", "Diameter: ", 2 * enteredRadius, "Circumference: ", 2 * Math.PI * enteredRadius, "Area of Circle: ", Math.PI * (enteredRadius * enteredRadius));
        
    }
}
