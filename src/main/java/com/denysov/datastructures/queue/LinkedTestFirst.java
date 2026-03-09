package com.denysov.datastructures.queue;

public class LinkedTestFirst {
    public static void main(String[] args) {
        NodeFirst head = new NodeFirst(1);
        NodeFirst second = new NodeFirst(2);
        head.next = second;
        NodeFirst third = new NodeFirst(3);
        second.next = third;

        System.out.println(getByIndex(head, 0));
        System.out.println(getByIndex(head, 1));
        System.out.println(getByIndex(head, 2));
    }
    static Object getByIndex(NodeFirst head, int index) {
        NodeFirst current = head;

//        if (index == 0) {
//            return head.value;
//        } else if (index == 1) {
//            Node current = head.next;
//            return current.value;
//        } else if (index == 2) {
//            Node current = head.next;
//            current = current.next;
//            return current.value;
//        }
//    return null;

        for (int i = 0; i < index; i++) {
            current = current.next;
        }
        return current.value;


    }
}

class NodeFirst {
    Object value;
    NodeFirst next;

    public NodeFirst(Object value) {
        this.value = value;
    }
}
