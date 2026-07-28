package day14;

class Queue {
    private int front, rear, capacity;
    private int queue[];

    Queue(int size) {
        front = rear = 0;
        capacity = size;
        queue = new int[capacity];
    }

    void enqueue(int item) {
        if (capacity == rear) {
            resize();
        }
        
        queue[rear] = item;
        rear++;
        
    }
    void resize() {
        int newCapacity = capacity * 2;
        int[] newQueue = new int[newCapacity];
        for (int i = 0; i < capacity; i++) {
            newQueue[i] = queue[i];
        }
        queue = newQueue;
        capacity = newCapacity;
    }

    int dequeue() {
        if (front == rear) {
            System.out.println("Queue is empty");
            return -1;
        }
        int item = queue[front];
        for (int i = 0; i < rear - 1; i++) {
            queue[i] = queue[i + 1];
        }
        rear--;
        return item;
    }
    int front() {
        if (front == rear) {
            System.out.println("Queue is empty");
            return -1;
        }
        return queue[front];
    }
    int size() {
        return rear - front;
    }

    void display() {
        if (front == rear) {
            System.out.println("Queue is empty");
            return;
        }
        for (int i = front; i < rear; i++) {
            System.out.print(queue[i] + " ");
        }
        System.out.println();
    }
}

public class createclassQueue {
    
    public static void main(String[] args) {
        Queue queue = new Queue(5);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);
        queue.display();
        int frontItem = queue.front();
        System.out.println("Front item: " + frontItem);
        System.out.println("Size of queue: " + queue.size());
        System.out.println("Dequeued: " + queue.dequeue());
        queue.display();
        int frontItem1 = queue.front();
        System.out.println("Front item: " + frontItem1);
        System.out.println("Size of queue: " + queue.size());
        queue.enqueue(60);
        queue.display();
    }
    
}
