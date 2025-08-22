package org.example;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * @version 1.0
 * @description: SingleThreadPoolExample
 * @author: dung.nguyendinh
 * @date: 4/16/25 10:32 AM
 */
@SpringBootApplication
@EnableAspectJAutoProxy
public class SingleThreadPoolExample {
    public static void main(String[] args) {
        SpringApplication.run(SingleThreadPoolExample.class, args);
    }

    @Component
    public class RequestRunner implements CommandLineRunner {
        @Override
        @LogExecutionTime
        public void run(String... args) throws Exception {
            ExecutorService executor = Executors.newSingleThreadExecutor();

            // Có 100 request tới cùng lúc
            for (int i = 0; i < 100; i++) {
                executor.execute(new RequestHandler("request-" + i));
            }
            executor.shutdown(); // Không cho threadpool nhận thêm nhiệm vụ nào nữa

            while (!executor.isTerminated()) {
                // Chờ xử lý hết các request còn chờ trong Queue ...
            }
        }
    }
}