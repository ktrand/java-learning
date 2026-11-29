package day03;

public class Task7 {

    public static void main(String[] args) {
        int deposit = 100000;
        int percent = 10;
        int years = 3;

        long total = Math.round(deposit * Math.pow(1 + percent / 100.0, years));
        long income = total - deposit;

        System.out.println("Через " + years + " г.: " + total);
        System.out.println("Доход: " + income);
        // Задача 7 ★. Вклад с процентами на проценты: сумма через years лет и доход, до целых рублей (см. урок)
    }
}
