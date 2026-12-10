package com.java.guide;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/**
 * @author zhangzhou
 * @date 2026/12/03 13:50
 **/
public class FailFastTest {

    public static void main(String[] args) throws InterruptedException {
        // 使用线程不安全的 ArrayList，它是一种 fail-fast 集合
        List<Integer> list = new ArrayList<>();
        CountDownLatch latch = new CountDownLatch(2);

        for (int i = 0; i < 5; i++) {
            list.add(i);
        }
        System.out.println("Initial list: " + list);

        Thread t1 = new Thread(() -> {
            try {
                for (Integer i : list) {
                    System.out.println("Iterator Thread (t1) sees: " + i);
                    Thread.sleep(100);
                }
            } catch (ConcurrentModificationException e) {
                System.err.println("!!! Iterator Thread (t1) caught ConcurrentModificationException as expected.");
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                latch.countDown();
            }
        });

        Thread t2 = new Thread(() -> {
            try {
                Thread.sleep(50);
                System.out.println("-> Modifier Thread (t2) is removing element 1...");
                list.remove(Integer.valueOf(1));
                System.out.println("-> Modifier Thread (t2) finished removal.");
            } catch (InterruptedException e) {
                e.printStackTrace();
            } finally {
                latch.countDown();
            }
        });

        t1.start();
        t2.start();
        latch.await();

        System.out.println("Final list state: " + list);
    }
}
