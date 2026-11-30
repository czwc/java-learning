package com.example;

/**
 * 第 4 课：条件判断（if / else）
 *
 * 程序做决定的方式：
 * 条件成立 → 走 if 里的路
 * 条件不成立 → 走 else 里的路
 * 两条路只会走一条。
 */
public class IfDemo {

    public static void main(String[] args) {
        int score = 75;

        // score >= 60 读作 "score 大于等于 60"
        // 这整个条件算出来是一个真假盒 boolean：成立就是 true，不成立就是 false
        if (score >= 60) {
            // 条件成立时，走这里
            System.out.println("及格");
        } else {
            // 条件不成立时，走这里（else = 否则）
            System.out.println("不及格");
        }

        // 换个分数再试一次，体会"两条路只会走一条"
        int score2 = 40;
        if (score2 >= 60) {
            System.out.println("及格");
        } else {
            System.out.println("不及格");
        }
    }
}
