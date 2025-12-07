import java.util.LinkedList;

public class StackLinkedList<T> implements StackADT<T>{
    LinkedList<T> list;
    int count;

    public StackLinkedList() {
        list = new LinkedList<>();
        count = 0;
    }

    /**
     * Add element to Stack
     */
    public void push(T element) {
        count++;
        list.add(element);
    }

    /**
     * Remove element from Stack
     */
    public T pop() throws IllegalStateException{
        if(isEmpty())
            throw new IllegalStateException();

        count--;

        return list.removeLast();
    }

    /**
     * Return last element from stack
     */
    public T peek() throws IllegalStateException{
        if(isEmpty())
            throw new IllegalStateException();

        return list.getLast();
    }

    /**
     * Return size of stack
     */
    public int size() {
        return count;
    }

    /**
     * Return true if stack is empty and false if not
     */
    public boolean isEmpty() {
        return count == 0;
    }

    /**
     * Return stack as String
     */
    public String toString() {
        String result = "";

        for(T elem : list){
            result += elem + " ";
        }

        return result;
    }
}
