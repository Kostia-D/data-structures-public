package com.denysov.datastructures.stack;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayStackTest {
    private ArrayStack<String> arrayStack;

    @BeforeEach
    public void before() {
        arrayStack = new ArrayStack<>();
        arrayStack.push("A");
        arrayStack.push("B");
    }

    @Test
    public void testConstructorWithInitialCapacityThrowsExceptionForNegativeValue() {
        assertThrows(IllegalArgumentException.class, () -> new ArrayStack<>(-2));
    }

    @Test
    public void testPushAndPopWorksCorrectlyAndChangesSize() {
        assertEquals(2, arrayStack.size());
        arrayStack.push(null);
        assertEquals(3, arrayStack.size());
        assertNull(arrayStack.pop());
        assertEquals(2, arrayStack.size());
        assertEquals("B", arrayStack.pop());
        assertEquals(1, arrayStack.size());
        assertEquals("A", arrayStack.pop());
        assertEquals(0, arrayStack.size());
    }

    @Test
    public void testStackWithZeroInitialCapacityGrowsCorrectly() {
        ArrayStack<String> arrayStack = new ArrayStack<>(0);
        assertEquals(0, arrayStack.size());
        arrayStack.push("A");
        assertEquals(1, arrayStack.size());
        arrayStack.push("B");
        assertEquals(2, arrayStack.size());
        arrayStack.push("C");
        assertEquals(3, arrayStack.size());

        assertEquals("C", arrayStack.pop());
        assertEquals("B", arrayStack.pop());
        assertEquals("A", arrayStack.pop());
        assertEquals(0, arrayStack.size());
    }

    @Test
    public void testPeekWorksCorrectly() {
        assertEquals(2, arrayStack.size());
        assertEquals("B", arrayStack.peek());
        assertEquals(2, arrayStack.size());
        arrayStack.push(null);
        assertEquals(3, arrayStack.size());
        assertNull(arrayStack.peek());
        assertEquals(3, arrayStack.size());
    }

    @Test
    public void testEmptyWorksCorrectly() {
        arrayStack.pop();
        assertFalse(arrayStack.isEmpty());
        arrayStack.pop();
        assertTrue(arrayStack.isEmpty());
    }

    @Test
    public void testIsEmptyReturnsTrueOnStackAfterClear() {
        assertEquals(2, arrayStack.size());
        arrayStack.clear();
        assertEquals(0, arrayStack.size());
        assertTrue(arrayStack.isEmpty());

        arrayStack.push("C");
        assertEquals("C", arrayStack.peek());
        assertEquals(1, arrayStack.size());
    }

    @Test
    public void testContainsWorksCorrectly() {
        assertTrue(arrayStack.contains("A"));
        assertFalse(arrayStack.contains("C"));
        arrayStack.push(null);
        assertTrue(arrayStack.contains(null));
        arrayStack.clear();
        assertFalse(arrayStack.contains("A"));
    }

    @Test
    public void testThrowsIllegalStateExceptionWhenPopOnEmptyStack() {
        arrayStack.clear();
        assertThrows(IllegalStateException.class, () -> arrayStack.pop());
    }

    @Test
    public void testThrowsIllegalStateExceptionWhenPeekOnEmptyStack() {
        arrayStack.clear();
        assertThrows(IllegalStateException.class, () -> arrayStack.peek());
    }

    @Test
    public void testToStringWorksCorrectly() {
        arrayStack.push(null);
        assertEquals("[null, B, A]", arrayStack.toString());
    }

    @Test
    public void testIteratorWorksCorrectly() {
        arrayStack.push("C");
        Iterator<String> iterator = arrayStack.iterator();

        assertTrue(iterator.hasNext());
        assertEquals("C", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("B", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("A", iterator.next());
        assertFalse(iterator.hasNext());
        assertThrows(NoSuchElementException.class, iterator::next);
    }
}
