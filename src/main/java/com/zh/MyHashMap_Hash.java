package com.zh;

/**
 * @author zhy
 * @version 2.0
 * &#064;description:  手动实现基础的 hashmap {没有扩容版本: 假设数据量到了100万，那么平均下来100的数组的节点下面还有10000个链表。遍历起来还是很慢}
 *
 */
public class MyHashMap_Hash<K, V> {

    /**
     * hashmap基础的四个方法：put, get, remove, size
     */

    private Node<K, V>[] table = new Node[100];

    private int size = 0;

    public V put(K key, V value) {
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
        return key.hashCode() % table.length;
    }

    public int size() {
        return this.size;
    }

    //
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
