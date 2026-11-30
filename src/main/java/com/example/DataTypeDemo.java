package com.example;

/**
 * 第 2 课：数据类型
 *
 * 盒子有不同规格，不同规格装不同的东西。
 * 规格不对，东西放不进去（程序会报错）。
 */
public class DataTypeDemo {

    public static void main(String[] args) {
        // int 盒：装整数，不带小数点
        int age = 25;
        System.out.println(age);        // 25

        // double 盒：装小数
        double price = 9.9;
        System.out.println(price);      // 9.9

        // String 盒：装一串文字，必须放在英文双引号里
        String name = "小明";
        System.out.println(name);       // 小明

        // boolean 盒：只有两种值 —— true（真）或 false（假）
        boolean isStudent = true;
        System.out.println(isStudent);  // true
    }
}
