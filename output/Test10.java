public class Test10 {
    public static void main(String[] args) {
        CharStack stack = new CharStack();
        stack.push('(');
        stack.push('[');
        System.out.println(stack.pop());     // [
        System.out.println(stack.pop());     // (
        System.out.println(stack.isEmpty()); // true

        String[] examples = {"", "{[]}", "()[]{}", "([)]", ")", "(()", "(]"};
        for (String text : examples) {
            System.out.println("\"" + text + "\" -> " + isValid(text));
        }
    }

    static boolean isValid(String text) {
        // TODO 创建一个栈，逐个扫描字符并判断是否匹配。
        CharStack a=new CharStack();
        for(int i=0;i<text.length();i++){
            char c=text.charAt(i);
            if(text.charAt(i)=='('||text.charAt(i)=='['||text.charAt(i)=='{'){
                a.push(c);
            }
            else if(text.charAt(i)==')'||text.charAt(i)==']'||text.charAt(i)=='}'){
                if(a.isEmpty()){
                    return false;
                }
                char topChar=a.pop();
                if((c==')'&&topChar!='(')||(c==']'&&topChar!='[')||(c=='}'&&topChar!='{')){
                    return false;
                }
            }
        }
        return a.isEmpty();
    }
}

class CharStack {
    private StackNode top;
    boolean isEmpty() {
        return top == null;
    }

    void push(char value) {
        // TODO 创建结点并把它接到栈顶。
        StackNode newvalue=new StackNode(value);
        newvalue.next=top;
        top=newvalue;
    }

    char pop() {
        if (isEmpty()) {
            throw new IllegalStateException("空栈");
        }
        // TODO 保存栈顶字符，移动 top，再返回字符。
        char a=top.value;
        top=top.next;
        return a; // 临时占位
    }
}

class StackNode {
    char value;
    StackNode next;

    StackNode(char value) {
        this.value = value;
    }
}