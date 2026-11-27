package com.java.guide.proxy;

/**
 * @author zhangzhou
 * @date 2026/11/27 14:32
 **/
public class SmsServiceImpl implements SmsService {

    @Override
    public String send(String message) {
        System.out.println("send message:" + message);
        return message;
    }
}
