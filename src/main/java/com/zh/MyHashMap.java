package com.zh;

import java.util.*;
import java.util.function.BiConsumer;

/**
 * @author zhy
 * @version 2.0
 * &#064;description:  手动实现基础的 hashmap {扩容版本：数组长度，随着数据量变大，自动进行扩容}
 */
public class MyHashMap<K, V> {

    /**
     * hashmap基础的四个方法：put, get, remove, size
     */

    private Node<K, V>[] table = new Node[16];

    private int size = 0;

    public V put(K key, V value) {
        // 新增之前：检查是否需要扩容
        resizeToLength();

        // 新增之前获取key的hash值，然后将hash值对应的数组位置的node取出来
        int index = indexOf(key);

        Node<K, V> head = table[index];

        // 如果该hash值的数组位置没有node则将这个位置新增一个node
        if (head == null) {
            table[index] = new Node<>(key, value);
            size++; // 新增成功数组长度加1
            return null;
        }
        // 如果对应hash值的位置存在值。遍历 table
        while (true) {
            // 如果数组位置的值与key的hash值一样。则替换旧值
            if (head.key.equals(key)) {
                V oldValue = head.value;
                // 覆盖value
                head.value = value;
                return oldValue;
            }
            if (head.next == null) {
                head.next = new Node<>(key, value);
                size++; // 新增成功数组长度加1
                return null;
            }
            // 将链表指针指向下一个node
            head = head.next;
        }
    }

    public V get(K key) {
        int index = indexOf(key);
        // 获取hash值对应的数组位置的node
        Node<K, V> head = table[index];
        while (head != null) {
            // 如果node的key 等于 目标key 则直接返回
            if (head.key.equals(key)) {
                return head.value;
            }
            // 否则 将node的下一个node进行比较
            head = head.next;
        }
        return null;
    }

    public V remove(K key) {
        int index = indexOf(key);
        Node<K, V> head = table[index];
        if (head == null) {
            return null;
        }
        // 如果找到存在的key，则将对应hash值位置的值指向head的下一个node.
        if (head.key.equals(key)) {
            table[index] = head.next;
            size--; // 数组长度减1
            return head.value;
        }
        Node<K, V> prev = head;
        Node<K, V> current = head.next;
        // 这一步对node链表中的key进行删除，找到了对应的key需要将其头部节点指向头部节点的后一个节点。
        while (current != null) {
            if (current.key.equals(key)) {
                prev.next = current.next;
                size--; // 数组长度减1
                return current.value;
            }
            prev = prev.next;
            current = current.next;
        }
        return null;
    }

    // 计算Key的哈希值
    public int indexOf(K key) {
        return key.hashCode() & (this.table.length - 1);
    }

    public int size() {
        return this.size;
    }

    /**
     * 扩容
     * 问题1： 什么时候进行扩容？
     *      当size大于等于数组长度的四分之三的时候进行扩容。
     *      size >= table.length * 0.75
     *
     * 问题2： 扩容的时候扩多大？
     *      将table长度扩容至 原来的两倍
     *      newLength = table.length * 2
     *
     * 问题3： 当前扩容过程中会有什么问题？
     *      试想：当两个线程进行扩容.
     *      当线程进来将新的table的头节点指向了自己。则造成死循环。
     *
     * 问题4： 扩容能解决node链表过长的问题嘛？
     *      单独的扩容并不能解决链表过长的问题。
     *      假设：100万个数据里面，有五十万个key的hash值为1，则会在table数组的第一个node后面连上49.9999万个node。
     *      那么循环就需要遍历49.9999万次。所以单独的扩容不能解决链表过长问题。
     *   解决：引入红黑树。让链表的长度均衡一点。提高搜素效率。
     *
     * 问题5：头插法与尾插法区别？
     *      头插法：将当前的节点指向下一个节点。会导致链表顺序在扩容后反转。（不需要将新table每次遍历）
     *      尾插法：将当前节点指向node的最后一个节点。（每次都需要遍历到最后）
     *
     *  JDK 1.8 将头插法改为了尾插法。因为有人用 hashmap 不规范！。
     */
    public void resizeToLength() {
        if (size < this.table.length * 0.75) {
            return;
        }
        // 扩容新数组
        Node<K, V>[] newTable = new Node[this.table.length * 2];

        for (Node<K, V> head : this.table) {
            if (head == null) {
                continue;
            }
            Node<K, V> current = head;
            // while (current != null) {
            //     // 获取当前节点key的hash值
            //     int newIndex = current.key.hashCode() & (newTable.length - 1);
            //     // 头插法。如果新table的key的hash数组位置为空。则将当前节点放在新table的key对应hash的数组位置。
            //     if (newTable[newIndex] == null) {
            //         newTable[newIndex] = current;
            //         Node<K, V> next = current.next;
            //         current.next = null;
            //         current = next;
            //     } else {
            //         // 否则 将它放在新table的key的hash数组位置的下一个节点指向的位置。新table的新索引存放当前节点。
            //         Node<K, V> next = current.next;
            //         current.next = newTable[newIndex];
            //         newTable[newIndex] = current;
            //         current = next;
            //     }
            // }
            while (current != null) {
                Node<K,V> next = current.next;  // 关键：先保存下一个节点

                // 头插法：新节点插入到新链表头部
                int newIndex = current.key.hashCode() & (newTable.length - 1);
                current.next = newTable[newIndex];  // 指向当前头部
                newTable[newIndex] = current;       // 更新头部为当前节点

                current = next;  // 继续处理下一个
            }
        }
        // 更新table
        this.table = newTable;
        // 查看扩容日志
        System.out.println("扩容=>长度：" + this.table.length);
    }


    // 遍历hashmap--获取所有的key
    public Set<K> keys() {
        Set<K> set = new HashSet<>();
        for (Node<K, V> head : this.table) {
            if (head == null) {
                continue;
            }
            // 遍历整个链表
            Node<K, V> current = head;
            while (current != null) {
                set.add(current.key);
                current = current.next;
            }
        }
        return set;
    }

    // 遍历hashmap--获取所有的value
    public Collection<V>  values() {
        List<V> list = new ArrayList<>();
        for (Node<K, V> head : this.table) {
            if (head == null) {
                continue;
            }
            // 遍历整个链表
            Node<K, V> current = head;
            while (current != null) {
                list.add(current.value);
                current = current.next;
            }
        }
        return list;
    }

    // 遍历所有键值对
    public void forEach(BiConsumer<K, V> consumer) {
        for (Node<K, V> head : this.table) {
            Node<K, V> current = head;
            while (current != null) {
                consumer.accept(current.key, current.value);
                current = current.next;
            }
        }
    }

    // 查看key是否存在
    public boolean containsKey(K key) {
        return get(key) != null;
    }

    // 链表节点
    class Node<K, V> {
        K key;
        V value;
        Node<K, V> next;

        public Node(K key, V value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }

}
