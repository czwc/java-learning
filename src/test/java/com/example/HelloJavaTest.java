package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HelloJavaTest {

    @Test
    void addShouldReturnSum() {
        assertEquals(3, HelloJava.add(1, 2));
        assertEquals(-1, HelloJava.add(1, -2));
    }
}
