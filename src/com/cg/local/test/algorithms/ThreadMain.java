package com.cg.local.test.algorithms;

import java.util.stream.IntStream;

class Task extends Thread {
    public void run() {
        doTask();
    }

    public void doTask() {
        for(int i = 0; i< 1500; i++)
            System.out.println("T");
    }
}

public class ThreadMain {

    public static void main(String args[]) {
        Task task = new Task();
        task.start();
        IntStream.rangeClosed(1,1500).forEach(System.out::println);
    }
}
