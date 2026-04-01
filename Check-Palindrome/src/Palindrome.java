import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;
import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Nhập chuỗi cần kiểm tra: ");
        String input = scanner.nextLine();
        String processedString = input.toLowerCase().replaceAll("\\s+", "");

        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();


        for (int i = 0; i < processedString.length(); i++) {
            char c = processedString.charAt(i);
            stack.push(c);
            queue.add(c);
        }
        boolean isPalindrome = true;
        while (!stack.isEmpty() && !queue.isEmpty()) {
            char fromStack = stack.pop();
            char fromQueue = queue.poll();

            if (fromStack != fromQueue) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("Chuỗi ban đầu: \"" + input + "\"");
        if (isPalindrome) {
            System.out.println("Kết luận: Đây LÀ chuỗi Palindrome.");
        } else {
            System.out.println("Kết luận: Đây KHÔNG phải là chuỗi Palindrome.");
        }

        scanner.close();
    }

}
