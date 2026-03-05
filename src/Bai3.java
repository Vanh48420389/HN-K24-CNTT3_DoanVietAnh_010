import java.util.Scanner;
import java.util.Stack;

public class Bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhap vao 1 chuoi : ");
        String input = sc.nextLine();

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < input.length(); i ++){
            stack.push(input.charAt(i));
        }

        String reversed = "";
        while (!stack.isEmpty()){
            reversed += stack.pop();
        }

        boolean isPalindrome = input.equals(reversed);
        System.out.println("Palindrome: " + isPalindrome);
    }
}
