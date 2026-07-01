package com.me;


public class MyThread extends Thread {

    public void run() {
        try {
            System.out.println("Thread starting...");
            Thread.sleep(2000); // pause this thread for 2 seconds
            System.out.println("Thread done!");
        } catch (InterruptedException e) {
            System.out.println("Interrupted: " + e);
        }
    }
    static void main() {
        MyThread t1 = new MyThread();
        t1.start(); // starts a NEW thread, runs run() concurrently
        System.out.println("Main thread continues immediately");
    }
}
