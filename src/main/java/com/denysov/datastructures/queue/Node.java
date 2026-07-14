package com.denysov.datastructures.queue;

public class Node<T> {
    T value;
    Node<T> next;
    Node<T> tail;

    public Node(T value) {
        this.value = value;
    }
}
