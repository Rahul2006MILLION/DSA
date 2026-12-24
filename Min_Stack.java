
import java.util.Stack;

class Min_Stack {

    Stack<Integer> stack;
    Stack<Integer> minStack;

    public Min_Stack() {
        stack = new Stack<>();
        minStack = new Stack<>();
    }

    public void push(int val) {

        stack.push(val);

        if (minStack.isEmpty()) {
            minStack.push(val);
        } 
        else {
            minStack.push(
                Math.min(val, minStack.peek())
            );
        }
    }

    public void pop() {

        if (!stack.isEmpty()) {
            stack.pop();
            minStack.pop();
        }
    }

    public int top() {
        return stack.peek();
    }

    public int getMin() {
        return minStack.peek();
    }
    public static void main(String[] args) {

    Min_Stack obj = new Min_Stack();

    obj.push(5);
    obj.push(3);
    obj.push(7);
    obj.push(2);

    System.out.println(obj.getMin()); // 2

    obj.pop();

    System.out.println(obj.getMin()); // 3

    System.out.println(obj.top());    // 7
}
}
