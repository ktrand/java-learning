package day02;

public class Task6 {

    public static void main(String[] args) {
        int max = Integer.MAX_VALUE;
        System.out.println("Максимум int: " + max);
        System.out.println("int + 1: " + (max + 1));

        long bigger = max;
        System.out.println("long + 1: " + (bigger + 1));
        // Задача 6 ★. Переполнение int и то же самое через long (см. урок)
    }
}
