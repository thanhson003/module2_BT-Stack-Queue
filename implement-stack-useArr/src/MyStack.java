public class MyStack {
    private int[] arr;
    private int size;
    private int Index = 0;

    public MyStack(int size) {
        this.size = size;
        arr = new int[size];
    }

    public void push(int element) {
        if (isFull()) {
            throw new StackOverflowError("Stack is full");
        }
        arr[Index] = element;
        Index++;
    }

    public int pop() throws Exception {
        if (isEmpty()) {
            throw new Exception("Stack is empty");
        }
        return arr[--Index];
    }

    public int size() {
        return Index;
    }

    public boolean isEmpty() {
        if (Index == 0) {
            return true;
        }
        return false;
    }

    public boolean isFull() {
        if (Index == size) {
            return true;
        }
        return false;
    }
}
