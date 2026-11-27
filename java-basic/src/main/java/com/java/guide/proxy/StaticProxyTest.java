package com.java.guide.proxy;

/**
 * @author zhangzhou
 * @date 2026/11/27 14:34
 **/
public class StaticProxyTest {

    public static void main(String[] args) {
        SmsService smsService = new SmsServiceImpl();
        SmsProxy smsProxy = new SmsProxy(smsService);
        smsProxy.send("java");
    }
}
