package queue;

public class using_linkedlist {

    static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    static class Queue {
        static Node head = null;
        static Node tail = null;

        public static boolean isEmpty() {
            return head == null;
        }

        // enqueue (add at tail)
        public static void add(int data) {
            Node newNode = new Node(data);

            if (isEmpty()) {
                head = tail = newNode;
                return;
            }

            tail.next = newNode;
            tail = newNode;
        }

        // dequeue (remove from head)
        public static int remove() {
            if (isEmpty()) return -1;

            int front = head.data;
            head = head.next;

            if (head == null) {
                tail = null;
            }

            return front;
        }

        // peek
        public static int peek() {
            if (isEmpty()) return -1;
            return head.data;
        }
    }

    public static void main(String[] args) {

        Queue.add(1);
        Queue.add(2);
        Queue.add(3);

        while (!Queue.isEmpty()) {
            System.out.println(Queue.peek());
            Queue.remove();
        }
    }
}

