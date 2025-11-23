package loginova;

import java.util.Scanner;

public class DigitSumRecursive {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите натуральное число N: ");
        int N = scanner.nextInt();

        if (N < 0) {
            System.out.println("Число должно быть натуральным!");
            return;
        }

        int sum = digitSum(N);
        System.out.println("Сумма цифр числа " + N + " равна: " + sum);

        scanner.close();
    }

    // Ультракомпактная версия с тернарным оператором
    public static int digitSum(int n) {
        return n < 10 ? n : (n % 10) + digitSum(n / 10);
    }
}

