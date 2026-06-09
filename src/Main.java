// Варіант 21. Створити власний клас виключення

import java.util.Scanner;

class NegativeNumberException extends Exception {
    public NegativeNumberException(String message) {
        super(message);
    }
}

public class Main {

    static void checkAge(int age) throws NegativeNumberException {
        if (age < 0) {
            throw new NegativeNumberException("Помилка: Вік не може бути від'ємним (" + age + ")");
        }
        System.out.println("Вік прийнято: " + age);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Введіть ваш вік: ");

            if (!scanner.hasNextInt()) {
                throw new NumberFormatException("Ви ввели не число!");
            }

            int age = scanner.nextInt();

            checkAge(age);

        } catch (NegativeNumberException e) {
            System.out.println(">>> Власне виключення: " + e.getMessage());
        } catch (NumberFormatException e) {
            System.out.println(">>> Помилка вводу: " + e.getMessage());
        } finally {
            System.out.println("Програма завершила роботу.");
            scanner.close();
        }
    }
}