package day03;

public class Task3 {

    public static void main(String[] args) {
        int number = 4725;

        int thousands = number / 1000;
        int hundreds = number / 100 % 10;
        int tens = number / 10 % 10;
        int ones = number % 10;
        int digitsSum = thousands + hundreds + tens + ones;

        System.out.println("Тысячи: " + thousands);
        System.out.println("Сотни: " + hundreds);
        System.out.println("Десятки: " + tens);
        System.out.println("Единицы: " + ones);
        System.out.println("Сумма цифр: " + digitsSum);
        // Задача 3. Цифры числа через / и %, потом их сумма (см. урок)
    }
}
