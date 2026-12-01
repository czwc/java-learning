package com.example;

/**
 * 第8课：类和对象 —— 面向对象入门
 *
 * 核心比喻：
 *   类（Class）   = 设计图纸
 *   对象（Object）= 按图纸造出来的实物
 *
 * 图纸只有一张，但按它能造出很多个实物，每个实物的数据各不相同。
 */
public class ClassAndObjectDemo {

    public static void main(String[] args) {
        // new = 按图纸造一个实物出来
        // 用同一张 Student 图纸，造了两个不同的学生
        Student xiaoming = new Student("小明", 18);
        Student xiaohong = new Student("小红", 17);

        // 每个对象都有自己的数据（字段），互不干扰
        System.out.println(xiaoming.name + " " + xiaoming.age); // 小明 18
        System.out.println(xiaohong.name + " " + xiaohong.age); // 小红 17

        // 让对象做动作（调用方法）
        xiaoming.sayHello(); // 大家好，我是小明，今年18岁
        xiaohong.sayHello(); // 大家好，我是小红，今年17岁
    }
}

/**
 * Student 类：学生图纸
 * 这张图纸规定：每个学生都有姓名、年龄，都会自我介绍。
 */
class Student {

    // 字段（field）= 对象的特征/数据
    String name; // 姓名
    int age;     // 年龄

    // 构造方法：造对象时往字段里填初始值
    // 名字必须和类名一样，而且不写返回值类型
    Student(String name, int age) {
        // this.name 指"这个对象的字段"，等号右边的 name 是传进来的参数
        // 写成 name = name 就分不清了，所以前面要加 this.
        this.name = name;
        this.age = age;
    }

    // 方法 = 对象会做的事
    void sayHello() {
        System.out.println("大家好，我是" + name + "，今年" + age + "岁");
    }
}
