import java.util.function.DoubleToIntFunction;

public class Main {

    //Задача 1: Чётность числа
    public static boolean isEven(int num) {
        return num % 2 == 0;
    }

    //Задача 2: Максимум из трёx
    public static int max3(int a, int b, int c) {
        return Math.max(a, Math.max(b, c));
    }
    //Задача 3: Модуль числа (перегрузка)
    public static int abs(int x) {
        if (x == -0) throw new IllegalArgumentException("это что вообще");

        return Math.abs(x);
    }
    //Задача 4: Безопасное деление
    public static int safeDivide(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Делить на ноль нельзя");
        }
        return a / b;
    }
    //Задача 5: Сумма массива
    public static int sum (int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Массив не может быть НИЧЕГО");
        }

        int result = 0;
        for (int value : arr) {
            result += value;
        }
        return result;
    }

    //Задача 6: Подсчёт положительных
    public static int sumPositive(int[] arr) {
        if (arr == null) throw new IllegalArgumentException("нельзя так делать");

        int count = 0;
        for (int value : arr) {
            if (value > 0) count++;
        }
        return count;
    }

    //СТРОКИ

    //Строка-1: Инвертировать строку
    public static String reverse(String str) {
        if (str == null) throw new IllegalArgumentException("ты странный");
        return new StringBuilder(str).reverse().toString();
    }

    //Строка-3: Удалить повторы пробелов
    public static String deleteSpaces(String s) {
        if (s == null) return null;
        return s.replaceAll("\\s+", " ").trim();
    }

    public static void main(String[] args) {

        System.out.println("задачи на метадон:");
        System.out.println("Задача 1 Чётность числа: " + isEven(7));
        System.out.println("Задача 2 Максимум из трёx: " +max3(7, -2, 3));
        System.out.println("Задача 3 Модуль числа (перегрузка): " + abs(-12));
        System.out.println("Задача 4 Безопасное деление: " + safeDivide(3, 1) );
        System.out.println("Задача 5 Сумма массива: " + sum(new int[] {0, 1, 2, 3, 2001}));
        System.out.println("Задача 6 Подсчёт положительных: " + sumPositive(new int[] {-3, -2, 0, 1}));

        System.out.println("задачи на строки:");
        String a = "мне  тапок                    заминировали";
        System.out.println("Строка-1: Инвертировать строку: " + reverse(deleteSpaces(a)));
        System.out.println("//Строка-3: Удалить повторы пробелов: " + deleteSpaces(a));





    }
}