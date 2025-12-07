/**
 * Course: COMP2231
 * Assignment: #4
 * Author: Kiril Komissarenko
 * TRU ID: T00721307
 * Date: 01/12/2025
 * Description: Implementing EmptyCollectionException
 */

class EmptyCollectionException extends RuntimeException {
    public EmptyCollectionException(){
        super();
    }
    public EmptyCollectionException(String message) {
        super(message);
    }
}
