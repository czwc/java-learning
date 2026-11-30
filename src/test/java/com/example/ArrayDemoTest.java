package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ArrayDemoTest {

    @Test
    void indexStartsAtZero() {
        int[] scores = {85, 90, 78};
        // 方括号里的数字叫"下标"，从 0 开始数
        assertEquals(85, scores[0], "scores[0] 是第一个元素");
        assertEquals(90, scores[1], "scores[1] 是第二个元素");
        assertEquals(78, scores[2], "scores[2] 是第三个元素");
    }

    @Test
    void lengthIsElementCount() {
        int[] scores = {85, 90, 78};
        assertEquals(3, scores.length, "数组有 3 个元素");
    }

    @Test
    void loopCanSumElements() {
        int[] scores = {85, 90, 78};
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum = sum + scores[i];
        }
        assertEquals(253, sum, "三个成绩的总和");
    }
}
