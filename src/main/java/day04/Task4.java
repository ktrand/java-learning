package day04;

import java.util.Locale;
import java.util.Scanner;

public class Task4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in).useLocale(Locale.US);

        System.out.println("Сумма счёта:");
        double bill = scanner.nextDouble();

        System.out.println("Процент чаевых:");
        double percent = scanner.nextDouble();

        double tips = Math.round(bill * percent / 100.0 * 100) / 100.0;
        double total = Math.round((bill + tips) * 100) / 100.0;

        System.out.println("Чаевые: " + tips);
        System.out.println("Итого: " + total);
    }
}
