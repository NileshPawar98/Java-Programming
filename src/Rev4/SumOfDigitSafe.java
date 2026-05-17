package Rev4;

import java.util.Scanner;

public class SumOfDigitSafe {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number: ");
        
        // Check if input is an integer
        if (!sc.hasNextInt()) {
            System.out.println("Invalid input! Please enter a valid integer.");
            sc.close();
            return;
        }

        int num = sc.nextInt();

        // Convert negative to positive (we only care about digits)
        if (num < 0) {
            num = -num;
        }

        int sum = 0;

        while (num > 0) {
            sum = sum + num % 10;
            num = num / 10;
        }

        System.out.println("Sum of Digits: " + sum);

        sc.close();
    }
}
