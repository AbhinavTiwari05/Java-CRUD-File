public class StackTemplate<T> {
    private static final int SIZE = 5;
    private Object[] stack;
    private int top;

    public StackTemplate() {
        stack = new Object[SIZE];
        top = -1;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == SIZE - 1;
    }

    public void push(T element) {
        if (isFull()) {
            System.out.println("Stack is FULL. Cannot push " + element);
            return;
        }
        stack[++top] = element;
        System.out.println(element + " pushed into the stack.");
    }

    public void pop() {
        if (isEmpty()) {
            System.out.println("Stack is EMPTY. Cannot pop.");
            return;
        }
        System.out.println(stack[top--] + " popped from the stack.");
    }

    public T peek() {
        if (isEmpty()) {
            System.out.println("Stack is EMPTY.");
            return null;
        }
        return (T) stack[top];
    }

    public static void main(String[] args) {
        StackTemplate<Integer> intStack = new StackTemplate<>();
        intStack.push(10);
        intStack.push(20);
        intStack.push(30);
        System.out.println("Top element: " + intStack.peek());
        intStack.pop();
        System.out.println("Top after pop: " + intStack.peek());

        StackTemplate<String> strStack = new StackTemplate<>();
        strStack.push("Hello");
        strStack.push("ByteXL");
        System.out.println("Top string element: " + strStack.peek());
    }
}
