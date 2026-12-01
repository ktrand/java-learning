package day04;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static support.Console.lines;
import static support.Console.output;

class Day04Test {

    private static final String[] NO_ARGS = {};

    @Test
    @DisplayName("Задача 1: знакомство")
    void task1() {
        assertEquals(lines(
                "Как тебя зовут?",
                "Привет, Анна!"
        ), output(() -> Task1.main(NO_ARGS), lines("Анна")),
                "Задача 1, ввод: Анна");
        assertEquals(lines(
                "Как тебя зовут?",
                "Привет, Пётр Иванов!"
        ), output(() -> Task1.main(NO_ARGS), lines("Пётр Иванов")),
                "Задача 1, ввод: Пётр Иванов");
    }

    @Test
    @DisplayName("Задача 2: через 10 лет")
    void task2() {
        assertEquals(lines(
                "Как тебя зовут?",
                "Сколько тебе лет?",
                "Анна, через 10 лет тебе будет 35."
        ), output(() -> Task2.main(NO_ARGS), lines("Анна", "25")),
                "Задача 2, ввод: Анна, 25");
        assertEquals(lines(
                "Как тебя зовут?",
                "Сколько тебе лет?",
                "Иван, через 10 лет тебе будет 50."
        ), output(() -> Task2.main(NO_ARGS), lines("Иван", "40")),
                "Задача 2, ввод: Иван, 40");
    }

    @Test
    @DisplayName("Задача 3: калькулятор")
    void task3() {
        assertEquals(lines(
                "Первое число:",
                "Второе число:",
                "17 + 5 = 22",
                "17 - 5 = 12",
                "17 * 5 = 85",
                "17 / 5 = 3",
                "17 % 5 = 2"
        ), output(() -> Task3.main(NO_ARGS), lines("17", "5")),
                "Задача 3, ввод: 17, 5");
        assertEquals(lines(
                "Первое число:",
                "Второе число:",
                "20 + 4 = 24",
                "20 - 4 = 16",
                "20 * 4 = 80",
                "20 / 4 = 5",
                "20 % 4 = 0"
        ), output(() -> Task3.main(NO_ARGS), lines("20", "4")),
                "Задача 3, ввод: 20, 4");
    }

    @Test
    @DisplayName("Задача 4: чаевые")
    void task4() {
        assertEquals(lines(
                "Сумма счёта:",
                "Процент чаевых:",
                "Чаевые: 125.05",
                "Итого: 1375.55"
        ), output(() -> Task4.main(NO_ARGS), lines("1250.50", "10")),
                "Задача 4, ввод: 1250.50, 10");
        assertEquals(lines(
                "Сумма счёта:",
                "Процент чаевых:",
                "Чаевые: 280.85",
                "Итого: 2621.25"
        ), output(() -> Task4.main(NO_ARGS), lines("2340.40", "12")),
                "Задача 4, ввод: 2340.40, 12");
    }

    @Test
    @DisplayName("Задача 5: заказ")
    void task5() {
        assertEquals(lines(
                "Сколько штук?",
                "Что заказываем?",
                "Заказ: Круассан x3"
        ), output(() -> Task5.main(NO_ARGS), lines("3", "Круассан")),
                "Задача 5, ввод: 3, Круассан");
        assertEquals(lines(
                "Сколько штук?",
                "Что заказываем?",
                "Заказ: Эклер с кремом x12"
        ), output(() -> Task5.main(NO_ARGS), lines("12", "Эклер с кремом")),
                "Задача 5, ввод: 12, Эклер с кремом");
    }

    @Test
    @DisplayName("Задача 6 ★: поездка")
    void task6() {
        assertEquals(lines(
                "Расстояние, км:",
                "Скорость, км/ч:",
                "Время выезда (часы и минуты через пробел):",
                "В пути: 2 ч 30 мин",
                "Прибытие: 12 ч 20 мин"
        ), output(() -> Task6.main(NO_ARGS), lines("150", "60", "9 50")),
                "Задача 6, ввод: 150, 60, 9 50");
        assertEquals(lines(
                "Расстояние, км:",
                "Скорость, км/ч:",
                "Время выезда (часы и минуты через пробел):",
                "В пути: 3 ч 45 мин",
                "Прибытие: 2 ч 25 мин"
        ), output(() -> Task6.main(NO_ARGS), lines("300", "80", "22 40")),
                "Задача 6, ввод: 300, 80, 22 40");
    }

    @Test
    @DisplayName("Задача 7 ★: сдача")
    void task7() {
        assertEquals(lines(
                "Цена:",
                "Дали:",
                "Сдача: 3630",
                "1000 руб.: 3",
                "500 руб.: 1",
                "100 руб.: 1",
                "10 руб.: 3",
                "1 руб.: 0"
        ), output(() -> Task7.main(NO_ARGS), lines("1370", "5000")),
                "Задача 7, ввод: 1370, 5000");
        assertEquals(lines(
                "Цена:",
                "Дали:",
                "Сдача: 223",
                "1000 руб.: 0",
                "500 руб.: 0",
                "100 руб.: 2",
                "10 руб.: 2",
                "1 руб.: 3"
        ), output(() -> Task7.main(NO_ARGS), lines("777", "1000")),
                "Задача 7, ввод: 777, 1000");
    }
}
