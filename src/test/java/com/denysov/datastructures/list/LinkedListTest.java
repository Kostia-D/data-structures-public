package com.denysov.datastructures.list;

// add value to the end of the list
//void add(Object value);

// [A, B, C, null, null] size = 3
// add (D, [0,1,2,3]) => add(F, 4)
// we can add value by index between [0, size]
// otherwise throw new IndexOutOfBoundsException
//void add(Object value, int index);

// we can remove value by index between [0, size - 1]
// otherwise throw new IndexOutOfBoundsException

// [A, B, C] remove = 0
// [B (index = 0) , C (index = 1)]
//Object remove(int index);

// [A, B, C, null, null] size = 3
// we can get value by index between [0, size - 1]
// otherwise throw new IndexOutOfBoundsException
//Object get(int index);

// we can set value by index between [0, size - 1]
// otherwise throw new IndexOutOfBoundsException
//Object set(Object value, int index);

//void clear();

//int size();

//boolean isEmpty();

//boolean contains(Object value);

// [A, B, A, C] indexOf(A) -> 0
// -1 if not exist
//int indexOf(Object value);

// [A, B, A, C] lastIndexOf(A) -> 2
//int lastIndexOf(Object value);

// [A, B, C]
//String toString();

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LinkedListTest extends AbstractListTest {

    @Override
    protected List getList() {
        return new LinkedList();
    }

//    @Test
//    public void testAddAndGetValueReturnSize() {
//        LinkedList newLinkedList = new LinkedList();
//        newLinkedList.add("C");
//        newLinkedList.add("E", 1);
//        newLinkedList.add("A", 0);
//        newLinkedList.add("D", 2);
//        newLinkedList.add("B", 1);
//
//        assertEquals(5, newLinkedList.size());
//        assertEquals("A", newLinkedList.get(0));
//        assertEquals("B", newLinkedList.get(1));
//        assertEquals("E", newLinkedList.get(4));
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> newLinkedList.add("F", -1));
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> newLinkedList.get(5));
//    }
//
//    @Test
//    public void testRemoveAndClear() {
//        LinkedList newLinkedList = new LinkedList();
//        newLinkedList.add("A");
//        newLinkedList.add("B");
//        assertEquals("B", newLinkedList.get(1));
//        assertEquals(2, newLinkedList.size());
//
//        assertEquals("B", newLinkedList.remove(1));
//
//        assertEquals(1, newLinkedList.size());
//        assertEquals("A", newLinkedList.get(0));
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> newLinkedList.get(1));
//        assertFalse(newLinkedList.isEmpty());
//
//        assertEquals("A", newLinkedList.remove(0));
//
//        assertEquals(0, newLinkedList.size());
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> newLinkedList.get(0));
//        assertTrue(newLinkedList.isEmpty());
//
//        newLinkedList.add("C");
//        assertEquals(1, newLinkedList.size());
//        newLinkedList.clear();
//
//        assertEquals(0, newLinkedList.size());
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> newLinkedList.get(0));
//        assertTrue(newLinkedList.isEmpty());
//    }
//
//    @Test
//    public void testSetAndContainsValue() {
//        LinkedList newLinkedList = new LinkedList();
//        newLinkedList.add("A");
//        newLinkedList.add("C");
//
//        assertEquals("C", newLinkedList.set("B", 1));
//
//        assertEquals("B", newLinkedList.get(1));
//        assertTrue(newLinkedList.contains("B"));
//        assertFalse(newLinkedList.contains("C"));
//        assertFalse(newLinkedList.contains(null));
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> newLinkedList.set("D", -1));
//        Assertions.assertThrows(IndexOutOfBoundsException.class, () -> newLinkedList.set("D", 2));
//    }
//
//    @Test
//    public void testIndexOfAndLastIndexOf() {
//        LinkedList newLinkedList = new LinkedList();
//        newLinkedList.add("A");
//        newLinkedList.add("B");
//        newLinkedList.add("A");
//        newLinkedList.add("C");
//
//        assertEquals(0, newLinkedList.indexOf("A"));
//        assertEquals(2, newLinkedList.lastIndexOf("A"));
//        assertEquals(-1, newLinkedList.indexOf(null));
//    }
//
//    @Test
//    public void testToString() {
//        LinkedList newLinkedList = new LinkedList();
//
//        assertEquals("[]", newLinkedList.toString());
//
//        newLinkedList.add("A");
//        newLinkedList.add("B");
//        newLinkedList.add("C");
//
//        assertEquals("[A, B, C]", newLinkedList.toString());
//    }
}
