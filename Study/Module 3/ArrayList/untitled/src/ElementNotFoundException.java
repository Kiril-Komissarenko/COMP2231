public class ElementNotFoundException extends Exception{
    public ElementNotFoundException(String message){
        super("Element is not found" + message);
    }
}
