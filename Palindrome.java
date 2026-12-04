public class Palindrome {

    public static boolean isPalindrome(int number) {
        int original = number;
        int reversed = 0;

        while (number > 0) {
            int digit = number % 10;
            reversed = reversed * 10 + digit;
            number /= 10;
        }

        return original == reversed;
    }

    public static void main(String[] args) {
        int count = 0;
        int current = 1;

        while (count < 5) {
            if (isPalindrome(current)) {
                System.out.println(current);
                count++;
            }
            current++;
        }
    }
}