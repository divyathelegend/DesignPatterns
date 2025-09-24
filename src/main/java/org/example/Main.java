package org.example;

import BuilderPattern.Student;
import DecoratorPattern.*;
import Prototype.Author;
import Prototype.Book;
import StrategyPatter.PaymentMethods.CreditCard;
import StrategyPatter.PaymentMethods.PayPal;
import StrategyPatter.PaymentMethods.PaymentService;
import lombok.Value;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

import static java.util.concurrent.Executors.newCachedThreadPool;
import static java.util.concurrent.Executors.newFixedThreadPool;

public class Main {
    public static final int MAX_NUM = 999;
    public static void main(String[] args) throws InterruptedException, ExecutionException {
        Executor executor = command -> new Thread(command).start();
        executor.execute(()-> System.out.println("Hello from a thread!"));

        ExecutorService pool = newCachedThreadPool();

        for(int i=0; i<5; i++){
            int taskId = i;
            pool.submit(()-> {
                System.out.println("Task executed " + taskId + " by  thread name " + Thread.currentThread().getName()  );
            });
        }
        pool.shutdown();

        CompletableFuture<String> future = CompletableFuture.supplyAsync(() -> {
            try {
                Thread.sleep(5000); // Simulate a long-running task
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            return "Hello from CompletableFuture!";
        });

        CompletableFuture result = future.thenApply(str-> str + " - processed");
        System.out.println(result.get());
        System.out.println("Hell");
    }

}