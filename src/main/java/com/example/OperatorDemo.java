package com.example;

/**
 * 第 3 课：让变量做计算（运算符）
 *
 * 变量装了东西，就可以拿出来算。
 * 符号和小学数学一样，只有一个坑：整数除以整数，小数会被丢掉。
 */
public class OperatorDemo {

    public static void main(String[] args) {
        int a = 220;
        int b = 3;

        System.out.println(a + b);  // 13  加
        System.out.println(a - b);  // 7   减
        System.out.println(a * b);  // 30  乘（用 * 不用 ×）
        System.out.println(a / b);  // 3   除（注意：不是 3.33！）
        System.out.println(a % b);  // 1   取余：10 除以 3 剩下 1

        // 想保留小数，就得让其中一个是小数盒
        double c = 10.0;
        System.out.println(c / b);  // 3.3333333333333335
    }
}
