package Review6;
import java.util.*;

class MyStack<T> {

    private Stack<T> st = new Stack<>();

    public void push(T value) {
        st.push(value);
    }

    public T pop() {
        return st.pop();
    }

    public T peek() {
        return st.peek();
    }

    public boolean isEmpty() {
        return st.isEmpty();
    }

    public int size() {
        return st.size();
    }
}

public class q7 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        MyStack<Integer> stack = new MyStack<>();

        int n = sc.nextInt();

        for(int i = 0; i < n; i++) {
            stack.push(sc.nextInt());
        }

        System.out.println("Pop : " + stack.pop());
        System.out.println("Peek : " + stack.peek());
        System.out.println("Size : " + stack.size());
    }
}