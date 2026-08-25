package com.denysov.datastructures.queue;

public class ArrayQueue<T> implements Queue<T> {
    private int size;
    private T[] array;

    public ArrayQueue() { array = (T[]) new Object[10]; }

    public ArrayQueue(int initialCapacity) {
        this.array = (T[]) new Object[initialCapacity]; }

    @Override
    public void enqueue(T value) {
        ensureCapacity();
        array[size] = value;
        size ++;
    }

    private void ensureCapacity() {
        if (array.length == size) {
            T[] newArray = (T[]) new Object[array.length * 2];
            for (int i = 0; i < array.length; i ++) {
                newArray[i] = array[i];
            }
            array = newArray;
        }
    }

    @Override
    public T dequeue() {
        if(isEmpty()) {
            throw new IllegalStateException("Queue is empty!");
        }
        T result = array[0];
        for (int i = 0; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        size--;
        return result;
    }

    @Override
    public T peek() {
        if(isEmpty()) {
            throw new IllegalStateException("Queue is empty!");
        }
        return array[0];
    }

    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public boolean contains(T value) {
        if (value == null) return false; // подправить
        for (int i = 0; i < size; i++) {
            T valueInQueue = array[i];
            if (value.equals(valueInQueue)) return true; // подправить
        }
        return false;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            array[i] = null;
        }
        size = 0; }

    @Override
    public String toString() {
        StringBuilder string = new StringBuilder();
        string.append("[");
        for (int i = 0; i < size; i++) {
            string.append(array[i]);
            if (i < size - 1) string.append(", ");
        }
        string.append("]");
        return string.toString();
    }
}
