
public class StringToInteger {

    public static int myAtoi(String s) {
        int i = 0;
        int n = s.length();

        // Skip leading spaces
        while (i < n && s.charAt(i) == ' ') {
            i++;
        }

        // Check sign
        int sign = 1;

        if (i < n && (s.charAt(i) == '+' || s.charAt(i) == '-')) {
            if (s.charAt(i) == '-') {
                sign = -1;
            }
            i++;
        }

        // Convert digits
        long result = 0;

        while (i < n && s.charAt(i) >= '0' && s.charAt(i) <= '9') {
            int digit = s.charAt(i) - '0';

            result = result * 10 + digit;

            // Handle overflow
            if (sign * result > Integer.MAX_VALUE) {
                return Integer.MAX_VALUE;
            }

            if (sign * result < Integer.MIN_VALUE) {
                return Integer.MIN_VALUE;
            }

            i++;
        }

        return (int) (sign * result);
    }

    public static void main(String[] args) {

        System.out.println(myAtoi("42"));             // 42
        System.out.println(myAtoi(" -042"));          // -42
        System.out.println(myAtoi("1337c0d3"));       // 1337
        System.out.println(myAtoi("0-1"));            // 0
        System.out.println(myAtoi("words and 987"));  // 0
        System.out.println(myAtoi("2147483648"));     // 2147483647
        System.out.println(myAtoi("-2147483649"));    // -2147483648
    }
}