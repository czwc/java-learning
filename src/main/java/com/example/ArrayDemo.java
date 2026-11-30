package com.example;

/**
 * 第 6 课：数组
 *
 * 数组 = 一排连在一起的盒子，每个盒子有编号，装的必须是同一种东西。
 * 编号从 0 开始（不是 1）—— 这是新手最容易踩的坑。
 */
public class ArrayDemo {

    public static void main(String[] args) {
        // int[] 表示"装整数的一排盒子"
        // 花括号里依次放进 3 个成绩
        int[] scores = {85, 90, 78};

        // 用编号取盒子里的东西：scores[0] 是第 1 个，scores[1] 是第 2 个
        System.out.println(scores[0]);  // 85
        System.out.println(scores[1]);  // 90
        System.out.println(scores[2]);  // 78

        // scores.length 是盒子总数（这里是 3）
        // 配合 for 循环，把这排盒子挨个取出来
        int sum = 0;
        for (int i = 0; i < scores.length; i++) {
            sum = sum + scores[i];
        }
        System.out.println("总分 = " + sum);           // 253
        System.out.println("平均分 = " + sum / scores.length);  // 84（整数除法）
    }
}
