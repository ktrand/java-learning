package day03;

public class Task6 {

    public static void main(String[] args) {
        int seats = 4;
        int morningPeople = 23;
        int eveningPeople = 24;

        int morningCars = (morningPeople + seats - 1) / seats;
        int morningLast = (morningPeople - 1) % seats + 1;

        int eveningCars = (eveningPeople + seats - 1) / seats;
        int eveningLast = (eveningPeople - 1) % seats + 1;

        System.out.println("Утром машин: " + morningCars + ", в последней: " + morningLast);
        System.out.println("Вечером машин: " + eveningCars + ", в последней: " + eveningLast);
        // Задача 6 ★. Такси утром и вечером: сколько машин и сколько человек в последней, без if (см. урок)
    }
}
