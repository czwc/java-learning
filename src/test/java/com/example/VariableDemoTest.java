package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class VariableDemoTest {

    @Test
    void variableCanHoldAndChangeValue() {
        int age = 25;
        assertEquals(25, age, "盒子刚装进去的值应该是 25");

        age = 26;
        assertEquals(26, age, "换成新值后，盒子里应该变成 26");
    }
}
