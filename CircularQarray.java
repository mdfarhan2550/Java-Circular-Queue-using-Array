public class CircularQarray {
    static class CQueue {
        static int size;
        static int arr[];
        static int rear = -1;
        static int front = -1;

        CQueue(int n) {
            arr = new int[n];
            this.size = n;
        }

        public static boolean isEmpty() {
            return rear == -1 && front == -1;
        }

        public static boolean isFull() {
            return (rear+1) % size == front ;
        }

        //enque
        public static void add(int data) {
            if(isFull()) {
                System.out.println("Full Queue");
                return;
            }
            if(front == -1) {
                front = 0;
            }
            rear = (rear + 1) % size;
            arr[rear] = data;
        }
        //dequeue
        public static int remove() {
            if(isEmpty()) {
                System.out.println("Empty Queue");
                return -1;
            }
            int result = arr[front];
            if(front == rear) {
                front = rear = -1;
            } else {
                front = (front + 1) % size;
            }
            return result;
        }
        //peek
        public static int peek() {
            if(isEmpty()) {
                System.out.println("Empty Queue");
                return -1;
            }
            return arr[front];   
        }
    }
    public static void main(String args[]) {
        CQueue c = new CQueue(5);
        c.add(1);
        c.add(2);
        c.add(3);
        c.add(4);
        c.add(5);
        System.out.println(c.remove());
        System.out.println(c.remove());

        c.add(8);
        c.add(9);

        while(!c.isEmpty()) {
            System.out.println(c.remove());
        }
    }
}
