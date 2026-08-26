package com.denysov.datastructures.queue;

public class LinkedQueueTest extends AbstractQueueTest {

    @Override
    protected Queue<String> getQueue() {
        return new LinkedQueue<>();
    }

}