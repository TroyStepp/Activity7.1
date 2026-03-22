import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        String text = input.nextLine();

        text = text.replaceAll("[^a-z]", "");

        if (text.length() <= 1) {
            System.out.println("Yes, " + text + " is a palindrome.");
            return;
        }

        Deque<Character> deque = new ArrayDeque<>();

        for (char c : text.toCharArray()) {
            deque.addLast(c);
        }

        boolean isPalindrome = true;

        while (deque.size() > 1) {
            char front = deque.removeFirst();
            char back = deque.removeLast();

            if (front != back) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("Yes, " + text + " is a palindrome.");
        } else {
            System.out.println("No, \"" + text + "\" is not a palindrome.");
        }

        input.close();
    }
}