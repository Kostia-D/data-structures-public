package com.denysov.datastructures.queue;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.StringJoiner;

public class ArrayQueue<T> implements Queue<T> {
    private static final int DEFAULT_INITIAL_CAPACITY = 10;

    private int size;
    private T[] array;

    public ArrayQueue() {
        this(DEFAULT_INITIAL_CAPACITY);
    }

    @SuppressWarnings("unchecked")
    public ArrayQueue(int initialCapacity) {
        if (initialCapacity < 0) {
            throw new IllegalArgumentException("Initial capacity cannot be negative: " + initialCapacity);
        }
        this.array = (T[]) new Object[initialCapacity];
    }

    @Override
    public void enqueue(T value) {
        ensureCapacity();
        array[size] = value;
        size++;
    }

    @Override
    public T dequeue() {
        checkNotEmpty();
        T result = array[0];
        System.arraycopy(array, 1, array, 0, size - 1);
        size--;
        array[size] = null;
        return result;
    }

    @Override
    public T peek() {
        checkNotEmpty();
        return array[0];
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
        for (T current : this) {
            if (Objects.equals(value, current)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            array[i] = null;
        }
        size = 0;
    }

    @Override
    public String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "[", "]");
        for (T value : this) {
            stringJoiner.add(String.valueOf(value));
        }
        return stringJoiner.toString();
    }

    @Override
    public Iterator<T> iterator() {
        return new ArrayQueueIterator();
    }

    private class ArrayQueueIterator implements Iterator<T> {
        private int index = 0;

        @Override
        public boolean hasNext() {
            return index < size;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements in the ArrayQueue");
            }
            T value = array[index];
            index++;
            return value;
        }
    }

    @SuppressWarnings("unchecked")
    private void ensureCapacity() {
        if (array.length == size) {
            T[] newArray = (T[]) new Object[(int) (array.length * 1.5) + 1];
            System.arraycopy(array, 0, newArray, 0, array.length);
            array = newArray;
        }
    }

    private void checkNotEmpty() {
        if (isEmpty()) {
            throw new IllegalStateException("Queue is empty!");
        }
    }
}
