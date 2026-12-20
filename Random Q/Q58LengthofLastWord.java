
public class Q58LengthofLastWord {

    public static int lengthOfLastWord(String s) {

        int i = s.length() - 1;
        int count = 0;

        while (i >= 0 && s.charAt(i) == ' ') {
            i--;
        }

        while (i >= 0 && s.charAt(i) != ' ') {
            count++;
            i--;
        }

        return count;
    }

    public static void main(String[] args) {

        String s = "   fly me   to   the moon  ";

        int result = lengthOfLastWord(s);

        System.out.println("Length of Last Word: " + result);
    }
}
