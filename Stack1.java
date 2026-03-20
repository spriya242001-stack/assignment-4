package ArraysTest;

import java.util.Stack;

public class Stack1 {

    Stack<Integer> stack = new Stack<>();

    
    public void pushElement(int value) {
        stack.push(value);
        System.out.println(value + " pushed to stack");
    }

    
    public void popElement() {
        if (!stack.isEmpty()) {
            System.out.println(stack.pop() + " removed from stack");
        } else {
            System.out.println("Stack is empty!");
        }
    }

   
    public void checkElement() {
        if (!stack.isEmpty()) {
            System.out.println("Top element: " + stack.peek());
        } else {
            System.out.println("Stack is empty!");
        }
    }

    public static void main(String[] args) {
        Stack1 s = new Stack1();

        s.pushElement(10);
        s.pushElement(20);

        s.checkElement();
        s.popElement();
    }
}