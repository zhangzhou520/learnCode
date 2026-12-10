package com.java.guide;

import sun.misc.Unsafe;

import java.lang.reflect.Field;

/**
 * @author zhangzhou
 * @date 2026/12/01 16:18
 **/
public class UnsafeTest {

    public static Unsafe getUnsafe() throws IllegalAccessException, NoSuchFieldException {
        Field unsafeField = Unsafe.class.getDeclaredField("theUnsafe");
        unsafeField.setAccessible(true);
        Unsafe unsafe = (Unsafe) unsafeField.get(null);
        return unsafe;
    }
}
