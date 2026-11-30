package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

class DataTypeDemoTest {

    @Test
    void differentBoxesHoldDifferentValues() {
        int age = 25;
        double price = 9.9;
        String name = "小明";
        boolean isStudent = false;

        assertEquals(25, age, "int 盒装整数");
        assertEquals(9.9, price, 0.0001, "double 盒装小数");
        assertEquals("小明", name, "String 盒装文字");
        assertFalse(isStudent, "boolean 盒装真假");
    }
}
