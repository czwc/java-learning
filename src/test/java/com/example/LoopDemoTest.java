package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LoopDemoTest {

    @Test
    void sumFromOneToFiveEqualsFifteen() {
        int sum = 0;
        for (int i = 1; i <= 5; i++) {
            sum = sum + i;
        }
        assertEquals(15, sum, "1 到 5 累加应该是 15");
    }

    @Test
    void loopRunsTimesExpected() {
        int count = 0;
        for (int i = 1; i <= 5; i++) {
            count++;
        }
        assertEquals(5, count, "循环应该正好跑 5 次");
    }
}
