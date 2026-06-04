package com.example.maincode;

import java.util.*;

public class SortMapByKey {

    public static void main(String[] args) {

        Map<Integer, String> stringMap = new HashMap<>();
        stringMap.put(3,"Java");
        stringMap.put(1,"Python");
        stringMap.put(2,"System design");

//        TreeMap<Integer, String> stringTreeMap = new TreeMap<>(stringMap);
//        System.out.println("Sorted By Key:");
//
//        for(Map.Entry<Integer, String> entry : stringTreeMap.entrySet()){
//            System.out.println(entry.getKey() + " -> " + entry.getValue());
//        }


        // Sorting by Value code

        List<Map.Entry<Integer, String>> entryList = new ArrayList<>(stringMap.entrySet());
        entryList.sort(Map.Entry.comparingByValue());  // List + Comparator Approach

        System.out.println("Sorted By Value:");

               for(Map.Entry<Integer, String> entry : entryList) {
                   System.out.println(entry.getKey() + " -> " + entry.getValue());
               }

        stringMap.entrySet().stream().sorted(Map.Entry.comparingByValue()).  // Java 8+ Approach
                forEach(integerStringEntry ->
                        System.out.println(integerStringEntry.getKey() + " -> " + integerStringEntry.getValue()));
    }
}
