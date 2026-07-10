package com.denysov.datastructures.list;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.StringJoiner;

public class LinkedList<T> implements List<T> {

    private Node<T> head;
    private Node<T> tail;
    private int size;


    @Override
    public void add(T value) {
        add(value, size);
    }

    @Override
    public void add(T value, int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("The index (" + index + ") is out of bounds of the size (" + size + ")");
        }
        Node<T> newNode = new Node<>(value);
        if (size == 0) {
            head = tail = newNode;
        } else if (index == 0) {
            head.prev = newNode;
            newNode.next = head;
            head = newNode;
        } else if (index == size) {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        } else {
            Node<T> current = head;
            if (index < size / 2) {
                for (int i = 0; i < index; i++) {
                    current = current.next;
                }
            } else {
                current = tail;
                for (int i = size - 1; i > index; i--) {
                    current = current.prev;
                }
            }
            current.prev.next = newNode;
            newNode.prev = current.prev;
            current.prev = newNode;
            newNode.next = current;
        }
        size++;
    }

    @Override
    public T remove(int index) {
        if (index < 0 || index > size - 1) {
            throw new IndexOutOfBoundsException("The index (" + index + ") is out of bounds of the size (" + size + ")");
        }
        Node<T> removed;
        if (size == 1) {
            removed = head;
            clear();
            return removed.value;
        } else if (index == 0) {
            removed = head;
            head.next.prev = null;
            head = head.next;
            size--;
            return removed.value;
        } else if (index == size - 1) {
            removed = tail;
            tail.prev.next = null;
            tail = tail.prev;
            size--;
            return removed.value;
        } else {
            Node<T> current = head;
            if (index < size / 2) {
                for (int i = 0; i < index; i++) {
                    current = current.next;
                }
            } else {
                current = tail;
                for (int i = size - 1; i > index; i--) {
                    current = current.prev;
                }
            }
            removed = current;
            current.prev.next = current.next;
            current.next.prev = current.prev;
        }
        size--;
        return removed.value;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index > size - 1) {
            throw new IndexOutOfBoundsException("The index (" + index + ") is out of bounds of the size (" + size + ")");
        }

//        интересное решение через рекурсию

//        return index > size / 2 ? getFromTail(size - 1 - index, tail) : getFromHead(index, head);
//    }
//    private Object getFromTail(int index, Node node) {
//        if (node == null) return null;
//        if (index == 0) return node.value;
//        return getFromTail(index - 1, node.prev);
//    }
//    private Object getFromHead(int index, Node node) {
//        if (node == null) return null;
//        if (index == 0) return node.value;
//        return getFromHead(index - 1, node.next);
//    }

        Node<T> current = head;
        if (index < size / 2) {
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }
        return current.value;
    }

    @Override
    public T set(T value, int index) {
        if (index < 0 || index > size - 1) {
            throw new IndexOutOfBoundsException("The index (" + index + ") is out of bounds of the size (" + size + ")");
        }
        Node<T> current = head;
        if (index < size / 2) {
            for (int i = 0; i < index; i++) {
                current = current.next;
            }
        } else {
            current = tail;
            for (int i = size - 1; i > index; i--) {
                current = current.prev;
            }
        }
        T oldValue = current.value;
        current.value = value;
        return oldValue;
    }

    @Override
    public void clear() {
        head = tail = null;
        size = 0;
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
        return indexOf(value) != -1;
    }

    @Override
    public int indexOf(T value) {
        Node<T> current = head;
        for (int i = 0; i < size; i++) {
            if (Objects.equals(value, current.value)) {
                return i;
            }
            current = current.next;
        }
        return -1;
    }

    @Override
    public int lastIndexOf(T value) {
        Node<T> current = tail;
        for (int i = size - 1; i >= 0; i--) {
            if (Objects.equals(value, current.value)) {
                return i;
            }
            current = current.prev;
        }
        return -1;
    }

    @Override
    public String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "[", "]");
        for (T value : this) {
            stringJoiner.add(String.valueOf(value));
        }
//        Node<T> current = head;
//        for (int i = 0; i < size; i++) {
//            stringJoiner.add(String.valueOf(current.value));
//            current = current.next;
//        }

        return stringJoiner.toString();
    }

    @Override
    public Iterator<T> iterator() {
        return new MyIterator();
    }

    private class MyIterator implements Iterator<T> {
        Node<T> current = head;

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements in the LinkedList");
            }
            T value = current.value;
            current = current.next;
            return value;
        }
    }
}
