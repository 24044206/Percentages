import java.util.Scanner;

public class Percentages2 {
    
    public static void computePercent(double num1, double num2) {
        double percent = (num1 / num2) * 100;
        System.out.println(num1 + " is " + percent + " percent of " + num2 + ".");
    }

    public static void main(String[] args) {
        Scanner input;
        input = new Scanner(System.in);
        
        System.out.print("Enter first number: ");
        double first = input.nextDouble();
        
        System.out.print("Enter second number: ");
        double second = input.nextDouble();
        
        computePercent(first, second);
        
        computePercent(second, first);
        
        input.close();
    }
}
