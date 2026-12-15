public class Test11 {
    public static void main(String[] args) {
        IntCircularQueue queue = new IntCircularQueue(3);

        System.out.println(queue.offer(10)); // true
        System.out.println(queue.offer(20)); // true
        System.out.println(queue.offer(30)); // true
        System.out.println(queue.offer(40)); // false

        System.out.println(queue.poll());    // 10
        System.out.println(queue.offer(40)); // true
        System.out.println(queue.peek());    // 20
        System.out.println(queue.poll());    // 20
        System.out.println(queue.poll());    // 30
        System.out.println(queue.poll());    // 40
        System.out.println(queue.isEmpty()); // true

        IntCircularQueue one = new IntCircularQueue(1);
        System.out.println(one.offer(7));     // true
        System.out.println(one.offer(8));     // false
        System.out.println(one.poll());       // 7
        System.out.println(one.offer(8));     // true
        System.out.println(one.poll());       // 8
    }
}

class IntCircularQueue {
    private int[] data;
    private int front;
    private int rear;
    private int size;

    IntCircularQueue(int capacity) {
        data = new int[capacity];
        front = 0;
        rear = 0;
        size = 0;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    public boolean offer(int value) {
        if (size==data.length) {
            return false;
        }
        data[rear]=value;
        rear=(rear+1)%data.length;
        size++;
        return true;
    }

    public int poll() {
        if (isEmpty()) {
            throw new IllegalStateException("空队列");
        }
        int a=data[front];
        front=(front+1)%data.length;
        size--; 
        return a;
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("空队列");
        }
        int a=data[front];
        return a;
    }
}