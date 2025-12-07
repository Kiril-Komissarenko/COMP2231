package assigment2;

public class ArrayStackTester {
    public static void main(String[] args){
        ArrayStack<Integer> stack = new ArrayStack<>();

        //Demonstrate working of push method
        stack.push(19);
        stack.push(20);
        stack.push(15);
        stack.push(35);

        //Demonstrate working of toString, peek, size, isEmpty method
        System.out.println("\ncurrent stack: " + stack.toString());
        System.out.println("peek element (should be 35): " + stack.peek());
        System.out.println("stack size (should be 4): " + stack.size());
        System.out.println("stack empty? " + stack.isEmpty());

        //Demonstrate working of pop method
        stack.pop();
        stack.pop();

        //Demonstrate working of toString, peek method
        System.out.println("\nstack after popping: " + stack.toString());
        System.out.println("peek element (should be 20): " + stack.peek());

        //Demonstrate working of pop method
        stack.pop();
        stack.pop();

        //Demonstrate working of toString, size, isEmpty method
        System.out.println("\nstack after more pops: " + stack.toString());
        System.out.println("stack size (should be 0): " + stack.size());
        System.out.println("stack empty? " + stack.isEmpty());

    }
}
