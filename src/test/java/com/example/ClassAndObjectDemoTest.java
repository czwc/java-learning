package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/** 第8课：类和对象 单元测试 */
class ClassAndObjectDemoTest {

    /** 造出来的两个对象，各自持有独立的数据 */
    @Test
    void eachObjectHasItsOwnData() {
        Student xiaoming = new Student("小明", 18);
        Student xiaohong = new Student("小红", 17);

        assertEquals("小明", xiaoming.name);
        assertEquals(18, xiaoming.age);
        assertEquals("小红", xiaohong.name);
        assertEquals(17, xiaohong.age);
    }

    /** 一张图纸（类）能造出多个不同的对象 */
    @Test
    void oneClassCanCreateManyObjects() {
        Student a = new Student("A", 10);
        Student b = new Student("B", 20);

        assertEquals("A", a.name);
        assertEquals("B", b.name);
    }
}
