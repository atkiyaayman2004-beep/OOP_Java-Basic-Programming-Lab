import java.util.Scanner;
public class FormulaComputation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first value: ");
        double a = input.nextDouble();

        System.out.print("Enter second value: ");
        double b = input.nextDouble();

        System.out.print("Enter third value: ");
        double c = input.nextDouble();

        System.out.print("Enter forth value: ");
        double d = input.nextDouble();

        System.out.print("Enter fifth value: ");
        double e = input.nextDouble();

        double result = 4.0 * (1 - (1.0 / a) + (1.0 / b) - (1.0 / c) + (1.0 / d) - (1.0 / e));

        System.out.println("Result = " + result);

        input.close();
    }
}