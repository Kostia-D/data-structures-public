package com.denysov.datastructures.list;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public abstract class AbstractListTest {
    private List<String> list;

    @BeforeEach
    public void before() {
        list = getList();
        list.add("A");
        list.add("B");
        list.add("C");
    }

    protected abstract List<String> getList();

    @Test
    public void testAddWorksCorrectlyAndChangesSize() {
        assertEquals(3, list.size());
        list.add("D");
        assertEquals(4, list.size());
        list.add(null);
        assertEquals(5, list.size());
        assertNull(list.get(4));
        assertEquals("D", list.get(3));
    }

    @Test
    public void testGetWorksCorrectlyAndDoesNotChangeSize() {
        assertEquals(3, list.size());
        assertEquals("A", list.get(0));
        assertEquals(3, list.size());
        assertEquals("B", list.get(1));
        assertEquals(3, list.size());
        assertEquals("C", list.get(2));
        assertEquals(3, list.size());
    }

    @Test
    public void testGetOutOfBoundsThrowsException() {
        assertEquals(3, list.size());
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(3));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(7));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(15));
        assertEquals(3, list.size());
    }


    @Test
    public void testAddByIndexWorksCorrectlyAndChangesSize() {
        assertEquals(3, list.size());
        list.add("D", 0);
        assertEquals(4, list.size());
        list.add(null, 2);
        assertEquals(5, list.size());
        assertNull(list.get(2));
        assertEquals(5, list.size());
        list.add("E", 5);
        assertEquals(6, list.size());
        assertEquals("D", list.get(0));
        assertEquals("A", list.get(1));
        assertNull(list.get(2));
        assertEquals("C", list.get(4));
        assertEquals("E", list.get(5));
        assertEquals(6, list.size());
    }

    @Test
    public void testAddOutOfBoundsThrowsException() {
        assertEquals(3, list.size());
        assertThrows(IndexOutOfBoundsException.class, () -> list.add("D", -1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add("E", 4));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add(null, 7));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add("F", 15));
        assertEquals(3, list.size());
    }

    @Test
    public void testRemoveWorksCorrectlyAndChangesSize() {
        list.add("D");
        list.add(null);
        list.add("E");
        assertEquals(6, list.size());
        assertEquals("B", list.remove(1));
        assertEquals(5, list.size());
        assertEquals("A", list.remove(0));
        assertEquals(4, list.size());
        assertEquals("E", list.remove(3));
        assertEquals(3, list.size());
        assertNull(list.remove(2));
        assertEquals(2, list.size());
        assertEquals("D", list.remove(1));
        assertEquals(1, list.size());
        assertEquals("C", list.remove(0));
        assertEquals(0, list.size());
    }

    @Test
    public void testRemoveOutOfBoundsThrowsException() {
        assertEquals(3, list.size());
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(3));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(7));
        assertThrows(IndexOutOfBoundsException.class, () -> list.remove(15));
        assertEquals(3, list.size());
    }

    @Test
    public void testSetWorksCorrectlyAndReturnsOldValueWithoutChangingSize() {
        assertEquals(3, list.size());
        assertEquals("A", list.set("D", 0));
        assertEquals("B", list.set(null, 1));
        assertEquals("C", list.set("E", 2));
        assertEquals(3, list.size());
        assertEquals("E", list.get(2));
        assertNull(list.get(1));
        assertEquals("D", list.get(0));
    }

    @Test
    public void testSetOutOfBoundsThrowsException() {
        assertEquals(3, list.size());
        assertThrows(IndexOutOfBoundsException.class, () -> list.set("D", -1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.set("E", 3));
        assertThrows(IndexOutOfBoundsException.class, () -> list.set("F", 10));
        assertThrows(IndexOutOfBoundsException.class, () -> list.set(null, 15));
        assertEquals(3, list.size());
    }

    @Test
    public void testClearWorksCorrectly() {
        assertEquals(3, list.size());
        list.clear();
        assertEquals(0, list.size());
        list.add("D");
        assertEquals(1, list.size());
        list.add("E");
        assertEquals(2, list.size());
    }

    @Test
    public void testIsEmptyWorksCorrectly() {
        assertEquals(3, list.size());
        assertFalse(list.isEmpty());
        list.clear();
        assertEquals(0, list.size());
        assertTrue(list.isEmpty());
        assertEquals(0, list.size());
        list.add("D");
        assertEquals(1, list.size());
        assertFalse(list.isEmpty());
    }

    @Test
    public void testContainsWorksCorrectlyAndDoesNotChangeSize() {
        assertEquals(3, list.size());
        assertTrue(list.contains("A"));
        assertTrue(list.contains("B"));
        assertTrue(list.contains("C"));
        assertFalse(list.contains(null));
        assertEquals(3, list.size());
        list.add(null);
        assertEquals(4, list.size());
        assertTrue(list.contains(null));
        assertEquals(4, list.size());
    }

    @Test
    public void testIndexOfWorksCorrectly() {
        list.add("A");
        list.add("B");
        list.add(null);
        assertEquals(0, list.indexOf("A"));
        assertEquals(1, list.indexOf("B"));
        assertEquals(5, list.indexOf(null));
        assertEquals(-1, list.indexOf("E"));
        list.remove(5);
        assertEquals(-1, list.indexOf(null));

    }

    @Test
    public void testLastIndexOfWorksCorrectly() {
        list.add(null);
        list.add("C");
        list.add("B");
        assertEquals(5, list.lastIndexOf("B"));
        assertEquals(4, list.lastIndexOf("C"));
        assertEquals(3, list.lastIndexOf(null));
        assertEquals(-1, list.lastIndexOf("E"));
        list.remove(3);
        assertEquals(-1, list.lastIndexOf(null));
    }

    @Test
    public void testToStringReturnsCorrectString() {
        list.add(null);
        assertEquals("[A, B, C, null]", list.toString());

        list.clear();
        assertEquals("[]", list.toString());
    }

    @Test
    public void testIteratorWorksCorrectly() {
        list.add(null);
        Iterator<String> iterator = list.iterator();
        assertTrue(iterator.hasNext());
        assertEquals("A", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("B", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("C", iterator.next());
        assertTrue(iterator.hasNext());
        assertNull(iterator.next());
        assertFalse(iterator.hasNext());

        StringBuilder stringBuilder = new StringBuilder();
        for (String value : list) {
            stringBuilder.append(value);
        }
        assertEquals("ABCnull", stringBuilder.toString());
    }

    @Test
    public void testIteratorThrowsExceptionWhenExhausted() {
        Iterator<String> iterator = list.iterator();
        assertTrue(iterator.hasNext());
        assertEquals("A", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("B", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("C", iterator.next());
        assertFalse(iterator.hasNext());
        assertThrows(NoSuchElementException.class, iterator::next);
    }

    @Test
    public void testIteratorOnEmptyListThrowsException() {
        list.clear();
        Iterator<String> iterator = list.iterator();
        assertFalse(iterator.hasNext());
        assertThrows(NoSuchElementException.class, iterator::next);
    }
}
