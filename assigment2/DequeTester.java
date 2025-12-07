package assigment2;

public class DequeTester {
    public static void main(String[] args){
        //Creating Deque element
        Deque<Integer> deque = new Deque<>();

        //Adding elements to deque both through front and rear
        System.out.println("++++++++++++++++++++++++++");
        System.out.println("Adding Elements");
        System.out.println("++++++++++++++++++++++++++");

        addArray( new Integer[] {4, 30, 10, 106, 510, 56}, deque);


        //Removing elements both from front and from rear
        System.out.println("++++++++++++++++++++++++++");
        System.out.println("Deleting Elements");
        System.out.println("++++++++++++++++++++++++++");

        for(int i = 0; i < 3; i++){
            //Removing from front
            System.out.println("-- Removing from front --");
            deque.removeFront();
            checkDeque(deque);

            //Removing from rear
            System.out.println("-- Removing from rear --");
            deque.removeRear();
            checkDeque(deque);
        }
    }

    public static <T> void addArray(T[] array, Deque<T> deque){
        for(int i = 0; i < array.length; i += 2){
            deque.addFront(array[i]);
            checkDeque(deque);

            deque.addRear(array[i+1]);
            checkDeque(deque);
        }
    }
    public static <T> void checkDeque(Deque<T> deque){
        System.out.println("============================================");
        System.out.println("Deque Status");
        System.out.println("============================================");
        System.out.println("Size: " + deque.size());


        if (deque.isEmpty()) {
            System.out.println("Deque is empty.");
        } else {
            System.out.println("Content: " + deque.toString());
            System.out.println("Front element: " + deque.first());
            System.out.println("Rear element: " + deque.last());
        }

        System.out.println("============================================\n");
    }
}
