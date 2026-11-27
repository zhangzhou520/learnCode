package com.java.guide;

/**
 * @author zhangzhou
 * @date 2026/11/26 09:52
 **/
public class PassByValueTest {

    public static void main(String[] args) {
//        int num1 = 10;
//        int num2 = 20;
//        swap(num1, num2);
//        System.out.println("num1 = " + num1);
//        System.out.println("num2 = " + num2);

//        int[] arr = { 1, 2, 3, 4, 5 };
//        System.out.println(arr[0]);
//        change(arr);
//        System.out.println(arr[0]);

        Person1 xiaoZhang = new Person1("小张");
        Person1 xiaoLi = new Person1("小李");
        swap(xiaoZhang, xiaoLi);
        System.out.println("xiaoZhang:" + xiaoZhang.getName());
        System.out.println("xiaoLi:" + xiaoLi.getName());
    }

    public static void swap(Person1 person1, Person1 person2) {
        Person1 temp = person1;
        person1 = person2;
        person2 = temp;
        System.out.println("person1:" + person1.getName());
        System.out.println("person2:" + person2.getName());
    }

    public static void change(int[] array) {
        // 将数组的第一个元素变为0
        array[0] = 0;
    }

    public static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
}

class Person1 {

    private String name;

    public Person1(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
