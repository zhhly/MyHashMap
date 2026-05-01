package com.zh;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

/**
 * @author zhy
 * @version 1.0
 */
public class Test {

    @org.junit.jupiter.api.Test
    void testListMap() {
        MyHashMap_ListMap<String, String> myHashMapListMap = new MyHashMap_ListMap();

        int count = 100000;

        for (int i = 0; i < count; i++) {
            myHashMapListMap.put(String.valueOf(i), String.valueOf(i));
        }

        assertEquals(count, myHashMapListMap.size());

        for (int i = 0; i < count; i++) {
            assertEquals(String.valueOf(i), myHashMapListMap.get(String.valueOf(i)));
        }

        myHashMapListMap.remove("3");

        assertNull(myHashMapListMap.get("3"));

        assertEquals(count-1, myHashMapListMap.size());
    }

    @org.junit.jupiter.api.Test
    void testHashMap() {
        MyHashMap_Hash<String, String> myHashMapHash = new MyHashMap_Hash();

        int count = 1000000;

        for (int i = 0; i < count; i++) {
            myHashMapHash.put(String.valueOf(i), String.valueOf(i));
        }

        assertEquals(count, myHashMapHash.size());

        for (int i = 0; i < count; i++) {
            assertEquals(String.valueOf(i), myHashMapHash.get(String.valueOf(i)));
        }

        myHashMapHash.remove("3");

        assertNull(myHashMapHash.get("3"));

        assertEquals(count-1, myHashMapHash.size());
    }


    @org.junit.jupiter.api.Test
    void testHashMap2() {
        MyHashMap<String, String> myHashMapHash = new MyHashMap();

        int count = 10000000;

        for (int i = 0; i < count; i++) {
            myHashMapHash.put(String.valueOf(i), String.valueOf(i));
        }

        assertEquals(count, myHashMapHash.size());

        for (int i = 0; i < count; i++) {
            assertEquals(String.valueOf(i), myHashMapHash.get(String.valueOf(i)));
        }

        myHashMapHash.remove("3");

        assertNull(myHashMapHash.get("3"));

        assertEquals(count-1, myHashMapHash.size());
    }

    @org.junit.jupiter.api.Test
    void testHashMap3() {
        MyHashMap<String, Integer> map = new MyHashMap();
        // 插入测试数据
        map.put("张三", 90);
        map.put("李四", 85);
        map.put("王五", 95);
        map.put("赵六", 88);
        System.out.println("实际 size: " + map.size());
        System.out.println(map.keys());
        System.out.println(map.values());

        map.forEach((map1, map2) -> {
            System.out.println(map1 + " " + map2);
        });

        System.out.println(map.containsKey("张三")); // ture
        System.out.println(map.containsKey("张三2")); // false

    }

}
