package queue;
import java.util.ArrayList;

public class QueueB {

    static class Queue {
        static ArrayList<Integer> list = new ArrayList<>();

        public static boolean isEmpty() {
            return list.size() == 0;
        }

        public static void add(int data) {
            list.add(data);
        }

        public static int remove() {
            if (isEmpty()) {
                return -1;
            }
            return list.remove(0);   
        }

        public static int peek() {
            if (isEmpty()) {
                return -1;
            }
            return list.get(0);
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
