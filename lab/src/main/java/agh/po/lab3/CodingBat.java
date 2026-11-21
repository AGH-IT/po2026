package agh.po.lab3;

import java.util.HashMap;
import java.util.Map;

public class CodingBat {
    public static void main(String[] args) {
        CodingBat cb = new CodingBat();
        System.out.println(cb.close10(9, 9));
        System.out.println(cb.makes10(2, 8));
        System.out.println(cb.only14(new int[]{1, 1, 7}));
        System.out.println(cb.seeColor("redblue"));

        Map<String, String> testMap = new HashMap<>();
        testMap.put("a", "candy");
        testMap.put("b", "dirt");
        System.out.println(cb.mapBully(testMap));

        Map<String, String> sampleMap = new HashMap<>();
        sampleMap.put("a", "aaa");
        sampleMap.put("b", "aaa");
        sampleMap.put("c", "apple");
        System.out.println(cb.mapAB2(sampleMap));

        System.out.println(cb.wordCount(new String[]{"kot", "pies", "kot", "ptak", "pies"}));
    }

    public int close10(int a, int b) {
        int aa = Math.abs(10 - a);
        int bb = Math.abs(10 - b);
        if (aa < bb) {
            return a;
        }
        if (aa > bb) {
            return b;
        } else {
            return 0;
        }
    }

    public boolean makes10(int a, int b) {
        return (a == 10 || b == 10 || a + b == 10);
    }

    public boolean only14(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 1 && nums[i] != 4) {
                return false;
            }
        }
        return true;
    }

    public String seeColor(String str) {
        if (str.startsWith("red")) {
            return "red";
        }
        if (str.startsWith("blue")) {
            return "blue";
        }
        return "";
    }

    public Map<String, String> mapBully(Map<String, String> map) {
        if (map.containsKey("a")) {
            map.put("b", map.get("a"));
            map.put("a", "");
        }
        return map;
    }

    public Map<String, String> mapShare(Map<String, String> map) {
        map.remove("c");
        if (map.containsKey("a")) {
            map.put("b", map.get("a"));
        }
        return map;
    }

    public Map<String, String> mapAB(Map<String, String> map) {
        if (map.containsKey("a") && map.containsKey("b")) {
            map.put("ab", map.get("a") + map.get("b"));
        }
        return map;
    }

    public Map<String, String> mapAB2(Map<String, String> map) {
        Map<String, String> wynik = new HashMap<>();
        for (String key : map.keySet()) {
            wynik.put(key, map.get(key));
        }

        if (wynik.containsKey("a") && wynik.containsKey("b")) {
            String valA = wynik.get("a");
            String valB = wynik.get("b");
            if (valA.equals(valB)) {
                wynik.remove("a");
                wynik.remove("b");
            }
        }
        return wynik;
    }

    public Map<String, Integer> wordCount(String[] strings) {
        Map<String, Integer> wynik = new HashMap<>();

        for (int i = 0; i < strings.length; i++) {
            String slowo = strings[i];
            if (wynik.containsKey(slowo)) {
                int obecnaLiczba = wynik.get(slowo);
                wynik.put(slowo, obecnaLiczba + 1);
            } else {
                wynik.put(slowo, 1);
            }
        }

        return wynik;
    }
}