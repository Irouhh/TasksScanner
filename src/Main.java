import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        task1();
        task2();
        task3();
        task4();
    }

    public static void task1() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Привет! Как тебя зовут?");
        String name = scanner.nextLine();

        System.out.println("Приятно познакомиться,"  + name + "!");
        System.out.println("А сколько тебе лет?");

        String years = scanner.nextLine();
        System.out.println("Вот это да.." +years+ "..." + "Ну ты старпер");
    }

    public static void task2() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите первое число: ");
        int a = Integer.parseInt(scanner.nextLine());

        System.out.println("Введите действие (*, /, +, -): ");
        String d = scanner.nextLine();

        System.out.println("Введите второе число: ");
        int b = Integer.parseInt(scanner.nextLine());

        int result = 0;

        switch (d) {
            case "+":
                result = a + b;
                break;
            case "-":
                result = a - b;
                break;
            case "*":
                result = a * b;
                break;
            case "/":
                result = a / b;
                break;
            }

        System.out.println("Ответ: " + result);
    }

    public static void task3() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите число: ");
        int a = Integer.parseInt(scanner.nextLine());

        if (a % 2 == 0) {
            System.out.println("Число четное");
        } else {
            System.out.println("Число нечетное");
        }
    }

    public static void task4() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Вывод четных чисел до числа: ");
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 1; i <= n; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }
    }
}