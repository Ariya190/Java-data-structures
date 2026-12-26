public class Main {

    public static boolean isBalancedExpression(String expr) {
        MyStack<Character> stack = new MyStack<>();
        for (char ch : expr.toCharArray()) {
            if (ch == '(' || ch == '[' || ch == '{') {
                stack.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (stack.isEmpty()) return false;
                char top = stack.pop();
                if ((ch == ')' && top != '(') ||
                    (ch == ']' && top != '[') ||
                    (ch == '}' && top != '{')) {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    public static void main(String[] args) {
        System.out.println("Valid logic formula? " + isBalancedExpression("((p -> q) && [r || s])"));
        System.out.println("Valid logic formula? " + isBalancedExpression("((p -> q] && r)"));

        MyQueue<String> routerBuffer = new MyQueue<>();
        routerBuffer.enqueue("TCP-SYN");
        routerBuffer.enqueue("TCP-ACK");
        routerBuffer.enqueue("HTTP-GET");
        System.out.println("\nProcessing packet: " + routerBuffer.dequeue());
        System.out.println("Remaining buffer: " + routerBuffer);
    }
}