class CircularQueue {

    int[] arr;
    int front;
    int rear;
    int size;
    int capacity;


    CircularQueue(int k) {

        capacity = k;
        arr = new int[k];

        front = 0;
        rear = -1;
        size = 0;
    }


    public boolean enQueue(int value) {

        if (isFull()) {
            System.out.println("Queue is Full");
            return false;
        }

        rear = (rear + 1) % capacity;
        arr[rear] = value;
        size++;

        return true;
    }


    public boolean deQueue() {

        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return false;
        }

        front = (front + 1) % capacity;
        size--;

        return true;
    }


    public int Front() {

        if (isEmpty()) {
            return -1;
        }

        return arr[front];
    }


    public int Rear() {

        if (isEmpty()) {
            return -1;
        }

        return arr[rear];
    }


    public boolean isEmpty() {
        return size == 0;
    }


    public boolean isFull() {
        return size == capacity;
    }


    public void display() {

        if (isEmpty()) {
            System.out.println("Queue is Empty");
            return;
        }

        System.out.print("Queue Elements: ");

        int i = front;

        for (int count = 0; count < size; count++) {

            System.out.print(arr[i] + " ");
            i = (i + 1) % capacity;
        }

        System.out.println();
    }


    public static void main(String[] args) {

        CircularQueue q = new CircularQueue(5);

        q.enQueue(10);
        q.enQueue(20);
        q.enQueue(30);
        q.enQueue(40);
        q.enQueue(50);

        q.display();

        q.deQueue();
        q.deQueue();

        q.display();

        q.enQueue(60);
        q.enQueue(70);

        q.display();

        System.out.println("Front Element: " + q.Front());
        System.out.println("Rear Element: " + q.Rear());
    }
}