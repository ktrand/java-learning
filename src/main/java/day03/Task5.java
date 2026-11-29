package day03;

public class Task5 {

    public static void main(String[] args) {
        int bigDiameter = 30;
        int smallDiameter = 20;

        double bigRadius = bigDiameter / 2.0;
        double smallRadius = smallDiameter / 2.0;

        double bigArea = Math.round(Math.PI * bigRadius * bigRadius * 100) / 100.0;
        double twoSmallArea = Math.round(2 * Math.PI * smallRadius * smallRadius * 100) / 100.0;

        System.out.println("Одна пицца " + bigDiameter + " см: " + bigArea);
        System.out.println("Две пиццы " + smallDiameter + " см: " + twoSmallArea);
        // Задача 5. Площадь одной большой и двух маленьких пицц, два знака после точки (см. урок)
    }
}
