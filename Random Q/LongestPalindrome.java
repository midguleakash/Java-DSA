
public class LongestPalindrome {

    public static String longestPalindrome(String s) {

        int start = 0;
        int maxLength = 0;

        for (int i = 0; i < s.length(); i++) {

            // Odd length
            int len1 = expand(s, i, i);

            // Even length
            int len2 = expand(s, i, i + 1);

            int len = Math.max(len1, len2);

            if (len > maxLength) {
                maxLength = len;
                start = i - (len - 1) / 2;
            }
        }

        return s.substring(start, start + maxLength);
    }

    public static int expand(String s, int left, int right) {

        while (left >= 0 &&
               right < s.length() &&
               s.charAt(left) == s.charAt(right)) {

            left--;
            right++;
        }

        return right - left - 1;
    }

    public static void main(String[] args) {

        String s1 = "babad";
        String s2 = "cbbd";
        String s3 = "racecar";

        System.out.println("Input: " + s1);
        System.out.println("Output: " + longestPalindrome(s1));

        System.out.println();

        System.out.println("Input: " + s2);
        System.out.println("Output: " + longestPalindrome(s2));

        System.out.println();

        System.out.println("Input: " + s3);
        System.out.println("Output: " + longestPalindrome(s3));
    }
}
