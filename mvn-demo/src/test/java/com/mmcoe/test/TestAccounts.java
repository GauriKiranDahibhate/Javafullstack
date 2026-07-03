package com.mmcoe.test;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.mmcoe.pojo.Accounts;

public class TestAccounts {

    private Accounts ac;

    @BeforeEach
    public void init() {
        ac = new Accounts(5000);
    }

    // 1. Valid deposit
    @Test
    public void testDeposit() {
        assertEquals(6000, ac.deposit(1000));
    }

    // 2. Negative deposit
    @Test
    public void testNegativeDeposit() {
        assertThrows(
            IllegalArgumentException.class,
            () -> ac.deposit(-1000)
        );
    }

    // 3. Zero deposit
    @Test
    public void testZeroDeposit() {
        assertThrows(
            IllegalArgumentException.class,
            () -> ac.deposit(0)
        );
    }

    // 4. Valid withdraw
    @Test
    public void testWithdraw() {
        assertEquals(3000, ac.withdraw(2000));
    }

    // 5. Negative withdraw
    @Test
    public void testNegativeWithdraw() {
        assertThrows(
            IllegalArgumentException.class,
            () -> ac.withdraw(-500)
        );
    }

    // 6. Zero withdraw
    @Test
    public void testZeroWithdraw() {
        assertThrows(
            IllegalArgumentException.class,
            () -> ac.withdraw(0)
        );
    }

    // 7. Insufficient balance
    @Test
    public void testInvalidWithdraw() {
        assertThrows(
            ArithmeticException.class,
            () -> ac.withdraw(10000)
        );
    }
}