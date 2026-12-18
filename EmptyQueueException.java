package ArrayQueue;

public class EmptyQueueException extends RuntimeException{
    public EmptyQueueException(){
        super("Queue is empty");
    }
}
