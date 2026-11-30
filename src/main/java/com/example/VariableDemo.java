package com.example;

/**
 * 第 1 课：变量
 *
 * 变量就是一个"贴了标签的盒子"，用来装数据。
 * 程序要记东西，就得找个盒子把它装起来，之后靠标签找到它。
 */
public class VariableDemo {

    public static void main(String[] args) {
        // 这一行拆成三部分看：
        // 1. int   → 盒子的规格，规定这个盒子只能装"整数"
        // 2. age   → 盒子上的标签（名字），以后靠这个名字找到它
        // 3. = 25  → 把 25 放进这个盒子
        int age = 25;

        // 写出盒子的名字，就能把里面的东西拿出来用
        // println = 打印一行，括号里写谁，屏幕就显示谁
        System.out.println(age);   // 屏幕显示：25

        // 变量之所以叫"变量"，因为里面的东西能换
        // 注意这里没有写 int —— 盒子已经存在了，只是换里面的东西
        age = 26;
        System.out.println(age);   // 屏幕显示：26

        // String 是另一种规格的盒子，专门装"文字"
        // 文字必须用英文双引号 " " 包起来
        String name = "小明";
        System.out.println(name);  // 屏幕显示：小明
    }
}
