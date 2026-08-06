import java.util.Scanner;
public class ExpressionEvaluation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter first number: ");
        double a = input.nextDouble();

        System.out.print("Enter second number: ");
        double b = input.nextDouble();

        System.out.print("Enter third number: ");
        double c = input.nextDouble();

        System.out.print("Enter fourth number: ");
        double d = input.nextDouble();

        System.out.print("Enter fifth number: ");
        double e = input.nextDouble();

        System.out.print("Enter sixth number: ");
        double f = input.nextDouble();

        double result = ((a * b - c * c) / (d - e)) / f;

        System.out.println("Result = " + result);

        input.close();
    }
    }
    

