package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

@SpringBootApplication
@EnableAspectJAutoProxy
public class FixedThreadPoolExample {
    public static void main(String[] args) {
        SpringApplication.run(FixedThreadPoolExample.class, args);
    }

    @Component
    public class RequestProcessor implements CommandLineRunner {
        @Override
        @LogExecutionTime
        public void run(String... args) throws Exception {
            processRequests();
        }

        public void processRequests() throws InterruptedException {
            ExecutorService executor = Executors.newFixedThreadPool(5);

            for (int i = 0; i < 100; i++) {
                executor.execute(new RequestHandler("request-" + i));
            }
            executor.shutdown();

            while (!executor.isTerminated()) {
                // Wait for all tasks to complete
            }
        }
    }
}