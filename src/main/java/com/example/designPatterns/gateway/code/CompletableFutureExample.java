package com.example.designPatterns.gateway.code;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureExample {

    static String getProduct(){

        sleep();

        return "Laptop";
    }

    static String getInventory(){

        sleep();

        return "Available";
    }

    static String getReviews(){

        sleep();

        return "4.8 Rating";
    }

    static String getPrice(){

        sleep();

        return "50000";
    }

    static void sleep(){

        try{

            Thread.sleep(2000);

        }catch(Exception e){}
    }

    public static void main(String[] args){

        CompletableFuture<String> product =
                CompletableFuture.supplyAsync(
                        ()->getProduct()
                );

        CompletableFuture<String> inventory=
                CompletableFuture.supplyAsync(
                        ()->getInventory()
                );

        CompletableFuture<String> reviews=
                CompletableFuture.supplyAsync(
                        ()->getReviews()
                );

        CompletableFuture<String> price=
                CompletableFuture.supplyAsync(
                        ()->getPrice()
                );

        CompletableFuture.allOf(
                product,
                inventory,
                reviews,
                price
        ).join();

        System.out.println(
                product.join()
        );

        System.out.println(
                inventory.join()
        );

        System.out.println(
                reviews.join()
        );

        System.out.println(
                price.join()
        );


        CompletableFuture<Integer> result=

                CompletableFuture
                        .supplyAsync(()->"Java")

                        .thenApply(String::length)

                        .exceptionally(e->-1);

        System.out.println(
                result.join()
        );
    }

    }
