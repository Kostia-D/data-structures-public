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
    public void testAddWorkCorrectlyAndChangeSize() {
        assertEquals(3, list.size());
        list.add("D");
        assertEquals(4, list.size());
        list.add(null);
        assertEquals(5, list.size());
    }

    @Test
    public void testGetWorkCorrectlyAndDoesNotChangeSize() {
        assertEquals(3, list.size());
        assertEquals("A", list.get(0));
        assertEquals(3, list.size());
        assertEquals("B", list.get(1));
        assertEquals(3, list.size());
        assertEquals("C", list.get(2));
        assertEquals(3, list.size());
    }

    @Test
    public void testAddByIndexWorkCorrectlyAndChangeSize() {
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
    }

    @Test
    public void testAddValueByIndexWorkCorrectly() {
        list.add("A");
        list.add("B");
        list.add("C");

        list.add("D", 1);

        assertEquals(4, list.size());
        assertEquals("A", list.get(0));
        assertEquals("D", list.get(1));
        assertEquals("B", list.get(2));
        assertEquals("C", list.get(3));
    }

    @Test
    public void testAddThrowExceptionWhenIndexLessThanZero() {
        assertThrows(IndexOutOfBoundsException.class, () -> {
            list.add("A", -1); // потрібно погугліти як коректно перевірити саме цю помилку (ексепшен викидуєтсья й на іншу помилку)
        });
    }

    @Test
    public void testAddThrowExceptionWhenIndexLargerThanSize() {
        assertThrows(IndexOutOfBoundsException.class, () -> {
            ;
            list.add("B", 3);
        });
        assertThrows(IndexOutOfBoundsException.class, () -> {
            list.add("C", 10);
        });
    }

    @Test
    public void testRemoveValueByIndexWorkCorrectly() {
        list.add("A");
        list.add("B");
        list.add("C");

        assertEquals("B", list.remove(1));
        assertEquals(2, list.size());
        assertEquals("A", list.get(0));
        assertEquals("C", list.get(1));
    }

    @Test
    public void testRemoveThrowExceptionWhenIndexOutOfBounds() {
        list.add("A");
        list.add("B");
        list.add("C");

        assertThrows(IndexOutOfBoundsException.class, () -> {
            list.remove(-1);
        });
        assertThrows(IndexOutOfBoundsException.class, () -> {
            list.remove(-3);
        });
        assertThrows(IndexOutOfBoundsException.class, () -> {
            list.remove(10);
        });
    }

    @Test
    public void testGetThrowExceptionWhenIndexOutOfBounds() {
        list.add("A");
        list.add("B");
        list.add("C");

        assertThrows(IndexOutOfBoundsException.class, () -> {
            list.get(-1);
        });
        assertThrows(IndexOutOfBoundsException.class, () -> {
            list.get(4);
        });
        assertThrows(IndexOutOfBoundsException.class, () -> {
            list.get(10);
        });
    }

    @Test
    public void testSetWorkCorrectly() {
        list.add("A");
        list.add("B");
        list.add("C");

        assertEquals(3, list.size());
        assertEquals("B", list.get(1));

        Object result = list.set("D", 1);

        assertEquals(3, list.size());
        assertEquals("D", list.get(1));
        assertEquals("B", result);
    }

    @Test
    public void testSetThrowExceptionWhenIndexOutOfBounds() {
        list.add("A");
        list.add("B");
        list.add("C");

        assertThrows(IndexOutOfBoundsException.class, () -> {
            list.set("D", -1);
        });
        assertThrows(IndexOutOfBoundsException.class, () -> {
            list.set("D", 5);
        });
    }

    @Test
    public void testClearRemoveAllElements() {
        list.add("A");
        list.add("B");

        list.clear();

        assertEquals(0, list.size());
    }

    @Test
    public void testIsEmptyReturnsRightBoolean() {
        list.add("A");

        assertFalse(list.isEmpty());

        list.clear();

        assertTrue(list.isEmpty());
    }

    @Test
    public void testContainsReturnsRightBoolean() {
        list.add("A");
        list.add("B");
        list.add("C");

        assertTrue(list.contains("B"));
        assertFalse(list.contains("D"));
        assertFalse(list.contains(null));
    }

    @Test
    public void testIndexOfReturnsRightIndex() {
        list.add("A");
        list.add("B");
        list.add("B");

        assertEquals(1, list.indexOf("B"));
        assertEquals(-1, list.indexOf("C"));
        assertEquals(-1, list.indexOf(null));
    }

    @Test
    public void testLastIndexOfReturnRightIndex() {
        list.add("A");
        list.add("B");
        list.add("B");

        assertEquals(2, list.lastIndexOf("B"));
        assertEquals(-1, list.lastIndexOf("C"));
        assertEquals(-1, list.lastIndexOf(null));
    }

    @Test
    public void testToStringPrintsAllValues() {
        list.add("A");
        list.add("B");
        list.add("C");

        assertEquals("[A, B, C]", list.toString());
    }

    // from LinkedListTest
    @Test
    public void testAddAndGetValueReturnSize() {
        list.add("C");
        list.add("E", 1);
        list.add("A", 0);
        list.add("D", 2);
        list.add("B", 1);

        assertEquals(5, list.size());
        assertEquals("A", list.get(0));
        assertEquals("B", list.get(1));
        assertEquals("E", list.get(4));
        assertThrows(IndexOutOfBoundsException.class, () -> list.add("F", -1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(5));
    }

    @Test
    public void testRemoveAndClear() {
        list.add("A");
        list.add("B");
        assertEquals("B", list.get(1));
        assertEquals(2, list.size());

        assertEquals("B", list.remove(1));

        assertEquals(1, list.size());
        assertEquals("A", list.get(0));
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(1));
        assertFalse(list.isEmpty());

        assertEquals("A", list.remove(0));

        assertEquals(0, list.size());
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
        assertTrue(list.isEmpty());

        list.add("C");
        assertEquals(1, list.size());
        list.clear();

        assertEquals(0, list.size());
        assertThrows(IndexOutOfBoundsException.class, () -> list.get(0));
        assertTrue(list.isEmpty());
    }

    @Test
    public void testSetAndContainsValue() {
        list.add("A");
        list.add("C");

        assertEquals("C", list.set("B", 1));

        assertEquals("B", list.get(1));
        assertTrue(list.contains("B"));
        assertFalse(list.contains("C"));
        assertFalse(list.contains(null));
        assertThrows(IndexOutOfBoundsException.class, () -> list.set("D", -1));
        assertThrows(IndexOutOfBoundsException.class, () -> list.set("D", 2));
    }

    @Test
    public void testIndexOfAndLastIndexOf() {
        list.add("A");
        list.add("B");
        list.add("A");
        list.add("C");

        assertEquals(0, list.indexOf("A"));
        assertEquals(2, list.lastIndexOf("A"));
        assertEquals(-1, list.indexOf(null));
    }

    @Test
    public void testToString() {
        assertEquals("[]", list.toString());

        list.add("A");
        list.add("B");
        list.add("C");

        assertEquals("[A, B, C]", list.toString());
    }

    @Test
    public void testIterator() {
        list.add("A");
        list.add("B");
        list.add("C");

        Iterator<String> iterator = list.iterator();
        assertTrue(iterator.hasNext());
        assertEquals("A", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("B", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("C", iterator.next());
        assertFalse(iterator.hasNext());

        StringBuilder stringBuilder = new StringBuilder();
        for (Object object : list) {
            stringBuilder.append(object);
        }
        assertEquals("ABC", stringBuilder.toString());
    }

    @Test
    public void testIteratorOnEmptyList() {
        Iterator<String> iterator = list.iterator();
        assertFalse(iterator.hasNext());

        assertThrows(NoSuchElementException.class, () -> iterator.next());
    }
}
