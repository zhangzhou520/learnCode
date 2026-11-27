package com.java.guide.proxy;

/**
 * @author zhangzhou
 * @date 2026/11/27 14:59
 **/
public class AliSmsService {

    public String send(String message) {
        System.out.println("send message:" + message);
        return message;
    }
}
