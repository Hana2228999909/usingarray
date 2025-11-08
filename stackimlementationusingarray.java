import java.util.Arrays;
import java.util.EmptyStackException;

public class stackimlementationusingarray{

    // ---------- STACK CLASS ----------
    public static class ArrayStack<T> {
        private static final int DEFAULT = 2;
        private int top;
        private T[] stack;

        // Constructor (default)
        public ArrayStack() {
            this(DEFAULT);
        }

        // Constructor with initial size
        public ArrayStack(int initial) {
            top = 0;
            stack = (T[]) (new Object[initial]);
        }

        // Push method
        public void push(T element) {
            if (size() == stack.length)
                expand();
            stack[top] = element;
            top++;
        }

        // Expand when full
        private void expand() {
            stack = Arrays.copyOf(stack, stack.length * 2);
        }

        // Pop method
        public T pop() throws EmptyStackException {
            if (isEmpty())
                throw new EmptyStackException();
            top--;
            T out = stack[top];
            stack[top] = null;
            return out;
        }

        // Peek method
        public T peek() {
            if (isEmpty())
                throw new EmptyStackException();
            return stack[top - 1];
        }

        // Display elements
        public void display() {
            if (isEmpty()) {
                System.out.println("Stack is empty!");
                return;
            }
            System.out.println("Stack elements:");
            for (int i = 0; i < top; i++) {
                System.out.println(stack[i]);
            }
            System.out.println();
        }

        // Check empty
        public boolean isEmpty() {
            return top == 0;
        }

        // Size method
        public int size() {
            return top;
        }
    }

    // ---------- MAIN TESTER ----------
    public static void main(String[] args) {
        // Use String type stack
        ArrayStack<String> stack = new ArrayStack<>();

        System.out.println("Pushing elements...");
        stack.push("Apple");
        stack.push("Banana");
        stack.push("Cherry");

        stack.display();

        System.out.println("Current top: " + stack.peek());
        System.out.println("Stack size: " + stack.size());

        System.out.println("\nPopping an element...");
        System.out.println("Popped: " + stack.pop());

        System.out.println("\nAfter pop:");
        stack.display();

        System.out.println("Is stack empty? " + stack.isEmpty());
    }
}
