package day02;

public class Task7 {

    public static void main(String[] args) {
        int totalSeconds = 7385;
        int hours = totalSeconds / 3600;
        int remainingSeconds = totalSeconds % 3600;
        int minutes = remainingSeconds / 60;
        int seconds = remainingSeconds % 60;

        System.out.println(hours + " ч " + minutes + " мин " + seconds + " с");
        // Задача 7 ★. Переведи секунды в часы, минуты и секунды: "2 ч 3 мин 5 с" (см. урок)
    }
}
