package com.denysov.datastructures.queue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

@DisplayName("ArrayQueue tests")
public class ArrayQueueTest extends AbstractQueueTest {

    @Override
    protected Queue<String> getQueue() {
        return new ArrayQueue<>();
    }

    @Test
    public void testConstructorWithInitialCapacityThrowsExceptionForNegativeValue() {
        assertThrows(IllegalArgumentException.class, () -> new ArrayQueue<>(-2));
    }

    @Test
    public void testArrayQueueWithZeroInitialCapacityGrowsCorrectly() {
        ArrayQueue<String> arrayQueue = new ArrayQueue<>(0);
        assertEquals(0, arrayQueue.size());
        arrayQueue.enqueue("A");
        assertEquals(1, arrayQueue.size());
        arrayQueue.enqueue("B");
        assertEquals(2, arrayQueue.size());
        arrayQueue.enqueue("C");
        assertEquals(3, arrayQueue.size());
        assertEquals("A", arrayQueue.dequeue());
        assertEquals(2, arrayQueue.size());
        assertEquals("B", arrayQueue.dequeue());
        assertEquals(1, arrayQueue.size());
        assertEquals("C", arrayQueue.dequeue());
        assertEquals(0, arrayQueue.size());
        assertTrue(arrayQueue.isEmpty());
    }
}
