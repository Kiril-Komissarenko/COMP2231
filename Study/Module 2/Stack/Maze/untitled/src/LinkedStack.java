import assigment2.EmptyCollectionException;
import assigment2.LinearNode;
import assigment2.StackADT;

public class LinkedStack<T> implements StackADT<T> {
    private int count;
    private LinearNode<T> top;
    /**
     * Creates an empty stack.
     */
    public LinkedStack()
    {
        count = 0;
        top = null;
    }
    /**
     * Adds the specified element to the top of this stack.
     * @param element element to be pushed on stack
     */
    public void push(T element)
    {
        LinearNode<T> temp = new LinearNode<T>(element);
        temp.setNext(top);
        top = temp;
        count++;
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
    public T peek() throws EmptyCollectionException
    {
        return top.getElement();
    }

    public int size()
    {
        return count;
    }

    @Override
    public boolean isEmpty() {
        return count == 0;
    }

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
