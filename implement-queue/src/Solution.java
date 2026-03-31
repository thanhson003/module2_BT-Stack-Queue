import org.jetbrains.annotations.NotNull;

public static class Solution {
    public void enQueue(Queue queue, int value) {
        Node newNode = new Node(value);

        if (queue.front == null) {
            queue.front = queue.rear = newNode;
            queue.rear.link = queue.front;
        } else {
            queue.rear.link = newNode;
            queue.rear = newNode;
            queue.rear.link = queue.front;
        }
    }

    public void deQueue(Queue queue) {
        if (queue.front == null) {
            return;
        }
        if (queue.front == queue.rear) {
            queue.front = queue.rear = null;
        } else {
            queue.front = queue.front.link;
            queue.rear.link = queue.front;
        }
    }

    public void displayQueue(Queue queue) {
        if (queue.front == null) {
            return;
        }
        Node temp = queue.front;
        System.out.print("Các phần tử trong hàng đợi: ");

        do {
            System.out.print(temp.data + " ");
            temp = temp.link;
        } while (temp != queue.front);
        System.out.println();
    }

}

public static void main(String[] args) {
    Queue q = new Queue();
    Solution solution = new Solution();

    System.out.println("--- Chèn phần tử ---");
    solution.enQueue(q, 14);
    solution.enQueue(q, 22);
    solution.enQueue(q, 6);
    solution.displayQueue(q);

    System.out.println("\n--- Lấy phần tử ---");
    solution.deQueue(q);
    solution.displayQueue(q);

    System.out.println("\n--- Tiếp tục chèn phần tử ---");
    solution.enQueue(q, 9);
    solution.enQueue(q, 20);
    solution.displayQueue(q);
}


