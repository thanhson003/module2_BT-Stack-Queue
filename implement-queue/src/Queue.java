public class Queue {
    Node front;
    Node rear;

    public Queue() {
        front = rear = null;
    }

    public boolean isEmpty() {
        return front == null;
    }
}
