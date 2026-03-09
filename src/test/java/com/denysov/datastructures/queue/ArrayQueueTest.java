package com.denysov.datastructures.queue;

//    void enqueue(Object value); кладем в очередь
//    Object dequeue(); достаем из очереди (возвращает объект)
//    Object peak(); смотрит, какое значение будет следующим (объект не достается)
//    int size(); возвращает размер
//    boolean isEmpty();
//    boolean contains(Object value); проверяет есть ли такое значение
//    void clear();
//    String toString(); в формате: [A, B, C]

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayQueueTest {

    @DisplayName("test enqueue and dequeue work correctly and change size clear and verify is empty")
    @Test
    public void testEnqueueAndDequeueWorkCorrectlyAndChangeSizeClearAndIsEmpty() {
        ArrayQueue arrayQueue = new ArrayQueue();
        arrayQueue.enqueue("A");
        arrayQueue.enqueue("B");
        arrayQueue.enqueue("C");

        assertEquals(3, arrayQueue.size());
        assertEquals("A", arrayQueue.dequeue());
        assertEquals("B", arrayQueue.dequeue());
        assertEquals(1, arrayQueue.size());
        arrayQueue.clear();
        assertEquals(0, arrayQueue.size());
        assertTrue(arrayQueue.isEmpty());
    }

    @Test
    public void testEnqueueAndPeek() {
        ArrayQueue arrayQueue = new ArrayQueue();
        arrayQueue.enqueue("A");
        arrayQueue.enqueue("B");
        arrayQueue.enqueue("C");

        assertEquals(3, arrayQueue.size());
        assertEquals("A", arrayQueue.peek());
        assertEquals(3, arrayQueue.size());
        assertEquals("A", arrayQueue.dequeue());
        assertEquals("B", arrayQueue.peek());
        assertEquals(2, arrayQueue.size());
    }

    @Test
    public void testContainsReturnTrue() {
        ArrayQueue arrayQueue = new ArrayQueue();
        arrayQueue.enqueue("A");
        arrayQueue.enqueue("B");

        assertTrue(arrayQueue.contains("A"));
    }

    @Test
    public void testContainsReturnFalse() {
        ArrayQueue arrayQueue = new ArrayQueue();
        arrayQueue.enqueue("A");
        arrayQueue.enqueue("B");

        assertFalse(arrayQueue.contains("C"));
    }

    @Test
    public void testContainsReturnFalseWhenChackNull() {
        ArrayQueue arrayQueue = new ArrayQueue();
        arrayQueue.enqueue("A");

        assertFalse(arrayQueue.contains(null));
    }

    @Test
    public void testToStringWorkCorrectly() {
        ArrayQueue arrayQueue = new ArrayQueue();
        arrayQueue.enqueue("A");
        arrayQueue.enqueue("B");
        arrayQueue.enqueue("C");

        assertEquals("[A, B, C]", arrayQueue.toString());
    }

    @Test
    public void testEnqueueOverInitialCapacity() {
        ArrayQueue arrayQueue = new ArrayQueue(3);
        arrayQueue.enqueue("A");
        arrayQueue.enqueue("B");
        arrayQueue.enqueue("C");
        arrayQueue.enqueue("E");
    }

    @Test
    public void testThrowIllegalStateExceptionWhenDequeueOnEmptyQueue() {
        ArrayQueue arrayQueue = new ArrayQueue();
        Assertions.assertThrows(IllegalStateException.class, () -> {
            arrayQueue.dequeue();
        });
    }

    @Test
    public void testThrowIllegalStateExceptionWhenPeekOnEmptyQueue() {
        ArrayQueue arrayqueue = new ArrayQueue();
        Assertions.assertThrows(IllegalStateException.class, () -> {
            arrayqueue.peek();
        });
    }

    @Test
    public void test() {
        ArrayQueue arrayQueue = new ArrayQueue();
        for (int i = 0; i < 10; i++) {
            arrayQueue.enqueue(i);

        }
        for (int i = 0; i < 10; i++) {
            System.out.println(arrayQueue.dequeue());
        }

        for (int i = 0; i < 10; i++) {
            arrayQueue.enqueue(i);

        }
        for (int i = 0; i < 10; i++) {
            System.out.println(arrayQueue.dequeue());
        }

    }
}
