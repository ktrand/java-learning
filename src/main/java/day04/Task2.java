package day04;

import java.util.Scanner;

public class Task2 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Как тебя зовут?");
        String name = scanner.nextLine();

        System.out.println("Сколько тебе лет?");
        int age = scanner.nextInt();

        System.out.println(name + ", через 10 лет тебе будет " + (age + 10) + ".");
    }
}