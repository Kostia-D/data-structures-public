package com.denysov.datastructures.queue;

// FIFO * перший зайшов, перший вийшов
// Enqueue - кладемо до черги
// Dequeue - дістаємо із черги

public interface Queue {
    void enqueue(Object value);

    Object dequeue();

    Object peek();

    int size();

    boolean isEmpty();

    boolean contains(Object value);

    void clear();

    // [A, B, C] if size = 3
    String toString();
}
