package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class IfDemoTest {

    @Test
    void scoreAbove60IsTrue() {
        int score = 75;
        // 把比较的结果装进真假盒：75 >= 60 成立，所以是 true
        boolean passed = score >= 60;
        assertTrue(passed, "75 分应该及格");
    }

    @Test
    void scoreBelow60IsFalse() {
        int score = 40;
        // 40 >= 60 不成立，所以是 false
        boolean passed = score >= 60;
        assertFalse(passed, "40 分应该不及格");
    }
}
