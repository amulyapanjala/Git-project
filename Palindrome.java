Lab Week 6
1)Open VSCode and create a file Palindrome.java in a folder palindromeproject.
public class Palindrome {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Please provide a word to check!");
            return;
        }
        String word = args[0];  // Take word from argument
        if (isPalindrome(word)) {
            System.out.println(word + " is a palindrome!");
        } else 
        {
            System.out.println(word + " is NOT a palindrome!");
        }
