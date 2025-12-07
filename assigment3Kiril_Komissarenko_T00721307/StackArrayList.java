import java.util.ArrayList;

public class StackArrayList<T> implements StackADT<T>{
    ArrayList<T> list;
    int count;

    public StackArrayList(){
        list = new ArrayList<>();
        count = 0;
    }

    /**
     * Add element to Stack
     */
    public void push(T element){
        list.add(count++, element);
    }

    /**
     * Remove element from Stack
     */
    public T pop() throws IllegalStateException{
        if(isEmpty())
            throw new IllegalStateException();

        return list.remove(--count);
    }

    /**
     * Return last element from stack
     */
    public T peek() throws IllegalStateException{
        if(isEmpty())
            throw new IllegalStateException();

        return list.get(count - 1);
    }

    /**
     * Return size of stack
     */
    public int size(){
        return count;
    }

    /**
     * Return true if stack is empty and false if not
     */
    public boolean isEmpty(){
        return count == 0;
    }

    /**
     * Return stack as String
     */
    public String toString(){
        String result = "";

        for(T elem : list){
            result += elem + " ";
        }

        return result;
    }
}
