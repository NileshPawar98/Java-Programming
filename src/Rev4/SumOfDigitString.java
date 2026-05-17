package Rev4;

import java.util.Scanner;

public class SumOfDigitString {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a Number: ");
        String input = sc.next();

        int sum = 0;

        // Validate that input contains only digits
        if (!input.matches("\\d+")) {
            System.out.println("Invalid input! Only digits are allowed.");
            sc.close();
            return;
        }

        // Loop through each character in the string
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);   // e.g., '5'
            int digit = ch - '0';        // convert character to integer
            sum = sum + digit;
        }

        System.out.println("Sum of Digits: " + sum);

        sc.close();
    }
}
