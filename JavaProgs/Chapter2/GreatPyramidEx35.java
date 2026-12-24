import java.util.Scanner;

public class GreatPyramidEx35 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of stones: ");
        double stones = input.nextDouble();

        System.out.print("Enter average weight per stone (tons): ");
        double weight = input.nextDouble();

        System.out.print("Enter number of years: ");
        double years = input.nextDouble();

        if (stones <= 0 || weight <= 0 || years <= 0) {
            System.out.println("All values must be positive.");
            input.close();
            return;
        }

        double totalWeight = stones * weight;

        double perYear = totalWeight / years;
        double perHour = perYear / (365 * 24);
        double perMinute = perHour / 60;

        System.out.printf("Weight per year: %.2f tons%n", perYear);
        System.out.printf("Weight per hour: %.2f tons%n", perHour);
        System.out.printf("Weight per minute: %.2f tons%n", perMinute);

    }
}
