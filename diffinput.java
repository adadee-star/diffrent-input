import java.util.Scanner;

public class diffinput {

    // Pattern 1: Sum of digits recursively (for input "111")
    // Recursively adds each digit
    public static int sumDigits(String num) {
        if (num.length() == 0) {
            return 0;
        }
        return Integer.parseInt(num.charAt(0) + "") + sumDigits(num.substring(1));
    }

    // Pattern 2: Factorial recursion (for input 2)
    // Recursively calculates factorial
    public static long factorial(int n) {
        if (n <= 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    // Pattern 3: Power of base recursion (for input 3)
    // Recursively calculates 2^n
    public static long power(int exponent) {
        if (exponent == 0) {
            return 1;
        }
        return 2 * power(exponent - 1);
    }

    // Display results for each pattern
    public static void displayPattern1(String input1) {
        System.out.println("\n=== PATTERN 1: Sum of Digits (Input: " + input1 + ") ===");
        System.out.println("Task: Recursively sum all digits");
        int result = sumDigits(input1);
        System.out.println("Result: " + result);
        System.out.println("Explanation: " + input1 + " → 1+1+1 = " + result);
    }

    public static void displayPattern2(int input2) {
        System.out.println("\n=== PATTERN 2: Factorial (Input: " + input2 + ") ===");
        System.out.println("Task: Recursively calculate factorial");
        long result = factorial(input2);
        System.out.println("Result: " + result);
        System.out.println("Explanation: " + input2 + "! = 2 × 1 = " + result);
    }

    public static void displayPattern3(int input3) {
        System.out.println("\n=== PATTERN 3: Power of 2 (Input: " + input3 + ") ===");
        System.out.println("Task: Recursively calculate 2^n");
        long result = power(input3);
        System.out.println("Result: " + result);
        System.out.println("Explanation: 2^" + input3 + " = " + result);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║     Recursion with 3 Different Input Patterns         ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        // Input 1: String of digits (example: "111")
        System.out.print("\nEnter Input 1 (three 1's, e.g., 111): ");
        String input1 = scanner.nextLine().trim();
        displayPattern1(input1);

        // Input 2: Integer for factorial (example: 2)
        System.out.print("\nEnter Input 2 (a number for factorial, e.g., 2): ");
        int input2 = scanner.nextInt();
        displayPattern2(input2);

        // Input 3: Integer for power (example: 3)
        System.out.print("\nEnter Input 3 (exponent for 2^n, e.g., 3): ");
        int input3 = scanner.nextInt();
        displayPattern3(input3);

        System.out.println("\n╔════════════════════════════════════════════════════════╗");
        System.out.println("║                 Program Completed                      ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        scanner.close();
    }
}
