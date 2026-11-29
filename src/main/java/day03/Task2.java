package day03;

public class Task2 {

    public static void main(String[] args) {
        int sum = 640;
        int discountPercent = 15;

        int discount = sum * discountPercent / 100;
        int toPay = sum - discount;

        System.out.println("Сумма: " + sum);
        System.out.println("Скидка " + discountPercent + "%: " + discount);
        System.out.println("К оплате: " + toPay);
        // Задача 2. Скидка: сумма, скидка в рублях и к оплате (см. урок)
    }
}
