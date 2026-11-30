package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class MethodDemoTest {

    @Test
    void maxReturnsBiggerNumber() {
        assertEquals(7, MethodDemo.max(3, 7), "3 和 7 里较大的是 7");
        assertEquals(10, MethodDemo.max(10, 2), "10 和 2 里较大的是 10");
        assertEquals(5, MethodDemo.max(5, 5), "相等时返回其中一个");
    }

    @Test
    void sumToAddsAllNumbers() {
        assertEquals(15, MethodDemo.sumTo(5), "1 到 5 累加是 15");
        assertEquals(1, MethodDemo.sumTo(1), "累加到 1 就是 1");
        assertEquals(0, MethodDemo.sumTo(0), "累加到 0 是 0");
    }
}
