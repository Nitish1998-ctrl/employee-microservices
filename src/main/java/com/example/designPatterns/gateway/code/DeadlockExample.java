package com.example.designPatterns.gateway.code;

public class DeadlockExample {

    private static final Object lock1 = new Object();
    private static final Object lock2 = new Object();

    public static void main(String[] args) {

        Thread t1 = new Thread(() -> {

            synchronized(lock1) {

                System.out.println(
                        "Thread-1 acquired lock1"
                );

                try {
                    Thread.sleep(100);
                } catch(Exception e){}

                System.out.println(
                        "Thread-1 waiting for lock2"
                );

                synchronized(lock2){

                    System.out.println(
                            "Thread-1 acquired lock2"
                    );
                }
            }
        });

        Thread t2 = new Thread(() -> {

            synchronized(lock2){       // To prevent the thread lock
                                         //Acquire locks in same order
                                         // synchronized(lock1){
                                          // synchronized(lock2){
                System.out.println(
                        "Thread-2 acquired lock2"
                );

                try{
                    Thread.sleep(100);
                } catch(Exception e){}

                System.out.println(
                        "Thread-2 waiting for lock1"
                );

                synchronized(lock1){

                    System.out.println(
                            "Thread-2 acquired lock1"
                    );
                }
            }
        });

        t1.start();
        t2.start();
    }
}
