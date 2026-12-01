package day04;

import java.util.Scanner;

public class Task6 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Расстояние, км:");
        int distance = scanner.nextInt();

        System.out.println("Скорость, км/ч:");
        int speed = scanner.nextInt();

        System.out.println("Время выезда (часы и минуты через пробел):");
        int startHour = scanner.nextInt();
        int startMinute = scanner.nextInt();

        int totalTravelMinutes = (int) Math.round((double) distance / speed * 60);
        int travelHours = totalTravelMinutes / 60;
        int travelMinutes = totalTravelMinutes % 60;

        int arrivalTotalMinutes = startHour * 60 + startMinute + totalTravelMinutes;
        int arrivalHours = (arrivalTotalMinutes / 60) % 24;
        int arrivalMinutes = arrivalTotalMinutes % 60;

        System.out.println("В пути: " + travelHours + " ч " + travelMinutes + " мин");
        System.out.println("Прибытие: " + arrivalHours + " ч " + arrivalMinutes + " мин");
    }
}
