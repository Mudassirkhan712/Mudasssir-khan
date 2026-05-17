import java.util.Scanner;

public class SimpleCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Simple Calculator");
        System.out.println("Enter first number:");
        double first = readDouble(scanner);
        System.out.println("Enter second number:");
        double second = readDouble(scanner);

        System.out.println("Choose an operation: + - * / %");
        String op = scanner.next();

        double result;
        switch (op) {
            case "+":
                result = first + second;
                break;
            case "-":
                result = first - second;
                break;
            case "*":
                result = first * second;
                break;
            case "/":
                if (second == 0) {
                    System.out.println("Error: Division by zero.");
                    scanner.close();
                    return;
                }
                result = first / second;
                break;
            case "%":
                if (second == 0) {
                    System.out.println("Error: Division by zero.");
                    scanner.close();
                    return;
                }
                result = first % second;
                break;
            default:
                System.out.println("Invalid operation.");
                scanner.close();
                return;
        }

        System.out.println("Result: " + result);
        scanner.close();
    }

    private static double readDouble(Scanner scanner) {
        while (!scanner.hasNextDouble()) {
            System.out.println("Invalid number. Please enter a valid number:");
            scanner.next();
        }
        return scanner.nextDouble();
    }
}
