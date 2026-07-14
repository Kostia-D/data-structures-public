package com.denysov.datastructures.queue;

import java.util.Objects;
import java.util.StringJoiner;

public class LinkedQueue<T> implements Queue<T> {
//    есть переделанный вариант с вложенным классом в package com.denysov.inner.queue;

    private Node<T> head;
    private Node<T> tail;
    private int size;

    @Override
    public void enqueue(T value) {
        Node<T> newNode = new Node<>(value);
        if (isEmpty()) {
            head = tail = newNode;
        } else {
            tail = tail.next = newNode;
//            Node<T> current = head;
//            while (current.next != null) {
//                current = current.next;
//            }
//            current.next = newNode;
        }
        size++;
    }

    @Override
    public T dequeue() {
        if (size == 0) {
            throw new IllegalStateException("Queue is empty!");
        }
        T result = head.value;
        head = head.next;
        size--;
        if (size == 0) {
            head = tail = null;
        }
        return result;
    }

    @Override
    public T peek() {
        if (size == 0) {
            throw new IllegalStateException("Queue is empty!");
        }
        T result = head.value;
        return result;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(T value) {
        Node<T> current = head;
        while (current != null) {
            if (Objects.equals(value, current.value)) {
                return true;
            }
            current = current.next;
        }
        return false;
    }

    @Override
    public void clear() {
        head = tail = null;
        size = 0;
    }

    @Override
    public String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "[", "]");
        Node<T> current = head;
        while (current != null) {
            stringJoiner.add(current.value.toString());
            current = current.next;
        }
        return stringJoiner.toString();
    }
}
