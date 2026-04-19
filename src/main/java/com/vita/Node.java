package com.vita;

public class Node<K, V>{

    private K key;
    private V value;
    private Node<K, V> prev;
    private Node<K, V> next;

    // constructor
    public Node(K key, V value){
        this.key = key;
        this.value = value;
        this.prev = null;
        this.next = null;
    }

    // getter and setters

    // get value
    public V getValue(){
        return value;
    }

    // set value
    public void setValue(V value){
        this.value = value;
    }

    public void setPrev(Node<K, V> prevPointer){
        prev = prevPointer;
    }

    public Node<K, V> getPrev(){
        return prev;
    }

    public K getKey(){
        return key;
    }

    public void setKey(K keyValue){
        key = keyValue;
    }

    public void setNext(Node<K, V> nextPointer){
        next = nextPointer;
    }

    public Node<K, V> getNext(){
        return next;
    }
}