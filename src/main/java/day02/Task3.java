package day02;

public class Task3 {

    public static void main(String[] args) {
        int coffeePrice = 150;
        int croissantPrice = 120;
        int coffeeCount = 2;
        int croissantCount = 3;

        System.out.println("Кофе: " + coffeeCount + " x " + coffeePrice + " = " + (coffeeCount * coffeePrice));
        System.out.println("Круассан: " + croissantCount + " x " + croissantPrice + " = " + (croissantCount * croissantPrice));
        System.out.println("Итого: " + (coffeeCount * coffeePrice + croissantCount * croissantPrice));

        coffeePrice = 170;
        System.out.println("Кофе подорожал до " + coffeePrice);
        System.out.println("Новое итого: " + (coffeeCount * coffeePrice + croissantCount * croissantPrice));
        // Задача 3. Касса: цены и количество в переменных, потом кофе дорожает до 170 (см. урок)
    }
}
