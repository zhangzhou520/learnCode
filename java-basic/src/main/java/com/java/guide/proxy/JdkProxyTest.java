package com.java.guide.proxy;

/**
 * @author zhangzhou
 * @date 2026/11/27 14:47
 **/
public class JdkProxyTest {

    public static void main(String[] args) {
        SmsService smsService = (SmsService) JdkProxyFactory.getProxy(new SmsServiceImpl());
        smsService.send("java");
    }
}
