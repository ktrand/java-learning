package day03;

public class Task4 {

    public static void main(String[] args) {
        int morning = -7;
        int afternoon = 4;

        int warmest = Math.max(morning, afternoon);
        int coldest = Math.min(morning, afternoon);
        int diff = Math.abs(morning - afternoon);

        System.out.println("Теплее всего: " + warmest);
        System.out.println("Холоднее всего: " + coldest);
        System.out.println("Разница: " + diff);
        // Задача 4. Температура: Math.max, Math.min и Math.abs (см. урок)
    }
}
