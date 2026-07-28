package day14;
class Stack {
    private int top, capacity;
    private int stack[];

    Stack(int size) {
        top = -1;
        capacity = size;
        stack = new int[capacity];
    }

    void push(int item) {
        if (top == capacity - 1) {
            resize();
        }
        stack[++top] = item;
    }

    void resize() {
        int newCapacity = capacity * 2;
        int[] newStack = new int[newCapacity];
        for (int i = 0; i < capacity; i++) {
            newStack[i] = stack[i];
        }
        stack = newStack;
        capacity = newCapacity;
    }

    int pop() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top--];
    }

    int peek() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top];
    }

    int size() {
        return top + 1;
    }

    void display() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }
        for (int i = top; i >= 0; i--) {
            System.out.print(stack[i] + " ");
        }
        System.out.println();
    }
}
public class createclassStack {
    public static void main(String[] args) {
        Stack stack = new Stack(5);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();
        System.out.println("Popped element: " + stack.pop());
        stack.display();
    }
}
