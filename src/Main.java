import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Compound Interest Calculator
        Scanner scanner = new Scanner(System.in);

        double principal;
        double rate;
        int timesCompounded;
        int years;
        double amount;

        System.out.printf("Enter the principal amount: ");
        principal = scanner.nextDouble();

        System.out.printf("Enter the interest rate (in %%): "); // ESCAPED %
        rate = scanner.nextDouble() / 100;

        System.out.printf("Enter the # of times compounded per year: ");
        timesCompounded = scanner.nextInt();

        System.out.printf("Enter the # of years: ");
        years = scanner.nextInt();

        amount = principal * Math.pow(1 + rate / timesCompounded, timesCompounded * years);

        System.out.printf("The amount after %d years is %.2f%n", years, amount);

        scanner.close();

    }
}


