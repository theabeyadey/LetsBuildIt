import java.util.Scanner;

public class BMICalculatorEx33 {
    public static void main(String[] args) {
        Scanner inputValue = new Scanner(System.in);

        System.out.print("Enter your weight (In pounds): ");
        float userWeight = inputValue.nextFloat();

        System.out.print("Enter your height (In inches): ");
        float userheight = inputValue.nextFloat();

        if ((userWeight > 4.6 && userWeight < 801) && (userheight > 21.5 && userheight < 97)) {

            float userBMI = (userWeight * 703) / (userheight * userheight);
            System.out.println("Your BMI is " + userBMI);
            System.out.println();


            double underweightMax = Math.round(((18.5 * userheight * userheight) / 703) * 10.0) / 10.0;
            double healthyMax     = Math.round(((25.0 * userheight * userheight) / 703) * 10.0) / 10.0;
            double overweightMax  = Math.round(((30.0 * userheight * userheight) / 703) * 10.0) / 10.0;

            System.out.println("BMI Category                    Weight Range");
            System.out.println("Underweight (Below 18.5)        Less than " + underweightMax + " lbs");
            System.out.println("Healthy (18.5 - 24.9)           " + underweightMax + " to " + healthyMax + " lbs");
            System.out.println("Overweight (25.0 - 29.9)        " + healthyMax + " to " + overweightMax + " lbs");
            System.out.println("Obesity (30.0 or above)         More than " + overweightMax + " lbs");
            System.out.println();

            if (userBMI < 18.5f) {
                System.out.println("Your BMI category is Underweight, please pay more attention to your health.");
            } else if (userBMI < 25.0f) {
                System.out.println("Your BMI category is Healthy, kindly ensure to check your status every two weeks.");
            } else if (userBMI < 30.0f) {
                System.out.println("Your BMI category is Overweight, please carefully watch your diet and focus on more exercise daily.");
            } else {
                System.out.println("Your BMI category is Obesity, please visit the hospital and see a doctor as soon as possible.");
            }

        } else {
            System.out.println("Please recheck the values you entered and try again");
        }

    }
}

