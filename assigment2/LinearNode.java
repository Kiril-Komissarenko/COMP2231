package assigment2;

public class LinearNode<T>
{
    private LinearNode<T> next;
    private LinearNode<T> previous;
    private T element;
    /**
     * Creates an empty node.
     */
    public LinearNode()
    {
        previous = null;
        next = null;
        element = null;
    }

    /**
     * Creates a node storing the specified element.
     * @param elem element to be stored
     */
    public LinearNode(T elem)
    {
        previous = null;
        next = null;
        element = elem;
    }

    /**
     * Returns the node that follows this one.
     * @return reference to next node
     */
    public LinearNode<T> getNext() {
        return next;
    }

    /**
     * Returns the node that previous to this one.
     * @return reference to previous node
     */
    public LinearNode<T> getPrevious() {
        return previous;
    }

    /**
     * Sets the node that follows this one.
     * @param node node to follow this one
     */
    public void setNext(LinearNode<T> node) {
        next = node;
    }

    /**
     * Sets the node that previous to this one.
     * @param node node to be previous of this one
     */
    public void setPrevious(LinearNode<T> node) {
        previous = node;
    }

    /**
     * Returns the element stored in this node.
     * @return element stored at the node
     */
    public T getElement() {
        return element;
    }

    /**
     * Sets the element stored in this node.
     * @param elem element to be stored at this node
     */
    public void setElement(T elem)
    {
        element = elem;
    }
}
