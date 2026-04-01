import java.util.Stack;

public class Parentheses {

    public static boolean checkBrackets(String input) {
        Stack<Character> bStack = new Stack<>();
        for (int i = 0; i < input.length(); i++) {
            char sym = input.charAt(i);
            if (!isBracket(sym)) continue;
            if (sym == '(' || sym == '[' || sym == '{') {
                bStack.push(sym);
            }
            else if (sym == ')' || sym == ']' || sym == '}') {
                if (bStack.isEmpty()) {
                    return false;
                }
                char left = bStack.pop();
                if (!isMatching(left, sym)) {
                    return false;
                }
            }
        }
        return bStack.isEmpty();
    }

    private static boolean isBracket(char sym) {
        return sym == '(' || sym == ')' || sym == '[' || sym == ']' || sym == '{' || sym == '}';
    }

    private static boolean isMatching(char left, char right) {
        if (left == '(' && right == ')') return true;
        if (left == '[' && right == ']') return true;
        return left == '{' && right == '}';
    }

    // --- HÀM MAIN ĐỂ CHẠY THỬ ---
    public static void main(String[] args) {
        String test1 = "s * (s – a) * (s – b) * (s – c)";
        String test2 = "(– b + (b2 – 4*a*c)^0.5) / 2*a";
        String test3 = "a * (b + c) - [d / {e}]"; // Có chứa ký tự khác ngoài ngoặc
        String test4 = "(";
        String test5 = "s * (s – a) * (s – b * (s – c) ";
        String test6 = "s * (s – a) * s – b) * (s – c) ";
        String test7 = "(– b + (b^2 – 4*a*c)^(0.5/ 2*a))";

        System.out.println("Chuỗi: " + test1 + " -> Kết quả: " + checkBrackets(test1));
        System.out.println("Chuỗi: " + test2 + " -> Kết quả: " + checkBrackets(test2));
        System.out.println("Chuỗi: " + test3 + " -> Kết quả: " + checkBrackets(test3));
        System.out.println("Chuỗi: " + test4 + " -> Kết quả: " + checkBrackets(test4));
        System.out.println("Chuỗi: " + test5 + " -> Kết quả: " + checkBrackets(test5));
        System.out.println("Chuỗi: " + test6 + " -> Kết quả: " + checkBrackets(test6));
        System.out.println("Chuỗi: " + test7 + " -> Kết quả: " + checkBrackets(test7));
    }
}