public class Test08 {
    public static void main(String[] args) {
        IntStack stack = new IntStack(2);

        System.out.println(stack.isEmpty());
        System.out.println(stack.push(10));
        System.out.println(stack.push(0));
        System.out.println(stack.push(30));
        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.push(-1));
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.isEmpty());
    }
}

class IntStack {
    private int[] data;
    private int top = -1;

    // 本练习约定 capacity 为正整数。
    IntStack(int capacity) {
        data = new int[capacity];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean push(int value) {
        if (top == data.length - 1) {
            return false;
        }
        // TODO 更新栈顶并写入 value。
        top++;
        this.data[top]=value;
        return true;
    }

    public int pop() {
        if (isEmpty()) {
            throw new IllegalStateException("空栈");
        }
        // TODO 取出栈顶并更新 top。
        int value=this.data[top];
        top--;

        return value; // 临时占位
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("空栈");
        }
        // TODO 返回当前栈顶。
        int value=this.data[top];
        return value; // 临时占位
    }
}