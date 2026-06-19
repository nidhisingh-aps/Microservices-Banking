package com.banking.util;

import java.util.HashMap;
import java.util.Map;

public class Test2 {
    public static void main(String[] args) {
        String str = "sdfoiwefdkls";

        char[] ch = str.toLowerCase().toCharArray();
        Map<Character, Integer> map = new HashMap<>();

        for (char c : ch) {
            map.put(c, map.getOrDefault(c, 0) + 1);
        }

        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
