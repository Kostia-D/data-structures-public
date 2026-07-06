package com.denysov.datastructures.queue;

public class Test {
    public static void main(String[] args) {
        LinkedQueue<String> queue = new LinkedQueue<>();

        queue.enqueue("Hello");;
//        queue.enqueue(10); // compile error

        String value = queue.peek();

        value = queue.dequeue();

//        queue.contains(100); // compile error

    }
}
