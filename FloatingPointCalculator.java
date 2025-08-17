import java.util.Scanner;

public class FloatingPointCalculator {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int count = 0;
        double total = 0;
        double max = Double.NEGATIVE_INFINITY;
        double min = Double.POSITIVE_INFINITY;

        while (count < 5) {  
            System.out.print("Enter floating-point number " + (count + 1) + ": ");
            
            if (input.hasNextDouble()) {  
                double number = input.nextDouble();
                total += number;

                if (number > max) {
                    max = number;
                }
                if (number < min) {
                    min = number;
                }

                count++;
            } else {
                System.out.println("Invalid input. Please enter a number.");
                input.next(); 
            }
        }

        double average = total / 5;
        double interest = total * 0.20;

        System.out.println("\nResults:");
        System.out.println("Total = " + total);
        System.out.println("Average = " + average);
        System.out.println("Maximum = " + max);
        System.out.println("Minimum = " + min);
        System.out.println("Interest on total at 20% = " + interest);

        input.close();
    }
}
