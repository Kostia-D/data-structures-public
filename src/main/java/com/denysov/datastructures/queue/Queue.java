package com.denysov.datastructures.queue;

// FIFO * перший зайшов, перший вийшов
// Enqueue - кладемо до черги
// Dequeue - дістаємо із черги

public interface Queue<T> {
    void enqueue(T value);

    T dequeue();

    T peek();

    int size();

    boolean isEmpty();

    boolean contains(T value);

    void clear();

    // [A, B, C] if size = 3
    String toString();
}
