package day04;

import java.util.Scanner;

public class Task5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Сколько штук?");
        int count = scanner.nextInt();
        scanner.nextLine(); // «съедаем» перенос строки после числа

        System.out.println("Что заказываем?");
        String item = scanner.nextLine();

        System.out.println("Заказ: " + item + " x" + count);
    }
}
