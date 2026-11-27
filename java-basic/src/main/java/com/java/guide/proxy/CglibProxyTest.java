package com.java.guide.proxy;

/**
 * @author zhangzhou
 * @date 2026/11/27 15:04
 **/
public class CglibProxyTest {

    public static void main(String[] args) {
        AliSmsService aliSmsService = (AliSmsService) CglibProxyFactory.getProxy(AliSmsService.class);
        aliSmsService.send("java");
    }
}
