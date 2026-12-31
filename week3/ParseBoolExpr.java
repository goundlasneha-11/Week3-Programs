import java.util.ArrayDeque;
import java.util.Deque;

public class ParseBoolExpr {
    public boolean parseBoolExpr(String expression) {
        Deque<Character> stack = new ArrayDeque<>();

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (c == ',') {
                continue;
            }
            if (c != ')') {
                stack.push(c);
            } else {
                boolean hasTrue = false;
                boolean hasFalse = false;

                while (!stack.isEmpty() && stack.peek() != '(') {
                    char val = stack.pop();
                    if (val == 't') {
                        hasTrue = true;
                    } else if (val == 'f') {
                        hasFalse = true;
                    }
                }

                stack.pop(); // remove '('
                char op = stack.pop(); // '!', '&', or '|'

                boolean result;
                if (op == '!') {
                    result = !hasTrue;
                } else if (op == '&') {
                    result = !hasFalse;
                } else {
                    result = hasTrue;
                }

                stack.push(result ? 't' : 'f');
            }
        }

        return stack.pop() == 't';
    }

    public static void main(String[] args) {
        ParseBoolExpr obj = new ParseBoolExpr();
        System.out.println(obj.parseBoolExpr("&(|(f))"));             // false
        System.out.println(obj.parseBoolExpr("|(f,f,f,t)"));          // true
        System.out.println(obj.parseBoolExpr("!(&(f,t))"));           // true
    }
}