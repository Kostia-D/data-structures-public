package com.denysov.datastructures.queue;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

//public class AbstractQueueTest {
//
//    private Queue queue;
//
//    @BeforeEach
//    public void before() { queue = new ArrayQueue();
//    }

public abstract class AbstractQueueTest {
    private Queue<String> queue;

    @BeforeEach
    public void before() {
        queue = getQueue();
    }

    protected abstract Queue<String> getQueue();


//    todo ********* ПОЧИСТИТЬ ТЕСТЫ ОТ ВОЗМОЖНЫЙ ПОВТОРЕНИЙ *********

    @DisplayName("test enqueue and dequeue work correctly and change size clear and verify is empty")
    @Test
    public void testEnqueueAndDequeueWorkCorrectlyAndChangeSizeClearAndIsEmpty() {
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        assertEquals(3, queue.size());
        assertEquals("A", queue.dequeue());
        assertEquals("B", queue.dequeue());
        assertEquals(1, queue.size());
        queue.clear();
        assertEquals(0, queue.size());
        assertTrue(queue.isEmpty());
    }

    @Test
    public void testEnqueueOverInitialCapacity() {
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        queue.enqueue("D");
        queue.enqueue("E");
        queue.enqueue("F");
        queue.enqueue("G");
        queue.enqueue("H");
        queue.enqueue("I");
        queue.enqueue("J");
        queue.enqueue("K");
        queue.enqueue("L");
    }

    @Test
    public void testEnqueueAndDequeueWorkCorrectlyAndChangeSize() {
        queue.enqueue("A");
        queue.enqueue("B");

        assertEquals(2, queue.size());
        assertEquals("A", queue.dequeue());
        assertEquals("B", queue.dequeue());
        assertEquals(0, queue.size());
        assertTrue(queue.isEmpty());
    }

    @Test
    public void testEnqueueOverInitialCapacityAndDequeueWorkCorrectlyAndChangeSize() {
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        assertEquals(3, queue.size());
        assertEquals("A", queue.dequeue());
        assertEquals("B", queue.dequeue());
        assertEquals("C", queue.dequeue());

        assertEquals(0, queue.size());
        assertTrue(queue.isEmpty());
    }

    @Test
    public void testThrowIllegalStateExceptionWhenDequeueOnEmptyQueue() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            queue.dequeue();
        });
    }

    @Test
    public void testEmptyQueue() {
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    @Test
    public void testDequeueEmptyQueue() {
        assertTrue(queue.isEmpty());
        Assertions.assertThrows(IllegalStateException.class, () -> queue.dequeue());
    }

    @Test
    public void testPeekValue() {
        queue.enqueue("A");
        queue.enqueue("B");
        assertEquals("A", queue.peek());
    }

    @Test
    public void testEnqueueAndPeek() {
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        assertEquals(3, queue.size());
        assertEquals("A", queue.peek());
        assertEquals(3, queue.size());
        assertEquals("A", queue.dequeue());
        assertEquals("B", queue.peek());
        assertEquals(2, queue.size());
    }

    @Test
    public void testThrowIllegalStateExceptionWhenPeekOnEmptyQueue() {
        Assertions.assertThrows(IllegalStateException.class, () -> {
            queue.peek();
        });
    }

    @Test
    public void testContainsReturnTrue() {
        queue.enqueue("A");
        queue.enqueue("B");

        assertTrue(queue.contains("A"));
    }

//    @Test
//    public void testContainsValue() {
//        queue.enqueue("A");
//        queue.enqueue("B");
//        queue.enqueue("C");
//
//        assertTrue(queue.contains("B"));
//        assertFalse(queue.contains("D"));
//
//        Object a = queue.dequeue();
//        assertTrue("A".equals(a));
//
//        assertTrue(queue.contains("B"));
//    }

    @Test
    public void testContainsReturnFalse() {
        queue.enqueue("A");
        queue.enqueue("B");

        assertFalse(queue.contains("C"));
    }

    @Test
    public void testContainsReturnFalseWhenCheckNull() {
        queue.enqueue("A");

        assertFalse(queue.contains(null));
    }

    @Test
    public void testClearQueue() {
        assertTrue(queue.isEmpty());

        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");
        queue.enqueue("D");

        assertFalse(queue.isEmpty());

        queue.clear();

        assertTrue(queue.isEmpty());
    }

    @Test
    public void testToStringWorkCorrectly() {
        queue.enqueue("A");
        queue.enqueue("B");
        queue.enqueue("C");

        assertEquals("[A, B, C]", queue.toString());
    }
}
