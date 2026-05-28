// Interface defining Stack operations
interface Stack {
    void push(int item);
    int pop();
    int peek();
    boolean isEmpty();
    int size();
}

// Dynamic Stack implementation
class DynamicStack implements Stack {
    private int[] stack;
    private int top;
    private int capacity;

    // Constructor
    public DynamicStack(int capacity) {
        this.capacity = capacity;
        this.stack = new int[capacity];
        this.top = -1;
    }

    // Push operation (dynamically resizes if full)

    public void push(int item) {
        if (top == capacity - 1) {
            resize();
        }
        stack[++top] = item;
    }

    // Pop operation
    
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return -1;
        }
        return stack[top--];
    }

    // Peek operation
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top];
    }

    // Check if stack is empty
    
    public boolean isEmpty() {
        return top == -1;
    }

    // Get the current size of the stack
    
    public int size() {
        return top + 1;
    }

    // Method to resize the stack when full
    private void resize() {
        int newCapacity = capacity * 2;
        int[] newStack = new int[newCapacity];
        System.arraycopy(stack, 0, newStack, 0, capacity);
        stack = newStack;
        capacity = newCapacity;
        System.out.println("Stack resized to capacity: " + capacity);
    }

    // Display stack elements
    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Stack: ");
        for (int i = 0; i <= top; i++) {
            System.out.println(stack[i] + " ");
        }
        System.out.println();
    }
}

// Main class to test DynamicStack
public class DynamicStackDemo {
    public static void main(String[] args) {
        DynamicStack stack = new DynamicStack(3);

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.display();

        stack.push(40); // Triggers resizing
        stack.display();

        System.out.println("Popped: " + stack.pop());
        stack.display();

        System.out.println("Top element: " + stack.peek());
        System.out.println("Stack size: " + stack.size());
    }
}