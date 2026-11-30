package com.example;

/**
 * 第 7 课：方法
 *
 * 方法 = 一段起了名字的代码，可以反复喊它来用。
 * 参数 = 交给它的原料；返回值 = 它干完活交回来的结果。
 */
public class MethodDemo {

    public static void main(String[] args) {
        // 喊方法 = 调用方法，喊的时候把原料交进去
        int bigger = max(3, 7);              // 调用 max，交给它 3 和 7
        System.out.println("较大的是 " + bigger);  // 7

        int total = sumTo(5);                // 调用 sumTo，算 1+2+3+4+5
        System.out.println("累加到 5 = " + total); // 15

        sayHello("小明");                    // 调用 sayHello，只干活不返回东西
        sayHello("小红");
    }

    /**
     * 求两个数里较大的那个。
     *
     * public static → 先照抄，后面讲面向对象时解释
     * int → 这个活干完，交回来一个整数
     * max → 方法的名字
     * (int a, int b) → 参数：要交进来的两个原料，都是整数
     */
    public static int max(int a, int b) {
        if (a > b) {
            return a;   // return = 交回结果，方法到这里结束
        } else {
            return b;
        }
    }

    /** 算 1+2+...+n，用第 5 课的循环 */
    public static int sumTo(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum = sum + i;
        }
        return sum;
    }

    /** void = 不交回任何结果，只打印一句话 */
    public static void sayHello(String name) {
        System.out.println("你好，" + name + "！");
    }
}
