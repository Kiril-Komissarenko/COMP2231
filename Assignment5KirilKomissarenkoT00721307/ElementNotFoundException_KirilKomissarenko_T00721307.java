/**
 * Course: COMP2231
 * Assignment: #4
 * Author: Kiril Komissarenko
 * TRU ID: T00721307
 * Date: 01/12/2025
 * Description: Implementing ElementNotFoundException
 */

class ElementNotFoundException extends Exception{
    public ElementNotFoundException(){
        super();
    }
    public ElementNotFoundException(String msg){
        super(msg);
    }
}
