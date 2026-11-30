package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OperatorDemoTest {

    @Test
    void basicArithmetic() {
        assertEquals(13, 10 + 3, "加法");
        assertEquals(7, 10 - 3, "减法");
        assertEquals(30, 10 * 3, "乘法");
    }

    @Test
    void integerDivisionDropsDecimal() {
        assertEquals(3, 10 / 3, "整数除以整数，小数被丢掉");
        assertEquals(1, 10 % 3, "取余得到剩下的部分");
    }

    @Test
    void decimalDivisionKeepsFraction() {
        assertEquals(3.3333333333333335, 10.0 / 3, 0.0001, "有小数参与，结果保留小数");
    }
}
