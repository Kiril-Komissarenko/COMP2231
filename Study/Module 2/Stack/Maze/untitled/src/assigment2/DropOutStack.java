package assigment2;

public class DropOutStack<T> implements StackADT<T> {
    private final static int DEFAULT_CAPACITY = 3;
    int capacity;
    private int count;
    private LinearNode<T> top;
    /**
     * Creates an empty stack.
     */
    public DropOutStack()
    { this(DEFAULT_CAPACITY);}
    public DropOutStack(int capacity)
    {
        this.capacity = capacity;
        count = 0;
        top = null;
    }
    /**
     * Adds the specified element to the top of this stack.
     * @param element element to be pushed on stack
     */
    public void push(T element)
    {
        if(size() >= capacity){
            removeBottom();
        }
        LinearNode<T> temp2 = new LinearNode<T>(element);
        temp2.setNext(top);
        top = temp2;
        count++;
    }

    /**
     * Removes the bottom element from the stack.
     * Used when the stack exceeds its capacity.
     */
    private void removeBottom(){
        if (top == null) return; // empty

        // Case: only one node
        if (top.getNext() == null) {
            top = null;
            return;
        }

        LinearNode<T> temp = new LinearNode<>();
        temp = top;
        while(temp.getNext().getNext() != null){
            temp = temp.getNext();
        }
        temp.setNext(null);
        count--;
    }

    /**
     * Removes the element at the top of this stack and returns a
     * reference to it.
     * @return element from top of stack
     * @throws EmptyCollectionException if the stack is empty
     */
    public T pop() throws EmptyCollectionException
    {
        if (isEmpty())
            throw new EmptyCollectionException("stack");
        T result = top.getElement();
        top = top.getNext();
        count--;
        return result;
    }

    /**
     * Returns a reference to the element at the top of this stack.
     * The element is not removed from the stack.
     *
     * @return element on top of stack
     * @throws EmptyCollectionException if stack is empty
     */
    public T peek() throws EmptyCollectionException
    {
        if(isEmpty())
            throw new EmptyCollectionException("stack");
        return top.getElement();
    }

    /**
     * Returns size of stack
     * @return return overall amount of elements in stack as int
     */
    public int size()
    {
        return count;
    }

    /**
     * Returns true if stack is empty and false if not
     * @return true is stack have no elements
     */
    public boolean isEmpty() {
        return count == 0;
    }


    /**
     * Returns stack as String
     * @return return all stack elements together as String
     */
    public String toString()
    {
        LinearNode<T> temp = top;
        String result = "";

        while(temp != null)
        {
            result += temp.getElement() + " ";
            temp = temp.getNext();
        }
        return result;
    }
}
