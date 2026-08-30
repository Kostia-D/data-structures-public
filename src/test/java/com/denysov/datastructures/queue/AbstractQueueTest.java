package com.denysov.datastructures.queue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Iterator;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.*;

public abstract class AbstractQueueTest {
    private Queue<String> queue;

    @BeforeEach
    public void before() {
        queue = getQueue();
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
    }

    protected abstract Queue<String> getQueue();

    @Test
    public void testEnqueueAndDequeueWorksCorrectlyAndChangesSize() {
        assertEquals(3, queue.size());
        queue.enqueue("D");
        assertEquals(4, queue.size());
        queue.enqueue(null);
        assertEquals(5, queue.size());
        assertEquals("A", queue.dequeue());
        assertEquals(4, queue.size());
        assertEquals("B", queue.dequeue());
        assertEquals(3, queue.size());
    }

    @Test
    public void testPeekWorksCorrectly() {
        assertEquals(3, queue.size());
        assertEquals("A", queue.peek());
        assertEquals(3, queue.size());
        assertEquals("A", queue.dequeue());
        assertEquals("B", queue.peek());
        assertEquals(2, queue.size());
    }

    @Test
    public void testIsEmptyWorksCorrectly() {
        assertEquals(3, queue.size());
        assertFalse(queue.isEmpty());
        assertEquals("A", queue.dequeue());
        assertEquals("B", queue.dequeue());
        assertEquals("C", queue.dequeue());
        assertEquals(0, queue.size());
        assertTrue(queue.isEmpty());
    }

    @Test
    public void testContainsWorksCorrectly() {
        assertTrue(queue.contains("A"));
        assertFalse(queue.contains("D"));
        queue.enqueue(null);
        assertTrue(queue.contains(null));
    }

    @Test
    public void testClearWorksCorrectly() {
        assertEquals(3, queue.size());
        queue.clear();
        assertEquals(0, queue.size());
        assertTrue(queue.isEmpty());

        queue.enqueue("C");
        assertEquals("C", queue.peek());
        assertEquals(1, queue.size());
    }

    @Test
    public void testThrowsIllegalStateExceptionWhenDequeueOnEmptyQueue() {
        queue.clear();
        assertThrows(IllegalStateException.class, () -> queue.dequeue());
    }

    @Test
    public void testThrowsIllegalStateExceptionWhenPeekOnEmptyQueue() {
        queue.clear();
        assertThrows(IllegalStateException.class, () -> queue.peek());
    }

    @Test
    public void testToStringWorksCorrectly() {
        queue.enqueue(null);
        assertEquals("[A, B, C, null]", queue.toString());
    }

    @Test
    public void testIteratorWorksCorrectly() {
        Iterator<String> iterator = queue.iterator();

        assertTrue(iterator.hasNext());
        assertEquals("A", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("B", iterator.next());
        assertTrue(iterator.hasNext());
        assertEquals("C", iterator.next());
        assertFalse(iterator.hasNext());
        assertThrows(NoSuchElementException.class, iterator::next);
    }
}
