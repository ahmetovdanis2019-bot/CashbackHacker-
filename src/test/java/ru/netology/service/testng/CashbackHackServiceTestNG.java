package ru.netology.service.testng;

import org.testng.Assert;
import org.testng.annotations.Test;

import ru.netology.service.CashbackHackService;

public class CashbackHackServiceTestNG {

    @Test
    public void testRemainWhenAmountIsZero() {
        CashbackHackService service = new CashbackHackService();
        int amount = 0;
        int expected = 1000;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Test failed for amount 0");
    }

    @Test
    public void testRemainWhenAmountIsBelowBoundary() {
        CashbackHackService service = new CashbackHackService();
        int amount = 900;
        int expected = 100;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Test failed for amount 900");
    }

    @Test
    public void testRemainWhenAmountIsExactBoundary() {
        CashbackHackService service = new CashbackHackService();
        int amount = 1000;
        int expected = 0;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Test failed for amount 1000");
    }

    @Test
    public void testRemainWhenAmountIsAboveBoundary() {
        CashbackHackService service = new CashbackHackService();
        int amount = 1950;
        int expected = 50;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Test failed for amount 1950");
    }


    @Test
    public void testRemainWhenAmountIsHalfBoundary() {
        CashbackHackService service = new CashbackHackService();
        int amount = 500;
        int expected = 500; // 1000 - 500 = 500
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Test failed for amount 500");
    }

    @Test
    public void testRemainWhenAmountIsDoubleBoundary() {
        CashbackHackService service = new CashbackHackService();
        int amount = 2000;

        int expected = 0;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "ОШИБКА: При 2000 должно быть 0, а не " + actual);
    }

    @Test
    public void testRemainWhenAmountIsTripleBoundaryPlusSome() {
        CashbackHackService service = new CashbackHackService();
        int amount = 2999;
        int expected = 1;
        int actual = service.remain(amount);
        Assert.assertEquals(actual, expected, "Test failed for amount 2999");
    }
}
