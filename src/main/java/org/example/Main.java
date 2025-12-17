package org.example;
import java.util.Scanner;
public class Main {
    static int[] inputArray() {  //ввод массива с клавиатуры
        Scanner scanner = new Scanner(System.in);
        System.out.print("Сколько чисел будет в массиве? ");
        int n = scanner.nextInt();
        int[] a = new int[n]; // массив размером н
        System.out.println("Введите " + n + " чисел:");
        for (int i = 0; i < n; i++) {
            a[i] = scanner.nextInt(); // заполняем массив
        }
        return a; //возвращаем заполненный массив
    }
    static void printArray(int[] a) { // вывод массива
        System.out.print("[");
        for (int i = 0; i < a.length; i++) { //возвращает количество символов в объекте строки lengh
            System.out.print(a[i]);
            if (i != a.length - 1) {  //если не последний элемент то ставим пробел
                System.out.print(" ");
            }
        }
        System.out.println("]");
    }
    // 3. Функция решения задачи
    static int solution(int[] a) {   // Метод для поиска максимального количества ненулевых элементов между двумя нулями
        int max = 0;          // Максимальное количество ненулевых между нулями
        int count = 0;        // Счетчик текущих ненулевых элементов
        boolean f = false; // Флаг, указывающий на то, что найден первый ноль  для тру и фолз

        for (int i = 0; i < a.length; i++) { // перебираем элементы массива
            if (a[i] == 0) {  // Если текущий элемент - ноль
                if (f) { // Если уже был первый ноль
                    // Значит, это второй ноль
                    if (count > max) {
                        max = count; // Запоминаем максимум
                    }
                    count = 0; // Сбрасываем счетчик
                } else {
                    // Это первый найденный ноль
                    f = true; // устанавливаем флаг
                }
            } else { // Если элемент не ноль
                if (f) { // И если уже был первый ноль
                    count++;    // Увеличиваем счетчик
                }
            }
        }

        return max;// Возвращаем максимальное количество ненулевых элементов
    }
    // Функция для тестов
    static void test(int[] a, int testN) {
        System.out.println("Тест " + testN + ":");
        System.out.print("Массив: ");
        printArray(a);

        int result = solution(a);
        System.out.println("Ответ: " + result);
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // 10 простых тестов
        test(new int[]{1, 0, 2, 3, 0, 4}, 1);
        test(new int[]{0, 1, 2, 0, 3, 4, 0}, 2);
        test(new int[]{1, 2, 3, 4, 5}, 3);
        test(new int[]{0}, 4);
        test(new int[]{0, 0, 0, 0}, 5);
        test(new int[]{}, 6);
        test(new int[]{0, 1, 0, 2, 3, 0}, 7);
        test(new int[]{1, 0, 2, 3, 4, 5, 0}, 8);
        test(new int[]{0, 1, 2, 3}, 9);
        test(new int[]{1, 0, 0, 2, 0}, 10);


        System.out.print("Хотите ввести свой массив? (1 - да, 0 - нет): ");
        int c = scanner.nextInt();
        if (c == 1) {
            int[] mya = inputArray();
            System.out.println();
            System.out.print("Ваш массив: ");
            printArray(mya);
            int answer = solution(mya);
            System.out.println("Максимальное количество ненулевых между нулями: " + answer);

        }
    }
}