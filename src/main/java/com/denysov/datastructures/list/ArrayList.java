package com.denysov.datastructures.list;

import java.util.StringJoiner;

public class ArrayList implements List {
    private Object[] array;
    private int size;

    public final int size2 = 10; // використовувалось для теста рефлексії в Test.java
    public int getSize2() { // використовувалось для теста рефлексії в Test.java
        return size2;
    }

    public ArrayList () {array = new Object[10]; }

    public ArrayList (int initialCapacity) { array = new Object[initialCapacity]; }

    @Override
    public void add(Object value) {
//        ensureCapacity();
//        array[size] = value;
//        size++;
        add(value, size); // вставлення в кінець - це один із варіантів вставлення за індексом
    }

    @Override
    public void add(Object value, int index) {
        if(index < 0 || index > size) throw new IndexOutOfBoundsException("The index (" + index + ") exceeds the array size (" + size + ")");
        grow();
        for (int i = size; i > index; i--) {
            array[i] = array[i - 1];
        }
        array[index] = value;
        size++;
    }

    @Override
    public Object remove(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException("The index (" + index + ") exceeds the array size (" + size + ")");
        Object removeValue = array[index];
//        for (int i = index; i < size - 1; i++) {
//            array[i] = array[i + 1];
//        }
        System.arraycopy(array, index + 1, array, index, size - index - 1);
        array[size - 1] = null;
        size--;
        return removeValue;
    }

    @Override
    public Object get(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException("The index (" + index + ") exceeds the array size (" + size + ")");
        return array[index];
    }

    @Override
    public Object set(Object value, int index) {
        if(index < 0 || index >= size) throw new IndexOutOfBoundsException("The index (" + index + ") exceeds the array size (" + size + ")");
        Object oldValue = array[index];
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
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public boolean contains(Object value) {
        return indexOf(value) != -1;
    }

    @Override
    public int indexOf(Object value) {
        if (value == null) return -1;
        for (int i = 0; i < size; i++) {
            Object valueInArray = array[i];
            if (value.equals(valueInArray)) return i;
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object value) {
        if (value == null) return -1;
        for (int i = size - 1; i >= 0 ; i--) {
            Object valueInArray = array[i];
            if (value.equals(valueInArray)) return i;
        }
        return -1;
    }

    private void grow() {
        if(size == array.length) {
            int newArrayLength = (int) (array.length * 1.5);
            Object[] newArray = new Object[newArrayLength];
            for (int i = 0; i < array.length; i++) {
                newArray[i] = array[i];
            }
            array = newArray;
        }
    }

    @Override
    public String toString() {
        StringJoiner stringJoiner = new StringJoiner(", ", "[", "]");
        for (int i = 0; i < size; i++) {
            stringJoiner.add(String.valueOf(array[i]));
        }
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
}
