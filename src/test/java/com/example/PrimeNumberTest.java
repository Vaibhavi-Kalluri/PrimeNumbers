package com.example;

import static org.junit.Assert.*;
import org.junit.Test;

public class PrimeNumberTest {

    @Test
    public void testPrimeNumber() {
        assertTrue(PrimeNumber.isPrime(7));
    }

    @Test
    public void testNonPrimeNumber() {
        assertFalse(PrimeNumber.isPrime(10));
    }
}