package com.java.guide;

/**
 * @author zhangzhou
 * @date 2026/11/27 14:13
 **/
public class TargetObject {

    private String value;

    public TargetObject() {
        value = "javaGuide";
    }

    public void publicMethod(String s) {
        System.out.println("I love " + s);
    }

    private void privateMethod() {
        System.out.println("value is " + value);
    }
}
