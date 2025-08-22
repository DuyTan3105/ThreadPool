package org.example;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @version 1.0
 * @description: CachedThreadPoolExample
 * @author: dung.nguyendinh
 * @date: 4/16/25 10:31 AM
 */
public class CachedThreadPoolExample {
    public static void main(String[] args) throws InterruptedException {
        // Calculate the time taken to execute the code
        long startTime = System.currentTimeMillis();

        ExecutorService executor = Executors.newCachedThreadPool();

        // Có 100 request tới cùng lúc

        for (int i = 0; i < 100; i++) {
            executor.execute(new RequestHandler("request-" + i));
            Thread.sleep(200);
        }
        executor.shutdown(); // Không cho threadpool nhận thêm nhiệm vụ nào nữa


        while (!executor.isTerminated()) {
            // Chờ xử lý hết các request còn chờ trong Queue ...
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Time taken to execute: " + (endTime - startTime) + " milliseconds");
    }
}
