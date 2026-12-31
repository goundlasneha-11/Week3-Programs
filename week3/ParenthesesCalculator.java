import java.util.*;

public class ParenthesesCalculator {
    public List<Integer> diffWaysToCompute(String expression) {
        List<Integer> res = new ArrayList<>();

        for (int i = 0; i < expression.length(); i++) {
            char c = expression.charAt(i);
            if (c == '+' || c == '-' || c == '*') {
                List<Integer> left = diffWaysToCompute(expression.substring(0, i));
                List<Integer> right = diffWaysToCompute(expression.substring(i + 1));

                for (int a : left) {
                    for (int b : right) {
                        if (c == '+') res.add(a + b);
                        else if (c == '-') res.add(a - b);
                        else res.add(a * b);
                    }
                }
            }
        }

        if (res.isEmpty()) {
            res.add(Integer.parseInt(expression));
        }

        return res;
    }

    public static void main(String[] args) {
        ParenthesesCalculator calc = new ParenthesesCalculator();
        System.out.println(calc.diffWaysToCompute("2-1-1"));   // [2, 0]
        System.out.println(calc.diffWaysToCompute("2*3-4*5")); // [-34, -10, -14, -10, 10]
    }
}