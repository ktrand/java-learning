package day04;

import java.util.Scanner;

public class Task7 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Цена:");
        int price = scanner.nextInt();

        System.out.println("Дали:");
        int paid = scanner.nextInt();

        int change = paid - price;
        int rest = change;

        int count1000 = rest / 1000;
        rest %= 1000;

        int count500 = rest / 500;
        rest %= 500;

        int count100 = rest / 100;
        rest %= 100;

        int count10 = rest / 10;
        rest %= 10;

        int count1 = rest;

        System.out.println("Сдача: " + change);
        System.out.println("1000 руб.: " + count1000);
        System.out.println("500 руб.: " + count500);
        System.out.println("100 руб.: " + count100);
        System.out.println("10 руб.: " + count10);
        System.out.println("1 руб.: " + count1);
    }
}