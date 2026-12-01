package sandbox;

import java.util.Scanner;

public class Playground {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Как тебя зовут?");
        String name = scanner.nextLine();

        System.out.println("Привет, " + name + "!");

        scanner = new Scanner(System.in);
        System.out.println("Введи два числа:");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        System.out.println("Сумма: " + (a + b));

        scanner = new Scanner(System.in);

        System.out.println("Длина комнаты, м:");
        double length = scanner.nextDouble();
        System.out.println("Ширина комнаты, м:");
        double width = scanner.nextDouble();

        double area = length * width;
        System.out.println("Площадь: " + area + " кв. м");
    }
}