package com.zz.jike;

/**
 * @author zhangzhou
 * @date 2026/12/10 14:49
 **/
public class Test1 {

    private long count = 0;

    private synchronized void add10K() {
        int idx = 0;
        while (idx++ < 100000000) {
            count += 1;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        final Test1 test1 = new Test1();
        Thread t1 = new Thread(() -> {
            test1.add10K();
        });
        Thread t2 = new Thread(() -> {
            test1.add10K();
        });
        t1.start();
        t2.start();
        //等待两个线程结束
        t1.join();
        t2.join();
        System.out.println(test1.count);
    }
}
