package com.example;

/**
 * 第 5 课：循环（for）
 *
 * 循环 = 让程序重复做一件事，不用把同一句话写很多遍。
 * for 括号里三段：从几开始 / 到什么条件停 / 每次怎么变。
 */
public class LoopDemo {

    public static void main(String[] args) {
        // for (起点; 继续的条件; 每轮结束后做什么) { 重复做的事 }
        // 这句的意思是：i 从 1 开始，只要 i <= 5 就继续，每轮 i 加 1
        for (int i = 1; i <= 5; i++) {
            System.out.println("第 " + i + " 次");
        }

        // 循环最经典的用法：累加 1+2+3+4+5
        // 盒子 sum 从 0 开始，每轮把当前的 i 加进去
        int sum = 0;
        for (int i = 1; i <= 5; i++) {
            sum = sum + i;
        }
        System.out.println("1+2+3+4+5 = " + sum);  // 15
    }
}
