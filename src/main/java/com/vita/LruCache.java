package com.vita;

import java.util.HashMap;

public class LruCache<K, V>{

    private HashMap<K, Node<K, V>> cache;
    private Node<K, V> head;
    private Node<K, V> tail;
    private final int memSize;
    private int size;

    //constructor
    public LruCache(int memSize){
        this.cache = new HashMap<>();
        this.memSize = memSize;
        this.size = 0;
        this.head = new Node<>(null, null);
        this.tail = new Node<>(null, null);
        head.setNext(tail); // connecting them
        tail.setPrev(head); // connecting them
    }

    // Insert Item
    public HashMap<K, V> cacheInsert(K key, V data){

        // check if key exist
        if(cache.containsKey(key)){
           Node<K,V> existing = cache.get(key);
           removeNode(existing);
           existing.setValue(data);
           mostRecent(existing);
        }else{
            Node<K,V> newNode = new Node<>(key, data);
            cache.put(key, newNode);
            mostRecent(newNode);
            size++;

            if(size > memSize) {
                evictLastElement();
                size--;
            }
        }

        return (HashMap<K, V>) cache;
    }

    // add frontOfMap
    public Node<K, V> mostRecent(Node<K,V> node){
            node.setNext(head.getNext());
            node.setPrev(head);
            head.getNext().setPrev(node);
            head.setNext(node);

        return node;
    }

    public Node<K, V> removeNode(Node<K,V> node){
        node.getNext().setPrev(node.getPrev());
        node.getPrev().setNext(node.getNext());

        return node;
    }

    public void evictLastElement(){

        Node<K, V> lastNode = tail.getPrev();
        K key = lastNode.getKey();

        // remove it from the cache
        removeNode(lastNode);
        cache.remove(key);
    }

    // performing get operation on cache
    public V get(K key){
        if(!cache.containsKey(key)){
            return (V) "-1";
        }
        Node<K, V> node = cache.get(key);
        removeNode(node);
        mostRecent(node);
        return node.getValue();

    }
}