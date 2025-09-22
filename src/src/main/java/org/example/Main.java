package org.example;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        task1(scanner);
        task2(scanner);
        task3();
        scanner.close();
    }

    public static void task1(Scanner scanner) {
        System.out.println("Тестовое задание 1: ");

        System.out.print("Введите первое целое число (a): ");
        int a = scanner.nextInt();
        System.out.print("Введите второе целое число (b): ");
        int b = scanner.nextInt();

        if (a > b) {
            System.out.println("a > b");
        } else if (a < b) {
            System.out.println("a < b");
        } else {
            System.out.println("a = b");
        }

        int sum = a + b;
        int difference = a - b;
        int product = a * b;
        double quotient = (b != 0) ? (double) a / b : Double.NaN;

        System.out.println("Сумма (a + b): " + sum);
        System.out.println("Разность (a - b): " + difference);
        System.out.println("Произведение (a * b): " + product);
        System.out.println("Частное (a / b): " + (b != 0 ? quotient : "Деление на ноль"));
    }

    public static void task2(Scanner scanner) {
        System.out.println("Тестовое задание 2: ");

        System.out.print("Введите первую строку (a): ");
        String a = scanner.next();

        System.out.print("Введите вторую строку (b): ");
        String b = scanner.next();

        if (a.equals(b)) {
            System.out.println("Строки идентичны");
        } else {
            System.out.println("Строки неидентичны");
        }
    }

    public static void task3() {
        System.out.println("Тестовое задание 3: ");
        int[] numbers = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        System.out.println("Чётные числа:");
        for (int number : numbers) {
            if (number % 2 == 0) {
                System.out.println(number);
            }
        }
    }
}