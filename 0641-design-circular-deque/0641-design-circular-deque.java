class MyCircularDeque {

    int queue[];
    int front;
    int rear;
    int k;
    int count;

    public MyCircularDeque(int k) {
        queue = new int[k];
        this.k = k;
        front = 0;
        rear = 0;
        count = 0;
    }

    public boolean insertFront(int value) {

        if (isFull()) {
            return false;
        }

        front = (front - 1 + k) % k;
        queue[front] = value;
        count++;

        return true;
    }

    public boolean insertLast(int value) {

        if (isFull()) {
            return false;
        }

        queue[rear] = value;
        rear = (rear + 1) % k;
        count++;

        return true;
    }

    public boolean deleteFront() {

        if (isEmpty()) {
            return false;
        }

        front = (front + 1) % k;
        count--;

        return true;
    }

    public boolean deleteLast() {

        if (isEmpty()) {
            return false;
        }

        rear = (rear - 1 + k) % k;
        count--;

        return true;
    }

    public int getFront() {

        if (isEmpty()) {
            return -1;
        }

        return queue[front];
    }

    public int getRear() {

        if (isEmpty()) {
            return -1;
        }

        return queue[(rear - 1 + k) % k];
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == k;
    }
}