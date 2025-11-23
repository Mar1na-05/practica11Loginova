package loginova;

import java.util.Scanner;

public class DigitSumNumbers {
    private static int count = 0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите k (количество цифр): ");
        int k = scanner.nextInt();
        System.out.print("Введите s (сумма цифр): ");
        int s = scanner.nextInt();

        // Проверка на корректность входных данных
        if (k <= 0 || s < 0) {
            System.out.println("Некорректные входные данные");
            return;
        }

        // Начинаем с первой цифры (не может быть 0)
        findNumbers(k, s, 0, "", true);

        System.out.println("Количество " + k + "-значных чисел с суммой цифр " + s + ": " + count);

        scanner.close();
    }
    private static void findNumbers(int digitsLeft, int targetSum, int currentSum,
                                    String currentNumber, boolean isFirstDigit) {
        // Базовый случай: все цифры добавлены
        if (digitsLeft == 0) {
            if (currentSum == targetSum) {
                count++;
                System.out.println("Найдено число: " + currentNumber);
            }
            return;
        }

        // Определяем диапазон цифр
        int startDigit = isFirstDigit ? 1 : 0; // Первая цифра не может быть 0
        int endDigit = 9;

        // Оптимизация: если оставшаяся сумма слишком большая или маленькая
        if (currentSum + endDigit * digitsLeft < targetSum) {
            return; // Не сможем достичь нужной суммы
        }
        if (currentSum + startDigit * digitsLeft > targetSum) {
            return; // Уже превысили сумму
        }

        // Перебираем все возможные цифры для текущей позиции
        for (int digit = startDigit; digit <= endDigit; digit++) {
            if (currentSum + digit <= targetSum) {
                findNumbers(digitsLeft - 1, targetSum, currentSum + digit,
                        currentNumber + digit, false);
            }
        }
    }
}
