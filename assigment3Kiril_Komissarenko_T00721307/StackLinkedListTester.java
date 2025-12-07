public class StackLinkedListTester {
    public static void main(String[] args){
        System.out.println("===== StackLinkedList Tester =====\n");

        StackLinkedList<Integer> stack = new StackLinkedList<>();

        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);

        System.out.println("=================================");
        System.out.println("CHECKING STACK");
        System.out.println("=================================");
        System.out.println("stack elements: " + stack.toString());
        System.out.println("Size of stack: " + stack.size());
        System.out.println("Stack is empty: " + stack.isEmpty());
        System.out.println("First  element of stack: " + stack.peek());
        System.out.println("================================\n");

        System.out.println("================================");
        System.out.println("POPING THE STACK");
        System.out.println("================================");
        System.out.println("Removing element: " + stack.pop());
        System.out.println("Removing element: " + stack.pop());
        System.out.println("================================\n");

        System.out.println("=================================");
        System.out.println("CHECKING STACK");
        System.out.println("=================================");
        System.out.println("stack elements: " + stack.toString());
        System.out.println("Size of stack: " + stack.size());
        System.out.println("Stack is empty: " + stack.isEmpty());
        System.out.println("First  element of stack: " + stack.peek());
        System.out.println("================================\n");
    }
}
