package assigment2;

public class DropOutStackTester {
    public static void main(String[] args){
        //EXERCISE 2
        DropOutStack<String> dropOutStack = new DropOutStack<>();

        dropOutStack.push("Kiril");
        dropOutStack.push("Mykyta");
        dropOutStack.push("Ilia");

        System.out.println("\nElements of the stack: " + dropOutStack.toString());
        System.out.println("Size of the stack " + dropOutStack.size());
        System.out.println("Top element of the stack: " + dropOutStack.peek());

        dropOutStack.push("Anna");
        dropOutStack.push("Yulia");

        System.out.println("\nElements of the stack: " + dropOutStack.toString());
        System.out.println("Size of the stack " + dropOutStack.size());
        System.out.println("Top element of the stack: " + dropOutStack.peek());

    }
}
