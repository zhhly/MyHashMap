package com.zh;

import java.util.ArrayList;
import java.util.List;

/**
 * @author zhy
 * @version 1.0
 * &#064;description:  手动实现基础的 hashmap
 */
public class MyHashMap_ListMap<K, V> {

    /** hashmap基础的四个方法：put, get, remove, size */

    List<Node<K, V>> table = new ArrayList<Node<K, V>>();

    public V put(K key, V value){
        for(Node<K, V> node : table){
            if (node.key.equals(key)) {
                // 如果已经存在了 Key， 则将原来的Key的value返回。并且将新值覆盖旧值。
                V oldValue = node.value;
                node.value = value;
                return oldValue;
            }
        }
        // 不存在则将新值添加到数组里面
        table.add(new Node<>(key, value));
        return null;
    }

    public V get(K key){
        for(Node<K, V> node : table){
            if (node.key.equals(key)) {
                return node.value;
            }
        }
        return null;
    }

    public V remove(K key){
        for (int i = 0; i < table.size(); i++) {
            Node<K, V> kvNode = table.get(i);
            if (kvNode.key.equals(key)) {
                Node<K, V> remove = table.remove(i);
                return remove.value;
            }
        }
        return null;
    }

    public int size(){
        if (this.table.isEmpty()) return 0;
        return this.table.size();
    }

    //
    class Node<K, V>{
        K  key;
        V value;
        Node(K key,V value){
            this.key = key;
            this.value = value;
        }
    }

}
