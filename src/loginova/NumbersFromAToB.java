package loginova;

import java.util.Scanner;

public class NumbersFromAToB {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Чтение чисел A и B
        System.out.print("Введите число A: ");
        int A = scanner.nextInt();

        System.out.print("Введите число B: ");
        int B = scanner.nextInt();

        System.out.println("Числа от " + A + " до " + B + ":");

        // Вывод чисел в зависимости от условия
        if (A < B) {
            // Вывод в порядке возрастания
            for (int i = A; i <= B; i++) {
                System.out.print(i + " ");
            }
        } else {
            // Вывод в порядке убывания
            for (int i = A; i >= B; i--) {
                System.out.print(i + " ");
            }
        }

        scanner.close();
    }
}

