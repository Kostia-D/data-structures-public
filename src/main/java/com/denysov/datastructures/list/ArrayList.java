package com.denysov.datastructures.list;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.StringJoiner;

public class ArrayList<T> implements List<T> {
    private static final int DEFAULT_INITIAL_CAPACITY = 10;

    private T[] array;
    private int size;

    public final int size2 = 10; // використовувалось для теста рефлексії в Test.java

    public int getSize2() { // використовувалось для теста рефлексії в Test.java
        return size2;
    }

    public ArrayList() {
        this(DEFAULT_INITIAL_CAPACITY);
    }

    @SuppressWarnings("unchecked") // с этой аннотацией нужно быть очень аккуратно,
    // в исключительных случаях можно ставить над строками,
    // стараться не ставить над методами, тем более над классами
    // по-хорошему нужно еще добавлять коммент о ее назначении
    public ArrayList(int initialCapacity) {
        this.array = (T[]) new Object[initialCapacity];
    }

    @Override
    public void add(T value) {
//        ensureCapacity();
//        array[size] = value;
//        size++;
        add(value, size); // вставлення в кінець - це один із варіантів вставлення за індексом
    }

    @Override
    public void add(T value, int index) {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException("The index (" + index + ") is out of bounds of the size (" + size + ")");
        grow();
//        for (int i = size; i > index; i--) {
//            array[i] = array[i - 1];
//        }
        System.arraycopy(array, index, array, index + 1, size - index);
        array[index] = value;
        size++;
    }

    @Override
    public T remove(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("The index (" + index + ") is out of bounds of the size (" + size + ")");
        T removeValue = array[index];
//        for (int i = index; i < size - 1; i++) {
//            array[i] = array[i + 1];
//        }
        System.arraycopy(array, index + 1, array, index, size - index - 1);
        array[size - 1] = null;
        size--;
        return removeValue;
    }

    @Override
    public T get(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("The index (" + index + ") is out of bounds of the size (" + size + ")");
        return array[index];
    }

    @Override
    public T set(T value, int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("The index (" + index + ") is out of bounds of the size (" + size + ")");
        T oldValue = array[index];
        array[index] = value;
        return oldValue;
    }

    @Override
    public void clear() {
        for (int i = 0; i < size; i++) {
            array[i] = null;
        }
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
        for (int i = 0; i < size; i++) {
            if (Objects.equals(value, array[i])) return i;
        }
        return -1;
    }

    @Override
    public int lastIndexOf(T value) {
        for (int i = size - 1; i >= 0; i--) {
            if (Objects.equals(value, array[i])) return i;
        }
        return -1;
    }

    @Override
    public String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "[", "]");

        Iterator<T> iterator = iterator();
        while (iterator.hasNext()) {
            stringJoiner.add(String.valueOf(iterator.next()));
        }

//        for (int i = 0; i < size; i++) {
//            stringJoiner.add(String.valueOf(array[i]));
//        }
        return stringJoiner.toString();
    }


//        StringBuilder string = new StringBuilder();
//        string.append("[");
//        for (int i = 0; i < size; i++) {
//            string.append(array[i]);
//            if (i < size - 1) string.append(", ");
//        }
//        string.append("]");
//        return string.toString();
//    }

    private void grow() {
        if (size == array.length) {
            int newArrayLength = (int) (array.length * 1.5) + 1;
            @SuppressWarnings("unchecked") // с этой аннотацией нужно быть очень аккуратно,
            // в исключительных случаях можно ставить над строками,
            // стараться не ставить над методами, тем более над классами
            // по-хорошему нужно еще добавлять коммент о ее назначении
            T[] newArray = (T[]) new Object[newArrayLength];
            System.arraycopy(array, 0, newArray, 0, array.length);
//            for (int i = 0; i < array.length; i++) {
//                newArray[i] = array[i];
//            }
            array = newArray;
        }
    }

    @Override
    public Iterator<T> iterator() {
        return new MyIterator();
    }

    private class MyIterator implements Iterator<T> {
        private int index;

        @Override
        public boolean hasNext() {
            return index < size;
        }

        @Override
        public T next() {
            if (!hasNext()) {
                throw new NoSuchElementException("No more elements in the ArrayList");
            }
            index++;
            return array[index - 1];
        }
    }
}
