import java.util.Scanner;

public class FactorialAndSum {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a number (N): ");
        int N = scanner.nextInt();

        long factorial = 1;
        for (int i = 1; i <= N; i++) {
            factorial *= i;
        }
        int sum = 0;
        for (int i = 1; i <= N; i++) {
            sum += i;
        }
        System.out.println(N + "! = " + factorial);
        System.out.println("Sum of numbers from 1 to " + N + " = " + sum);

        scanner.close();
    }
}
