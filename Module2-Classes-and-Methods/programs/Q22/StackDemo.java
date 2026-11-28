class Stack {
    private int[] data;
    private int top;

    Stack(int n) {                       // constructor decides the size
        data = new int[n];
        top = -1;
    }

    void push(int value) {
        if (top == data.length - 1) {
            System.out.println("Stack overflow, cannot push " + value);
            return;
        }
        data[++top] = value;
        System.out.println("Pushed " + value);
    }

    int pop() {
        if (top == -1) {
            System.out.println("Stack underflow");
            return -1;
        }
        return data[top--];
    }

    void display() {
        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.print("Stack contents: ");
        for (int i = top; i >= 0; i--)
            System.out.print(data[i] + " ");
        System.out.println();
    }
}

public class StackDemo {
    public static void main(String[] args) {
        Stack s = new Stack(5);
        s.push(10);
        s.push(20);
        s.push(30);
        s.display();

        System.out.println("Popped " + s.pop());
        System.out.println("Popped " + s.pop());
        s.display();

        s.push(40);
        s.push(50);
        s.push(60);
        s.push(70);
        s.push(80);
        s.display();
    }
}
