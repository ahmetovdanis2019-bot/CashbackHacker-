package ru.netology.service.junit4;

import org.junit.Test; // Аннотация @Test для JUnit4
import static org.junit.Assert.*; // Статические утверждения JUnit4 (assertEquals, assertTrue и т.д.)

import ru.netology.service.CashbackHackService; // Импорт тестируемого класса

public class CashbackHackServiceTestJUnit4 {

    // Тест 1: Сумма = 0 (остаток до 1000 = 1000)
    @Test
    public void testRemainWhenAmountIsZero() {
        CashbackHackService service = new CashbackHackService();
        int amount = 0;
        int expected = 1000;
        int actual = service.remain(amount);
        assertEquals("При 0 должна быть 1000", expected, actual);
    }

    // Тест 2: Сумма меньше 1000 (например, 900)
    @Test
    public void testRemainWhenAmountIsBelowBoundary() {
        CashbackHackService service = new CashbackHackService();
        int amount = 900;
        int expected = 100;
        int actual = service.remain(amount);
        assertEquals("При 900 должно быть 100", expected, actual);
    }

    // Тест 3: Сумма ровно 1000 - ЭТОТ ТЕСТ ДОЛЖЕН УПАСТЬ (НАЙДЕН ДЕФЕКТ)!
    @Test
    public void testRemainWhenAmountIsExactlyBoundary_ShouldFailDueToDefect() {
        CashbackHackService service = new CashbackHackService();
        int amount = 1000;
        // Согласно условию (подсказке), если пользователь купил ровно на 1000,
        // "приложение не должно ему говорить, что нужно купить ещё на 1000".
        // Метод `remain(1000)` возвращает `1000 - 1000 % 1000 = 1000 - 0 = 1000`.
        // То есть, он говорит, что "нужно докупить еще на 1000".
        // Это ПРЯМОЕ противоречие подсказке.
        // Поэтому, ожидаем 0 (ничего не нужно докупать), но метод вернет 1000.
        // Тест УПАДЕТ.
        int expected = 0; // Ожидаемый результат, если бы ошибка была исправлена
        int actual = service.remain(amount);
        assertEquals("ОШИБКА: При ровно 1000 рублей не должно быть сообщения 'докупить еще на 1000'. Ожидалось 0, получено: " + actual, expected, actual);
    }


    // Тест 4: Сумма больше 1000 (например, 1001)
    @Test
    public void testRemainWhenAmountIsSlightlyAboveBoundary() {
        CashbackHackService service = new CashbackHackService();
        int amount = 1001;
        int expected = 999; // 1000 - (1001 % 1000) = 1000 - 1 = 999
        int actual = service.remain(amount);
        assertEquals("При 1001 должно быть 999", expected, actual);
    }

    // Тест 5: Сумма ровно 2000
    @Test
    public void testRemainWhenAmountIsDoubleBoundary() {
        CashbackHackService service = new CashbackHackService();
        int amount = 2000;
        int expected = 0; // 1000 - (2000 % 1000) = 1000 - 0 = 1000. Это тоже ошибка!
        // Если amount = 2000, то `remain` вернет 1000. Это тоже противоречит подсказке!
        // В идеале, если сумма кратна 1000, должно быть 0.
        // Если сервис вернет 1000 (из-за `return boundary - amount % boundary;`), то это ошибка.
        // В этом случае тест должен упасть, если мы ожидаем 0.
        int actual = service.remain(amount);
        assertEquals("ОШИБКА: При 2000 рублей не должно быть сообщения 'докупить еще на 1000'. Ожидалось 0, получено: " + actual, expected, actual);
    }

    // Тест 6: Сумма 2500
    @Test
    public void testRemainWhenAmountIsAboveBoundaryMultiple() {
        CashbackHackService service = new CashbackHackService();
        int amount = 2500;
        int expected = 500; // 1000 - (2500 % 1000) = 1000 - 500 = 500
        int actual = service.remain(amount);
        assertEquals("При 2500 должно быть 500", expected, actual);
    }
}

