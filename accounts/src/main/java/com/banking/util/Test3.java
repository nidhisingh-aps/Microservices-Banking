package com.banking.util;

import java.util.HashMap;
import java.util.Map;

public class Test3 {
    public static void main(String[] args) {
        int[] arr = {4,5,6,3,3,5,4,4,6,7,7,7};

        Map<Integer, Integer> map = new HashMap<>();

        for (int value : arr) {

            map.put(value, map.getOrDefault(value, 0) + 1);
//        if (map.containsKey(value)) {
//            map.put(value, map.get(value) + 1);
//        } else {
//            map.put(value, 1);
//        }
        }
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
